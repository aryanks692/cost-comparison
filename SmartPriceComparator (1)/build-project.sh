#!/bin/bash

echo "========================================="
echo "Smart Price Comparator - Build Script"
echo "========================================="
echo ""

echo "✓ Checking project structure..."
if [ -d "app/src/main/java/com/smartprice/comparator" ]; then
    echo "  ✓ Source directory exists"
else
    echo "  ✗ Source directory missing"
    exit 1
fi

if [ -d "app/src/main/res" ]; then
    echo "  ✓ Resources directory exists"
else
    echo "  ✗ Resources directory missing"
    exit 1
fi

echo ""
echo "✓ Checking configuration files..."
if [ -f "settings.gradle" ]; then
    echo "  ✓ settings.gradle exists"
else
    echo "  ✗ settings.gradle missing"
    exit 1
fi

if [ -f "app/build.gradle" ]; then
    echo "  ✓ app/build.gradle exists"
else
    echo "  ✗ app/build.gradle missing"
    exit 1
fi

if [ -f "app/src/main/AndroidManifest.xml" ]; then
    echo "  ✓ AndroidManifest.xml exists"
else
    echo "  ✗ AndroidManifest.xml missing"
    exit 1
fi

echo ""
echo "✓ Checking Kotlin source files..."
SOURCE_FILES=(
    "app/src/main/java/com/smartprice/comparator/MainActivity.kt"
    "app/src/main/java/com/smartprice/comparator/models/ProductPrice.kt"
    "app/src/main/java/com/smartprice/comparator/repository/PriceRepository.kt"
    "app/src/main/java/com/smartprice/comparator/viewmodel/PriceViewModel.kt"
    "app/src/main/java/com/smartprice/comparator/adapter/PriceAdapter.kt"
)

for file in "${SOURCE_FILES[@]}"; do
    if [ -f "$file" ]; then
        echo "  ✓ $(basename $file)"
    else
        echo "  ✗ $(basename $file) missing"
        exit 1
    fi
done

echo ""
echo "✓ Checking XML layout files..."
LAYOUT_FILES=(
    "app/src/main/res/layout/activity_main.xml"
    "app/src/main/res/layout/item_price_card.xml"
)

for file in "${LAYOUT_FILES[@]}"; do
    if [ -f "$file" ]; then
        echo "  ✓ $(basename $file)"
    else
        echo "  ✗ $(basename $file) missing"
        exit 1
    fi
done

echo ""
echo "✓ Checking resource files..."
RESOURCE_FILES=(
    "app/src/main/res/values/strings.xml"
    "app/src/main/res/values/colors.xml"
    "app/src/main/res/values/themes.xml"
)

for file in "${RESOURCE_FILES[@]}"; do
    if [ -f "$file" ]; then
        echo "  ✓ $(basename $file)"
    else
        echo "  ✗ $(basename $file) missing"
        exit 1
    fi
done

echo ""
echo "========================================="
echo "✓ Project Structure Validation PASSED"
echo "========================================="
echo ""
echo "📱 Android Project Details:"
echo "   App Name: Smart Price Comparator"
echo "   Package: com.smartprice.comparator"
echo "   Language: Kotlin"
echo "   Min SDK: 24 (Android 7.0)"
echo "   Target SDK: 34 (Android 14)"
echo ""
echo "🎯 Features:"
echo "   ✓ Product search functionality"
echo "   ✓ Multi-platform price comparison"
echo "   ✓ Material Design UI"
echo "   ✓ RecyclerView with CardView"
echo "   ✓ ViewModel + LiveData architecture"
echo "   ✓ ViewBinding enabled"
echo "   ✓ Lowest price highlighting"
echo ""
echo "📦 To build this project in Android Studio:"
echo "   1. Open Android Studio"
echo "   2. Select 'Open an Existing Project'"
echo "   3. Navigate to this project directory"
echo "   4. Wait for Gradle sync to complete"
echo "   5. Click 'Run' to build and deploy to emulator/device"
echo ""
echo "🔧 To build from command line (requires Android SDK):"
echo "   ./gradlew assembleDebug"
echo ""
echo "========================================="
echo "Project ready for Android Studio!"
echo "========================================="
