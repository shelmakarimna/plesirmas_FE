package com.banyumas.tourism.network

import com.banyumas.tourism.model.AuthResponse
import com.banyumas.tourism.model.FavoriteListResponse
import com.banyumas.tourism.model.FavoriteResponse
import com.banyumas.tourism.model.RatingResponse
import retrofit2.Response
import retrofit2.http.*
import retrofit2.http.GET
import retrofit2.http.DELETE
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<AuthResponse>

    @FormUrlEncoded
    @POST("register")
    suspend fun register(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<AuthResponse>

    @FormUrlEncoded
    @POST("favorite")
    suspend fun addFavorite(
        @Field("user_id") userId: Int,
        @Field("wisata_id") wisataId: Int
    ): Response<FavoriteResponse>

    @FormUrlEncoded
    @POST("rating")
    suspend fun submitRating(
        @Field("user_id") userId: Int,
        @Field("wisata_id") wisataId: Int,
        @Field("rating") rating: Float,
        @Field("comment") comment: String
    ): Response<RatingResponse>

    @GET("favorite/{user_id}")
    suspend fun getFavorites(
        @Path("user_id") userId: Int
    ): Response<FavoriteListResponse>

    @DELETE("favorite")
    suspend fun removeFavorite(
        @Query("user_id") userId: Int,
        @Query("wisata_id") wisataId: Int
    ): Response<FavoriteResponse>
}
