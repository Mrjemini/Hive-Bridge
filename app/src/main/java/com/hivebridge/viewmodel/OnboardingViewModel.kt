package com.hivebridge.viewmodel

import androidx.lifecycle.ViewModel
import com.hivebridge.R
import com.hivebridge.model.OnboardingPage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OnboardingViewModel : ViewModel() {

    private val _currentPage = MutableStateFlow(0)
    val currentPage: StateFlow<Int> = _currentPage

    val pages = listOf(
        OnboardingPage(
            R.drawable.login,
            "Welcome",
            "Discover amazing products with our app."
        ),
        OnboardingPage(
            R.drawable.time,
            "Shop Smart",
            "Get personalized recommendations just for you."
        ),
        OnboardingPage(
            R.drawable.payroll,
            "Fast Delivery",
            "Your orders delivered at lightning speed."
        ),
        OnboardingPage(
            R.drawable.reimburse,
            "Secure Payment",
            "Pay safely with multiple payment methods."
        ),
        OnboardingPage(
            R.drawable.home2,
            "Get Started",
            "Sign up today and enjoy shopping hassle-free."
        )
    )

    fun nextPage() {
        if (_currentPage.value < pages.lastIndex) {
            _currentPage.value++
        }
    }

    fun skip() {
        _currentPage.value = pages.lastIndex
    }
}