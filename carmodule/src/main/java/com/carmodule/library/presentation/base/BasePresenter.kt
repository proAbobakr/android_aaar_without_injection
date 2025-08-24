package com.carmodule.library.presentation.base

interface BaseView {
    fun showLoading()
    fun hideLoading()
    fun showError(message: String)
}

interface BasePresenter<V : BaseView> {
    fun attachView(view: V)
    fun detachView()
}

abstract class BasePresenterImpl<V : BaseView> : BasePresenter<V> {
    protected var view: V? = null
        private set

    override fun attachView(view: V) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }
}