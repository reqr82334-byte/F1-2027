package com.flowlae.f1glass.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * OpenF1 read-only API contract.
 * Live endpoints only return useful timing while a session is available.
 * Championship standings/points require a separate verified source.
 */
data class DriverDto(
    val driver_number: Int,
    val full_name: String?,
    val name_acronym: String?,
    val team_name: String?
)

data class PositionDto(
    val driver_number: Int,
    val position: Int,
    val date: String?,
    val session_key: Int?
)

data class IntervalDto(
    val driver_number: Int,
    val interval: Any?,
    val gap_to_leader: Any?,
    val date: String?
)

data class SessionDto(
    val session_key: Int,
    val meeting_key: Int?,
    val session_name: String?,
    val date_start: String?,
    val date_end: String?,
    val year: Int?
)

interface OpenF1Api {
    @GET("v1/drivers")
    suspend fun drivers(@Query("session_key") sessionKey: String = "latest"): List<DriverDto>

    @GET("v1/position")
    suspend fun positions(@Query("session_key") sessionKey: String = "latest"): List<PositionDto>

    @GET("v1/intervals")
    suspend fun intervals(@Query("session_key") sessionKey: String = "latest"): List<IntervalDto>

    @GET("v1/sessions")
    suspend fun sessions(@Query("year") year: Int): List<SessionDto>

    companion object {
        fun create(): OpenF1Api = Retrofit.Builder()
            .baseUrl("https://api.openf1.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OpenF1Api::class.java)
    }
}
