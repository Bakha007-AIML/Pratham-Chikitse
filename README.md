# Pratham-Chikitse (ಪ್ರಥಮ ಚಿಕಿತ್ಸೆ)

Offline-first Android first-aid emergency guide for rural Karnataka.

## Stack

- Kotlin, MVVM, Hilt
- Firebase Auth, Firestore, Analytics, Crashlytics
- Room for offline emergency and hospital data
- DataStore preferences
- ViewPager2, RecyclerView, Material Components
- Android TextToSpeech with Kannada `Locale("kn", "IN")` fallback to English

## Setup

1. Open this folder in Android Studio.
2. Create a Firebase Android app with package name `com.prathamchikitse`.
3. Replace `app/google-services.json` with the real file downloaded from Firebase Console.
4. Enable Firebase Authentication providers:
   - Email/Password
   - Google Sign-In
5. Enable Cloud Firestore, Analytics, and Crashlytics.
6. Build and run:

```bash
./gradlew :app:assembleDebug
```

## Notes

- The Room database seeds 20 emergency topics and 15 Karnataka hospitals on first launch.
- Home screen data is loaded from Room so the emergency grid is available offline.
- Firestore history and profile writes are guarded with Crashlytics logging and graceful fallbacks.
- The included `google-services.json` is a development placeholder and must be replaced for real Firebase calls.
