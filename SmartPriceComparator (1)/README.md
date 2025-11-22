# Smart Price Comparator - Android App

A Kotlin-based Android application that helps users compare product prices across multiple e-commerce platforms.

## Features

- 🔍 **Product Search**: Search for products by name
- 💰 **Price Comparison**: Compare prices from Amazon, Flipkart, and Snapdeal
- ✨ **Smart Highlighting**: Lowest prices highlighted in green
- 🔄 **Refresh Functionality**: Reload data with a single tap
- 📱 **Material Design**: Clean, modern UI following Material Design guidelines
- 🏗️ **MVVM Architecture**: Built with ViewModel and LiveData for robust state management

## Technical Stack

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Components**: 
  - RecyclerView for efficient list display
  - CardView for material cards
  - Material Design Components
  - ViewBinding for type-safe view access
- **State Management**: LiveData + ViewModel
- **Image Loading**: Glide
- **Data**: Mock JSON data (easily replaceable with real API calls)

## Project Structure

```
app/
├── src/main/
│   ├── java/com/smartprice/comparator/
│   │   ├── models/          # Data models
│   │   │   └── ProductPrice.kt
│   │   ├── repository/      # Data layer
│   │   │   └── PriceRepository.kt
│   │   ├── viewmodel/       # ViewModels
│   │   │   └── PriceViewModel.kt
│   │   ├── adapter/         # RecyclerView adapters
│   │   │   └── PriceAdapter.kt
│   │   └── MainActivity.kt  # Main activity
│   ├── res/
│   │   ├── layout/          # XML layouts
│   │   ├── values/          # Resources
│   │   └── drawable/        # Graphics
│   └── AndroidManifest.xml
└── build.gradle
```

## Building the App

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 8 or higher
- Android SDK with API level 34

### Build Instructions

1. **Open in Android Studio**:
   ```bash
   # Open the project folder in Android Studio
   ```

2. **Sync Gradle**:
   - Android Studio will automatically sync Gradle dependencies
   - Wait for the sync to complete

3. **Run the App**:
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio
   - Select your target device

### Command Line Build

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug
```

The APK will be generated in: `app/build/outputs/apk/`

## How to Use

1. **Launch the app** on your Android device
2. **Enter a product name** in the search bar (e.g., "laptop", "phone", "headphones")
3. **Tap Search** or press the search icon on the keyboard
4. **View results** showing prices from different platforms
5. **Look for the green highlight** indicating the best price
6. **Tap Refresh** to reload the price comparison

## Sample Products

The app includes mock data for these products:
- Laptop
- Phone
- Headphones
- Watch
- TV

You can search for these or any other product name to see the price comparison.

## Extending the App

### Adding Real API Integration

To connect to real e-commerce APIs:

1. Update `PriceRepository.kt`:
   ```kotlin
   // Replace getMockProductPrices() with actual API calls
   // Use Retrofit or similar library for network requests
   ```

2. Add network permissions (already included in AndroidManifest.xml)

3. Implement error handling for network failures

### Adding More Features

- **Price History**: Track price changes over time
- **Favorites**: Save products for quick access
- **Notifications**: Alert users when prices drop
- **Filters**: Sort by price, rating, or delivery time

## Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## Dependencies

See `app/build.gradle` for the complete list of dependencies.

## License

This project is provided as-is for educational and demonstration purposes.

## Support

For issues or questions, please create an issue in the repository.
