package org.openeel.lib.webpub.resources.http

import io.ktor.client.HttpClient
import io.ktor.http.Url
import kotlinx.coroutines.flow.Flow
import org.openeel.lib.dataloadstate.DataLoadParams
import org.openeel.lib.dataloadstate.DataLoadState
import org.openeel.lib.dataloadstate.http.ext.getAsDataLoadState
import org.openeel.lib.dataloadstate.http.ext.getDataLoadResultAsFlow
import org.openeel.lib.dataloadstate.http.ext.useDataLoadParams
import org.openeel.lib.opds.model.Publication
import org.openeel.lib.webpub.resources.OpdsPublicationDataSource

@Suppress("unused")//Used by library consumers
class OpdsPublicationDataSourceHttpClient(
    private val httpClient: HttpClient,
) : OpdsPublicationDataSource {

    override fun getByUrlAsFlow(
        url: Url,
        params: DataLoadParams,
        referrerUrl: Url?,
        expectedPublicationId: String?,
    ): Flow<DataLoadState<Publication>> {
        return httpClient.getDataLoadResultAsFlow(
            urlFn = { url }
        ) {
            useDataLoadParams(params)
        }
    }

    override suspend fun getByUrl(
        url: Url,
        params: DataLoadParams,
        referrerUrl: Url?,
        expectedPublicationId: String?,
    ): DataLoadState<Publication> {
        return httpClient.getAsDataLoadState(url) {
            useDataLoadParams(params)
        }
    }

}