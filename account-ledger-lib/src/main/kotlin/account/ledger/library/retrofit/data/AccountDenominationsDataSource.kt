package account.ledger.library.retrofit.data

import account.ledger.library.api.response.AccountDenominationsResponse

internal class AccountDenominationsDataSource : AppDataSource<AccountDenominationsResponse>() {

    internal suspend fun selectAccountDenominations(

        userId: UInt,
        accountId: UInt

    ): Result<AccountDenominationsResponse> {

        return processApiResponse(

            apiResponse = retrofitClient.selectAccountDenominations(

                userId = userId,
                accountId = accountId
            )
        )
    }
}
