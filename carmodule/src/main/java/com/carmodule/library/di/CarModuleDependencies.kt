package com.carmodule.library.di

import com.carmodule.library.data.network.NetworkModule
import com.carmodule.library.data.repository.CarApiService
import com.carmodule.library.data.repository.CarRepository
import com.carmodule.library.data.repository.CarRepositoryImpl
import com.carmodule.library.presentation.cardetails.CarDetailsPresenter
import com.carmodule.library.presentation.carlist.CarListPresenter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import retrofit2.Retrofit

class CarModuleDependencies(
    private val baseUrl: String,
    private val isDebug: Boolean = false
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    
    private val retrofit: Retrofit by lazy {
        NetworkModule.createRetrofit(baseUrl, isDebug)
    }
    
    private val carApiService: CarApiService by lazy {
        NetworkModule.createCarApiService(retrofit)
    }
    
    private val carRepository: CarRepository by lazy {
        CarRepositoryImpl(carApiService)
    }
    
    fun provideCarListPresenter(): CarListPresenter {
        return CarListPresenter(carRepository, scope)
    }
    
    fun provideCarDetailsPresenter(): CarDetailsPresenter {
        return CarDetailsPresenter(carRepository, scope)
    }
    
    fun provideCarRepository(): CarRepository {
        return carRepository
    }
}