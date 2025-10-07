package com.example.mafia.data.remote.repository.purchases

import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.dto.purchases.PurchaseRecord
import com.example.mafia.domain.models.ApiResponse
import timber.log.Timber
import javax.inject.Singleton

@Singleton
class PurchasesRepository(
    private val mafiaApiService: MafiaApiService
) {
    suspend fun makePurchase(purchaseRecord: PurchaseRecord): Result<ApiResponse> {
        return try {
            val response = mafiaApiService.makePurchase(purchaseRecord)

            if (response.success) {
                Timber.d("Purchase processed successfully: ${response.message}")
            } else {
                Timber.w("Failed to process purchase: ${response.message}")
            }
            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e, "Error processing purchase")
            Result.failure(e)
        }
    }
}