package account.ledger.library.api.response

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Required
import kotlinx.serialization.Serializable

@Serializable
data class DenominationCountsResponse(

    @Required @SerializedName("notes_500") val notes500: Long? = null,
    @Required @SerializedName("notes_200") val notes200: Long? = null,
    @Required @SerializedName("notes_100") val notes100: Long? = null,
    @Required @SerializedName("notes_50") val notes50: Long? = null,
    @Required @SerializedName("notes_20") val notes20: Long? = null,
    @Required @SerializedName("notes_10") val notes10: Long? = null,
    @Required @SerializedName("notes_5") val notes5: Long? = null,
    @Required @SerializedName("notes_2") val notes2: Long? = null,
    @Required @SerializedName("notes_1") val notes1: Long? = null,
    @Required @SerializedName("coins_20") val coins20: Long? = null,
    @Required @SerializedName("coins_10") val coins10: Long? = null,
    @Required @SerializedName("coins_5") val coins5: Long? = null,
    @Required @SerializedName("coins_2") val coins2: Long? = null,
    @Required @SerializedName("coins_1") val coins1: Long? = null,
    @Required @SerializedName("coins_0_5") val coins05: Long? = null
)

@Serializable
data class AccountDenominationsResponse(

    @Required val status: UInt,
    @Required @SerializedName("account_id") val accountId: Long? = null,
    @Required val counts: DenominationCountsResponse? = null,
    @Required @SerializedName("total_paise") val totalPaise: Long? = null,
    @Required @SerializedName("transaction_count") val transactionCount: Long? = null,
    @Required @SerializedName("classified_transaction_count") val classifiedTransactionCount: Long? = null,
    @Required @SerializedName("unclassified_transaction_count") val unclassifiedTransactionCount: Long? = null,
    @Required @SerializedName("partial_denomination_transaction_count") val partialDenominationTransactionCount: Long? = null,
    @Required @SerializedName("unclassified_net_paise") val unclassifiedNetPaise: Long? = null,
    @Required @SerializedName("ledger_net_paise") val ledgerNetPaise: Long? = null,
    @Required val error: String? = null
)
