package com.jbsoft.scratchcard.data.remote.model

import com.google.gson.annotations.SerializedName

data class VersionResponse(
    @SerializedName("android")
    val android: Int? = null
)
