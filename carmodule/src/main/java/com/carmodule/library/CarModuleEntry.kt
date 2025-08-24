package com.carmodule.library

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.carmodule.library.di.CarModuleDependencies
import com.carmodule.library.ui.screens.CarDetailsScreen
import com.carmodule.library.ui.screens.CarListScreen
import com.carmodule.library.ui.theme.CarModuleTheme

class CarModuleEntry(
    private val baseUrl: String,
    private val isDebug: Boolean = false
) {
    private val dependencies = CarModuleDependencies(baseUrl, isDebug)
    
    @Composable
    fun CarModuleNavigation(
        navController: NavHostController = rememberNavController(),
        startDestination: String = "car_list"
    ) {
        CarModuleTheme {
            NavHost(
                navController = navController,
                startDestination = startDestination
            ) {
                composable("car_list") {
                    val presenter = remember { dependencies.provideCarListPresenter() }
                    CarListScreen(
                        presenter = presenter,
                        onCarClick = { carId ->
                            navController.navigate("car_details/$carId")
                        }
                    )
                }
                
                composable("car_details/{carId}") { backStackEntry ->
                    val carId = backStackEntry.arguments?.getString("carId") ?: ""
                    val presenter = remember { dependencies.provideCarDetailsPresenter() }
                    CarDetailsScreen(
                        carId = carId,
                        presenter = presenter,
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
    
    @Composable
    fun CarListScreenStandalone(
        onCarClick: (String) -> Unit
    ) {
        CarModuleTheme {
            val presenter = remember { dependencies.provideCarListPresenter() }
            CarListScreen(
                presenter = presenter,
                onCarClick = onCarClick
            )
        }
    }
    
    @Composable
    fun CarDetailsScreenStandalone(
        carId: String,
        onBackClick: () -> Unit
    ) {
        CarModuleTheme {
            val presenter = remember { dependencies.provideCarDetailsPresenter() }
            CarDetailsScreen(
                carId = carId,
                presenter = presenter,
                onBackClick = onBackClick
            )
        }
    }
}