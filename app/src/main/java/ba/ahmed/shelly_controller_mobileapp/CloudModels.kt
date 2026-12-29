package ba.ahmed.shelly_controller_mobileapp

import com.google.gson.JsonObject
import com.google.gson.annotations.SerializedName

data class CloudGetRequest(
    @SerializedName("ids") val ids: List<String>,
    @SerializedName("select") val select: List<String> = listOf("status")
)

data class CloudSetCoverRequest(
    @SerializedName("id") val id: String,
    @SerializedName("channel") val channel: Int = 0,
    @SerializedName("position") val position: Any
)

data class CloudDeviceStateV2(
    @SerializedName("id") val id: String? = null,
    @SerializedName("online") val online: Int? = null,
    @SerializedName("status") val status: CloudStatusV2? = null
)

data class CloudStatusV2(
    @SerializedName("cover:0") val cover0: CloudCoverV2? = null
)

data class CloudCoverV2(
    @SerializedName("current_pos") val currentPos: Int? = null,
    @SerializedName("state") val state: String? = null
)

data class CloudControlResponse(
    @SerializedName("isok") val isOk: Boolean? = null,
    @SerializedName("data") val data: JsonObject? = null
)