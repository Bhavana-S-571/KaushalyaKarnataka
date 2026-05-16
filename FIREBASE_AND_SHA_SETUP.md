# Kaushalya Karnataka Firebase + SHA Setup

## 1. Create Firebase project
1. Open Firebase Console.
2. Create a project named `Kaushalya Karnataka`.
3. Add an Android app with package name `com.kaushalyakarnataka.app`.
4. Download the real `google-services.json` and replace `app/google-services.json` in this project.

## 2. Enable Firebase products
Enable these in Firebase:
- Authentication: Email/Password provider
- Cloud Firestore
- Firebase Storage

Deploy the included rules:
- `firestore.rules`
- `storage.rules`

## 3. Get SHA-1 and SHA-256 signing fingerprints
Preferred method in Android Studio:
1. Open the project.
2. Go to Gradle panel.
3. Run `app > Tasks > android > signingReport`.
4. Copy the `SHA1` and `SHA-256` values for the `debug` variant.
5. Paste them in Firebase Console > Project Settings > Your Android App > SHA certificate fingerprints.
6. Download a fresh `google-services.json` after adding SHA values and replace the old file.

Command-line alternative, if Gradle is installed on your computer:

```powershell
gradle signingReport
```

## 4. Build APK
In Android Studio, use `Build > Build Bundle(s) / APK(s) > Build APK(s)`.

If you install Gradle or add a Gradle wrapper later, you can also run:

```powershell
gradle assembleDebug
```

The debug APK will be generated under:
`app/build/outputs/apk/debug/app-debug.apk`

## 5. What is already implemented
- Kotlin Android app package: `com.kaushalyakarnataka.app`
- Firebase Authentication registration, login, logout, password reset
- Firestore user profiles, service cards, reviews, ratings, notifications
- Firebase Storage upload paths for profile, portfolio, and service images
- Worker/customer role flow
- Worker profile setup
- Service create, edit, delete
- Customer search, worker profile view, hire request, review submission
- Security rules for Firestore and Storage

## Important
The placeholder `google-services.json` lets the project structure stay complete, but real Firebase login/storage will only work after replacing it with the file from your Firebase project.

