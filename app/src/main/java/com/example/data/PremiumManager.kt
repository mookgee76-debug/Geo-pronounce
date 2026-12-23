package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.MonetizationDefaults
import com.example.data.model.SubscriptionPlan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PremiumManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("geo_pronounce_billing_prefs", Context.MODE_PRIVATE)

    private val _isProUser = MutableStateFlow(false)
    val isProUser: StateFlow<Boolean> = _isProUser.asStateFlow()

    private val _activePlanId = MutableStateFlow<String?>(null)
    val activePlanId: StateFlow<String?> = _activePlanId.asStateFlow()

    private val _purchaseSuccessNotice = MutableStateFlow<String?>(null)
    val purchaseSuccessNotice: StateFlow<String?> = _purchaseSuccessNotice.asStateFlow()

    init {
        val isPro = prefs.getBoolean(KEY_IS_PRO, false)
        val plan = prefs.getString(KEY_ACTIVE_PLAN, null)
        _isProUser.value = isPro
        _activePlanId.value = plan
    }

    fun purchasePlan(plan: SubscriptionPlan) {
        _isProUser.value = true
        _activePlanId.value = plan.id
        _purchaseSuccessNotice.value = "Welcome to GeoPronounce Pro! Unlocked: ${plan.title}"

        prefs.edit()
            .putBoolean(KEY_IS_PRO, true)
            .putString(KEY_ACTIVE_PLAN, plan.id)
            .putLong(KEY_PURCHASE_TIME, System.currentTimeMillis())
            .apply()
    }

    fun restorePurchases(): Boolean {
        val previouslyPurchased = prefs.getBoolean(KEY_IS_PRO, false)
        if (previouslyPurchased) {
            _isProUser.value = true
            _purchaseSuccessNotice.value = "Purchases successfully restored!"
            return true
        } else {
            // Simulated restore check
            _purchaseSuccessNotice.value = "No existing purchases found for this Google Account."
            return false
        }
    }

    fun clearPurchaseNotice() {
        _purchaseSuccessNotice.value = null
    }

    fun resetToFree() {
        _isProUser.value = false
        _activePlanId.value = null
        prefs.edit()
            .putBoolean(KEY_IS_PRO, false)
            .remove(KEY_ACTIVE_PLAN)
            .apply()
    }

    fun getActivePlan(): SubscriptionPlan? {
        val id = _activePlanId.value ?: return null
        return MonetizationDefaults.plans.firstOrNull { it.id == id }
    }

    fun isTrickyCityUnlocked(index: Int): Boolean {
        return _isProUser.value || index < FREE_TRICKY_CITIES_LIMIT
    }

    fun isQuizQuestionUnlocked(index: Int): Boolean {
        return _isProUser.value || index < FREE_QUIZ_QUESTIONS_LIMIT
    }

    fun isFlashcardUnlocked(index: Int): Boolean {
        return _isProUser.value || index < FREE_FLASHCARDS_LIMIT
    }

    companion object {
        const val FREE_TRICKY_CITIES_LIMIT = 5
        const val FREE_QUIZ_QUESTIONS_LIMIT = 4
        const val FREE_FLASHCARDS_LIMIT = 8

        private const val KEY_IS_PRO = "user_is_pro_premium"
        private const val KEY_ACTIVE_PLAN = "active_subscription_plan_id"
        private const val KEY_PURCHASE_TIME = "purchase_timestamp"
    }
}
