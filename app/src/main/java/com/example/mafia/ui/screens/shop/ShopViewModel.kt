package com.example.mafia.ui.screens.shop

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.data.remote.dto.purchases.PurchaseRecord
import com.example.mafia.data.remote.repository.purchases.PurchasesRepository
import com.example.mafia.data.remote.repository.user.UserRepository
import com.example.mafia.domain.models.ProductIds
import com.example.mafia.domain.models.WebhookEventType
import com.revenuecat.purchases.CustomerInfo
import com.revenuecat.purchases.PurchaseParams
import com.revenuecat.purchases.Purchases
import com.revenuecat.purchases.getProductsWith
import com.revenuecat.purchases.models.StoreProduct
import com.revenuecat.purchases.models.StoreTransaction
import com.revenuecat.purchases.purchaseWith
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ShopViewModel @Inject constructor(
    private val purchasesRepository: PurchasesRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    private val _products = MutableStateFlow<List<StoreProduct>>(emptyList())
    val products = _products.asStateFlow()

    init {
        loadOfferings()
    }

    fun buyCoins(activity: Activity, product: StoreProduct) {
        viewModelScope.launch {
            try {
                Purchases.sharedInstance.purchaseWith(
                    purchaseParams = PurchaseParams.Builder(activity, product).build(),
                    onError = { error, userCancelled ->
                        Timber.e(error.message, "User cancelled: $userCancelled")
                    },
                    onSuccess = { transaction, customerInfo ->
                        processPurchase(
                            customerInfo,
                            transaction,
                            WebhookEventType.NON_RENEWABLE_PURCHASE
                        )
                    }
                )
            } catch (e: Exception) {
                Timber.e(e)
            }
        }
    }

    private fun processPurchase(
        customerInfo: CustomerInfo,
        storeTransaction: StoreTransaction?,
        purchaseType: WebhookEventType
    ) {
        viewModelScope.launch {
            try {
                if (storeTransaction == null) {
                    Timber.w("StoreTransaction is null")
                    return@launch
                }

                val purchaseRecord = PurchaseRecord(
                    type = purchaseType,
                    productId = storeTransaction.productIds.first(),
                    transactionId = storeTransaction.purchaseToken,
                    purchasedAt = storeTransaction.purchaseTime
                )

                val result = purchasesRepository.makePurchase(purchaseRecord)

                result.fold(
                    onSuccess = { response ->
                        if (response.success) {
                            userRepository.getUserBalance()
                        } else {
                            Timber.d(response.message)
                        }
                    },
                    onFailure = { error ->
                        Timber.e(error)
                    }
                )
            } catch (e: Exception) {
                Timber.e(e)
            }
        }
    }

    private fun loadOfferings() {
        viewModelScope.launch {
            try {
                Purchases.sharedInstance.getProductsWith(
                    productIds = listOf(ProductIds.COINS_100.productId, ProductIds.COINS_500.productId, ProductIds.COINS_1000.productId),
                    onError = { error -> Timber.d(error.message) },
                    onGetStoreProducts = { products ->
                        Timber.d("Loaded products: $products")
                        _products.value = products.sortedBy { it.price.amountMicros }
                    }
                )
            } catch (e: Exception) {
                Timber.e(e, "Error getting offerings")
            }
        }
    }
}