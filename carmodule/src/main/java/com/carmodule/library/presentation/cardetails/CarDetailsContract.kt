package com.carmodule.library.presentation.cardetails

import com.carmodule.library.data.model.Car
import com.carmodule.library.presentation.base.BasePresenter
import com.carmodule.library.presentation.base.BaseView

interface CarDetailsContract {
    
    interface View : BaseView {
        fun showCarDetails(car: Car)
        fun navigateBack()
    }
    
    interface Presenter : BasePresenter<View> {
        fun loadCarDetails(carId: String)
        fun onBackPressed()
    }
}