package org.openeel.lib.webpub.resources.http

import io.ktor.client.HttpClient
import io.ktor.http.Url
import kotlinx.coroutines.flow.Flow
import org.openeel.lib.dataloadstate.DataLoadParams
import org.openeel.lib.dataloadstate.DataLoadState
import org.openeel.lib.dataloadstate.http.ext.getAsDataLoadState
import org.openeel.lib.dataloadstate.http.ext.getDataLoadResultAsFlow
import org.openeel.lib.dataloadstate.http.ext.useDataLoadParams
import org.openeel.lib.opds.model.OpdsFeed
import org.openeel.lib.webpub.resources.OpdsFeedDataSource

@Suppress("unused")//Used by library consumers
class OpdsFeedDataSourceHttpClient(
    private val httpClient: HttpClient,
) : OpdsFeedDataSource {

    override fun getByUrlAsFlow(
        url: Url,
        params: DataLoadParams,
    ): Flow<DataLoadState<OpdsFeed>> {
        return httpClient.getDataLoadResultAsFlow(
            urlFn = { url }
        ) {
            useDataLoadParams(params)
        }
    }

    override suspend fun getByUrl(
        url: Url,
        params: DataLoadParams,
    ): DataLoadState<OpdsFeed> {
        return httpClient.getAsDataLoadState<OpdsFeed>(
            url = url,
        ) {
            useDataLoadParams(params)
        }
    }

}