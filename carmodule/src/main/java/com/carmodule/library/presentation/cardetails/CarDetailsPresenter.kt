package com.carmodule.library.presentation.cardetails

import com.carmodule.library.data.repository.CarRepository
import com.carmodule.library.presentation.base.BasePresenterImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CarDetailsPresenter(
    private val carRepository: CarRepository,
    private val coroutineScope: CoroutineScope
) : BasePresenterImpl<CarDetailsContract.View>(), CarDetailsContract.Presenter {

    override fun loadCarDetails(carId: String) {
        view?.showLoading()
        
        coroutineScope.launch {
            val result = carRepository.getCarById(carId)
            
            withContext(Dispatchers.Main) {
                view?.hideLoading()
                
                result.fold(
                    onSuccess = { car ->
                        view?.showCarDetails(car)
                    },
                    onFailure = { exception ->
                        view?.showError(exception.message ?: "Failed to load car details")
                    }
                )
            }
        }
    }

    override fun onBackPressed() {
        view?.navigateBack()
    }
}