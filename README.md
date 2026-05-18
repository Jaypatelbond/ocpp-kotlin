# OCPP Kotlin

[![](https://jitpack.io/v/jaypatelbond/OCPPKotlin.svg)](https://jitpack.io/#jaypatelbond/OCPPKotlin)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A comprehensive, type-safe **OCPP (Open Charge Point Protocol)** client library for Kotlin and Android.

## ✨ Features

- 🔌 **OCPP 2.0.1 & 1.6** support
- 📱 **Android-First** - Lifecycle-aware components
- 🔒 **Type-Safe** - Compile-time safety
- ⚡ **Coroutines** - Modern async patterns
- 🔄 **Auto-Reconnect & Offline Queue** - Automatic local buffering of outgoing packets when offline
- 🧠 **Smart Charging** - Stacking calculators to merge overlapping charging schedules

## 📦 Installation

```kotlin
dependencies {
    implementation("com.github.Jaypatelbond.ocpp-kotlin:ocpp-core:1.2.0")
}
```

## 🔄 Offline Message Queue

When the network is down, the library automatically queues outgoing packets in a local queue:

```kotlin
val transport = OkHttpOcppTransport(
    offlineQueue = MemoryOfflineQueue()
)
```

## 🧠 Smart Charging

Stack multiple charging profiles by level and priority to find composite limits:

```kotlin
val calculator = CompositeScheduleCalculator()
val limit = calculator.calculateCompositeLimit(activeProfiles, currentTime)
```
