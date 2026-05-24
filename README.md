# My Orders UI Clone

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![UI](https://img.shields.io/badge/UI-XML-0A84FF)](https://developer.android.com/guide/topics/ui/declaring-layout)
[![Build](https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle&logoColor=white)](https://gradle.org/)
[![License](https://img.shields.io/badge/License-MIT-black)](LICENSE)

A clean Android Native implementation of a My Orders interface clone, focused on pixel-close UI recreation with maintainable XML and Kotlin.

---

## Overview

This project demonstrates an Android Native UI implementation using:

- XML layouts for precise view composition
- Kotlin for activity, models, and adapter logic
- RecyclerView for scalable order list rendering
- Lightweight structure suitable for UI-focused assignments and showcases

---

## Preview

Visual preview of the implemented screens is available below in the Screenshots section.

---

## Features

- Pixel-close UI recreation
- RecyclerView-based order listing
- Interactive tabs
- Click/press visual effects
- Bottom navigation
- Responsive layout behavior across screen sizes
- Clean XML architecture

---

## Tech Stack

- Android
- Kotlin
- XML
- RecyclerView
- ConstraintLayout

---

## Project Structure

```text
.
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/
│       └── res/
├── gradle/
│   └── wrapper/
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── LICENSE
├── README.md
└── settings.gradle
```

---

## Setup

1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle sync to complete.
4. Run the app on an emulator or Android device.

---

## Implementation Notes

- Icons are managed through drawable resources for consistency and easy replacement.
- UI sections are built with reusable XML components where practical.
- Architecture is intentionally minimal to keep the project easy to read and evaluate.

---

## Performance

- Optimized drawable/resource usage
- Reduced view nesting in XML where possible
- Cleaned dependency surface for faster sync/build and lower maintenance

---

## Screenshots

Place screenshots in the following paths and update as needed:

![Home Screen](assets/screenshots/home.png)
![Orders List](assets/screenshots/orders-list.png)
![Order Details](assets/screenshots/order-details.png)

---

## Future Improvements

- Add dark theme parity
- Add UI snapshot tests
- Introduce modularization if project scope grows

---

## License

MIT
