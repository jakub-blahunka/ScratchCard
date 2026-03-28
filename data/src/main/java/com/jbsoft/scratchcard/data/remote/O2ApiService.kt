package com.jbsoft.scratchcard.data.remote

import com.jbsoft.scratchcard.data.remote.model.VersionResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface O2ApiService {

    @GET("version")
    suspend fun getVersion(@Query("code") code: String): VersionResponse

}
