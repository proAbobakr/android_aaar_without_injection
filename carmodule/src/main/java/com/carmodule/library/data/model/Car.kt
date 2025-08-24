package com.carmodule.library.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Car(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val price: Double,
    val currency: String = "USD",
    val year: Int,
    val make: String,
    val model: String,
    val mileage: Int,
    val fuelType: String,
    val transmission: String,
    val engine: String,
    val color: String,
    val location: String,
    val contactInfo: ContactInfo,
    val features: List<String> = emptyList(),
    val images: List<String> = emptyList()
) : Parcelable

@Parcelize
data class ContactInfo(
    val dealerName: String,
    val phone: String,
    val email: String,
    val address: String
) : Parcelable