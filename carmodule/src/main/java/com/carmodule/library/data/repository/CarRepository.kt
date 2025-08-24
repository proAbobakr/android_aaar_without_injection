package com.carmodule.library.data.repository

import com.carmodule.library.data.model.Car

interface CarRepository {
    suspend fun getCars(): Result<List<Car>>
    suspend fun getCarById(id: String): Result<Car>
}

class CarRepositoryImpl(
    private val apiService: CarApiService
) : CarRepository {
    
    override suspend fun getCars(): Result<List<Car>> {
        return try {
            val cars = apiService.getCars()
            Result.success(cars)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getCarById(id: String): Result<Car> {
        return try {
            val car = apiService.getCarById(id)
            Result.success(car)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}