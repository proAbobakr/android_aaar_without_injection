package com.carmodule.library.data.repository

import com.carmodule.library.data.model.Car
import retrofit2.http.GET
import retrofit2.http.Path

interface CarApiService {
    @GET("cars")
    suspend fun getCars(): List<Car>
    
    @GET("cars/{id}")
    suspend fun getCarById(@Path("id") id: String): Car
}