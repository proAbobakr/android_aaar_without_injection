# Car Module AAR Library

A lightweight Android AAR library for displaying car listings and details with MVP architecture, Jetpack Compose UI, and Material 2 theming.

## Features

- **MVP Architecture**: Clean separation of concerns with Model-View-Presenter pattern
- **Jetpack Compose UI**: Modern declarative UI with Material 2 components
- **Green Theme**: Custom green color scheme with dark/light mode support
- **Network Layer**: Retrofit-based API integration
- **Manual Dependency Injection**: Simple DI without external frameworks
- **Car Listings**: Image, title, description, and pricing display
- **Car Details**: Comprehensive vehicle information and contact details

## Integration

### 1. Add AAR to your project

Add the AAR file to your app's `libs` folder and include it in your `build.gradle`:

```kotlin
dependencies {
    implementation files('libs/carmodule-release.aar')
    
    // Required dependencies (if not already included)
    implementation "androidx.compose.ui:ui:1.5.4"
    implementation "androidx.compose.material:material:1.5.4"
    implementation "androidx.navigation:navigation-compose:2.7.5"
    implementation "io.coil-kt:coil-compose:2.5.0"
    implementation "com.squareup.retrofit2:retrofit:2.9.0"
    implementation "com.squareup.retrofit2:converter-gson:2.9.0"
}
```

### 2. Initialize the module

```kotlin
import com.carmodule.library.CarModuleEntry

class MainActivity : ComponentActivity() {
    private val carModule = CarModuleEntry(
        baseUrl = "https://your-api-base-url.com/api/",
        isDebug = BuildConfig.DEBUG
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Full navigation with both list and details screens
            carModule.CarModuleNavigation()
            
            // Or use individual screens
            // carModule.CarListScreenStandalone { carId -> /* navigate to details */ }
            // carModule.CarDetailsScreenStandalone(carId) { /* navigate back */ }
        }
    }
}
```

## API Requirements

Your backend API should provide these endpoints:

### GET /cars
Returns a list of cars:
```json
[
    {
        "id": "car1",
        "title": "2023 Toyota Camry - Excellent Condition",
        "description": "Well-maintained vehicle with low mileage",
        "imageUrl": "https://example.com/car1.jpg",
        "price": 25000.0,
        "currency": "USD",
        "year": 2023,
        "make": "Toyota",
        "model": "Camry",
        "mileage": 15000,
        "fuelType": "Gasoline",
        "transmission": "Automatic",
        "engine": "2.5L 4-cylinder",
        "color": "Silver",
        "location": "Los Angeles, CA",
        "contactInfo": {
            "dealerName": "Premium Auto Sales",
            "phone": "+1-555-123-4567",
            "email": "contact@premiumauto.com",
            "address": "123 Main St, Los Angeles, CA 90001"
        },
        "features": ["Air Conditioning", "Bluetooth", "Backup Camera"],
        "images": ["https://example.com/car1-1.jpg", "https://example.com/car1-2.jpg"]
    }
]
```

### GET /cars/{id}
Returns detailed information for a specific car (same structure as above).

## Customization

The module uses a green-themed Material 2 design that automatically adapts to your app's dark/light mode settings. The theme can be overridden by wrapping the module's composables in your own theme.

## Architecture

```
CarModule/
├── data/
│   ├── model/           # Car and ContactInfo data models
│   ├── network/         # Retrofit configuration
│   └── repository/      # Repository pattern implementation
├── presentation/
│   ├── base/            # Base MVP contracts
│   ├── carlist/         # Car list MVP implementation
│   └── cardetails/      # Car details MVP implementation
├── ui/
│   ├── screens/         # Compose UI screens
│   └── theme/           # Material 2 theme configuration
└── di/                  # Manual dependency injection
```

## Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34
- **Kotlin**: 1.8+
- **Compose**: 1.5.4+

## License

This library is provided as-is for integration into super apps with MVP architecture and Compose Material 2 UI.