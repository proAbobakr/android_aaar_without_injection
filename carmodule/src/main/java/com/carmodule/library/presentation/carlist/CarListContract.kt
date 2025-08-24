package com.carmodule.library.presentation.carlist

import com.carmodule.library.data.model.Car
import com.carmodule.library.presentation.base.BasePresenter
import com.carmodule.library.presentation.base.BaseView

interface CarListContract {
    
    interface View : BaseView {
        fun showCars(cars: List<Car>)
        fun navigateToCarDetails(carId: String)
    }
    
    interface Presenter : BasePresenter<View> {
        fun loadCars()
        fun onCarClicked(carId: String)
    }
}