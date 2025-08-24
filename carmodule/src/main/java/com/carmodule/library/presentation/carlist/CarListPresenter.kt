package com.carmodule.library.presentation.carlist

import com.carmodule.library.data.repository.CarRepository
import com.carmodule.library.presentation.base.BasePresenterImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CarListPresenter(
    private val carRepository: CarRepository,
    private val coroutineScope: CoroutineScope
) : BasePresenterImpl<CarListContract.View>(), CarListContract.Presenter {

    override fun loadCars() {
        view?.showLoading()
        
        coroutineScope.launch {
            val result = carRepository.getCars()
            
            withContext(Dispatchers.Main) {
                view?.hideLoading()
                
                result.fold(
                    onSuccess = { cars ->
                        view?.showCars(cars)
                    },
                    onFailure = { exception ->
                        view?.showError(exception.message ?: "Failed to load cars")
                    }
                )
            }
        }
    }

    override fun onCarClicked(carId: String) {
        view?.navigateToCarDetails(carId)
    }
}