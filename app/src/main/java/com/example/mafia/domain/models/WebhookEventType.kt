package com.example.mafia.domain.models

enum class WebhookEventType(val value: String) {
    NON_RENEWABLE_PURCHASE("NON_RENEWABLE_PURCHASE"),
    INITIAL_PURCHASE("INITIAL_PURCHASE"),
    RENEWAL("RENEWAL"),
    CANCELLATION("CANCELLATION"),
    EXPIRATION("EXPIRATION");
}
