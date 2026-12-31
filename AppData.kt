package com.nabdh.trading.data

/**
 * نماذج البيانات الأساسية في نبض التداول.
 * اربطها لاحقًا بقاعدة بيانات Room أو بخادم بعيد حسب خطوات التطوير في README.
 */
data class TradeSignal(
    val id: Long = 0L,
    val symbol: String = "",
    val direction: String = "",
    val confidence: Double = 0.0,
    val modelVotes: Int = 0,
    val entryPrice: Double = 0.0,
    val priceDeviationPips: Double = 0.0,
    val expirySeconds: Int = 0,
)

data class AutoTrade(
    val id: Long = 0L,
    val platform: String = "",
    val symbol: String = "",
    val amount: Double = 0.0,
    val profit: Double = 0.0,
    val slippagePips: Double = 0.0,
    val isWin: Boolean = false,
    val executedAt: Long = 0L,
)

data class TradingAccount(
    val id: Long = 0L,
    val platform: String = "",
    val accountType: String = "",
    val balance: Double = 0.0,
    val isConnected: Boolean = false,
    val connectionMethod: String = "",
    val complianceStatus: String = "",
    val lastSyncAt: Long = 0L,
)

data class RiskSettings(
    val id: Long = 0L,
    val tradeAmount: Double = 0.0,
    val dailyProfitTarget: Double = 0.0,
    val dailyLossLimitPercent: Double = 0.0,
    val dayStartBalance: Double = 0.0,
    val maxConcurrentTrades: Int = 0,
    val stopOnLossStreak: Int = 0,
    val demoMode: Boolean = false,
)

data class PriceCheck(
    val id: Long = 0L,
    val symbol: String = "",
    val platformPrice: Double = 0.0,
    val referencePrice: Double = 0.0,
    val deviationPips: Double = 0.0,
    val latencyMs: Int = 0,
    val sourcesAgreeing: Int = 0,
    val isAccepted: Boolean = false,
)
