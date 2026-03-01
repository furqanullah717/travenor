package com.codewithfk.travenor.payments

actual class StripePaymentHandler actual constructor() {
    actual fun initialize(publishableKey: String) {
    }

    actual suspend fun processPayment(clientSecret: String): PaymentResult {
        // Simulate a successful payment for demonstration purposes
        return PaymentResult.Success
    }
}