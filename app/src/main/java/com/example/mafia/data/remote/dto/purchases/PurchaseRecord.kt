package com.example.mafia.data.remote.dto.purchases

import com.example.mafia.domain.models.WebhookEventType
import kotlinx.serialization.Serializable

@Serializable
data class PurchaseRecord(
    val type: WebhookEventType,
    val productId: String,
    val transactionId: String,
    val purchasedAt: Long
)