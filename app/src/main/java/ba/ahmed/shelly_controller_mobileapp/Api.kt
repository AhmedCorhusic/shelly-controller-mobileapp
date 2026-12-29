package ba.ahmed.shelly_controller_mobileapp

import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import retrofit2.http.Url

interface Api {

    @GET
    suspend fun getLocalStatus(
        @Url url: String
    ): Response<LocalStatusResponse>

    @GET
    suspend fun controlLocalRollers(
        @Url url: String,
        @Query("go") go: String,
        @Query("roller_pos") rollerPos: Int
    ): Response<LocalControlResponse>

    @POST("v2/devices/api/get")
    suspend fun getCloudStatusV2(
        @Query("auth_key") authKey: String = BuildConfig.CLOUD_API_KEY,
        @Body body: CloudGetRequest
    ): Response<List<CloudDeviceStateV2>>

    @POST("v2/devices/api/set/cover")
    suspend fun controlCloudRollersV2(
        @Query("auth_key") authKey: String = BuildConfig.CLOUD_API_KEY,
        @Body body: CloudSetCoverRequest
    ): Response<JsonObject>
}