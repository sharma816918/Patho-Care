package com.example.pathocare.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pathocare.data.model.Booking
import com.example.pathocare.data.model.CartItem
import com.example.pathocare.data.model.TestItem
import com.example.pathocare.data.model.User
import com.example.pathocare.data.repo.FakePathologyRepository

class AppViewModel : ViewModel() {

    val categories = FakePathologyRepository.getCategories()
    val tests = FakePathologyRepository.getTests()

    val cartItems = mutableStateListOf<CartItem>()
    val bookings = mutableStateListOf<Booking>()

    var registeredUser by mutableStateOf<User?>(null)
        private set

    var currentUser by mutableStateOf<User?>(null)
        private set

    fun registerUser(
        name: String,
        email: String,
        mobile: String,
        password: String
    ): String {
        if (name.isBlank()) return "पूरा नाम दर्ज करें"
        if (email.isBlank()) return "ईमेल दर्ज करें"
        if (!email.contains("@") || !email.contains(".")) return "सही ईमेल दर्ज करें"
        if (mobile.length < 10) return "सही मोबाइल नंबर दर्ज करें"
        if (password.length < 4) return "पासवर्ड कम से कम 4 अक्षर का होना चाहिए"

        registeredUser = User(
            name = name.trim(),
            email = email.trim(),
            mobile = mobile.trim(),
            password = password
        )

        return "success"
    }

    fun loginUser(email: String, password: String): String {
        val user = registeredUser ?: return "पहले रजिस्टर करें"

        if (email.trim() != user.email) return "ईमेल गलत है"
        if (password != user.password) return "पासवर्ड गलत है"

        currentUser = user
        return "success"
    }

    fun setLoggedInUserFromSession() {
        if (registeredUser != null) {
            currentUser = registeredUser
        }
    }

    fun logout() {
        currentUser = null
    }

    fun updateProfile(name: String, email: String): String {
        val user = currentUser ?: return "यूज़र नहीं मिला"

        if (name.isBlank()) return "सही नाम दर्ज करें"
        if (email.isBlank()) return "सही ईमेल दर्ज करें"
        if (!email.contains("@") || !email.contains(".")) return "सही ईमेल दर्ज करें"

        user.name = name.trim()
        user.email = email.trim()

        currentUser = user
        registeredUser = user
        return "success"
    }

    fun addToCart(testItem: TestItem) {
        val existing = cartItems.find { it.testItem.id == testItem.id }
        if (existing != null) {
            existing.quantity += 1
            refreshCart()
        } else {
            cartItems.add(CartItem(testItem, 1))
        }
    }

    fun increaseQuantity(testId: Int) {
        cartItems.find { it.testItem.id == testId }?.let {
            it.quantity += 1
            refreshCart()
        }
    }

    fun decreaseQuantity(testId: Int) {
        cartItems.find { it.testItem.id == testId }?.let {
            if (it.quantity > 1) {
                it.quantity -= 1
                refreshCart()
            } else {
                cartItems.remove(it)
            }
        }
    }

    fun removeFromCart(testId: Int) {
        cartItems.removeAll { it.testItem.id == testId }
    }

    fun getCartTotal(): Double {
        return cartItems.sumOf { it.testItem.price * it.quantity }
    }

    fun placeBooking(): String {
        val user = currentUser ?: return "पहले लॉगिन करें"
        if (cartItems.isEmpty()) return "कार्ट खाली है"

        val testNames = cartItems.joinToString(", ") { it.testItem.name }
        val total = getCartTotal()

        val booking = Booking(
            id = bookings.size + 1,
            patientName = user.name,
            testNames = testNames,
            amount = total,
            status = "Confirmed",
            bookedDate = "Today"
        )

        bookings.add(0, booking)
        cartItems.clear()

        return "success"
    }

    private fun refreshCart() {
        val temp = cartItems.toList()
        cartItems.clear()
        cartItems.addAll(temp)
    }
}