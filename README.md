# Vidya-Vahini 🚌 — Student Commute Buddy
### MindMatrix VTU Internship Program — Project 101

---

## Overview
Vidya-Vahini is a crowdsourced bus status tracker for rural college students.  
If **one student** sees the bus crossing a landmark, they "Ping" the app — all other students on that route get an instant ETA update. It's *Waze for Rural Students*.

---

## Features Implemented
| Feature | Status |
|---|---|
| Route Selection | ✅ Choose College/School route |
| Bus Ping | ✅ "Bus just crossed Bridge" – One tap |
| ETA Display | ✅ "Bus expected at your stop in X mins" |
| Safe-Reach | ✅ Notify parents/friends on arrival |
| Report Breakdown | ✅ Alert all students with one tap |
| Firebase Realtime DB | ✅ Live updates across all devices |
| Firebase FCM | ✅ Push notifications for alerts |
| Simulated Phone Verify | ✅ Login with name + phone |
| Route Line Map | ✅ Horizontal stop-by-stop view |
| Ping History | ✅ Last 10 pings shown per route |

---

## Project Structure
```
app/src/main/java/com/mindmatrix/vidyavahini/
├── model/
│   ├── BusRoute.java          # Route data model
│   └── PingEvent.java         # Ping event data model
├── repository/
│   └── RouteRepository.java   # Firebase CRUD operations
├── ui/
│   ├── SplashActivity.java    # Launch screen
│   ├── LoginActivity.java     # Name + phone login (simulated)
│   ├── MainActivity.java      # Route list
│   ├── MainViewModel.java     # ViewModel (LiveData)
│   ├── RouteDetailActivity.java  # Ping screen, ETA, breakdown
│   ├── RouteAdapter.java      # RecyclerView for routes
│   └── PingHistoryAdapter.java   # RecyclerView for pings
└── utils/
    └── VidyaFirebaseMessagingService.java  # FCM push notifications
```

---

## Setup Instructions

### Step 1 — Firebase Setup (REQUIRED)
1. Go to [https://console.firebase.google.com](https://console.firebase.google.com)
2. Click **Add Project** → name it `VidyaVahini`
3. Click **Add Android App** → package name: `com.mindmatrix.vidyavahini`
4. Download `google-services.json` → **replace** `app/google-services.json`
5. In Firebase Console → **Realtime Database** → Create Database (Test Mode)
6. Firebase Cloud Messaging is enabled by default

### Step 2 — Open in Android Studio
1. Open Android Studio → **File → Open** → select the `VidyaVahini` folder
2. Let Gradle sync complete
3. Connect an Android device (API 21+) or start an emulator

### Step 3 — Run
- Click the ▶ **Run** button
- The app auto-seeds 3 sample routes on first launch

---

## How to Test (Success Criteria)

### ✅ Criteria 1: Ping updates all users instantly
1. Open app on **two devices/emulators** (same Firebase project)
2. Both select the same route
3. Device A taps **Bus Ping** → selects a landmark → Send
4. Device B's ETA updates **within 1–2 seconds** via Firebase Realtime DB

### ✅ Criteria 2: Report a Breakdown
1. Open any route detail screen
2. Tap **⚠ Breakdown** → Confirm
3. The route card turns **red** on all connected devices

### ✅ Criteria 3: Lightweight UI
- Tested on API 21 (Android 5.0) minimum
- No heavy libraries — Firebase + Material Components only
- Works on low-end 1GB RAM devices

---

## Technical Implementation
- **Real-time Updates**: Firebase Realtime Database — all pings trigger `onDataChange` listeners
- **Time/ETA Logic**: Average landmark-to-college times are pre-mapped (simulated)
- **Notifications**: Firebase Cloud Messaging (FCM) for breakdown/safe-reach alerts
- **Route Map**: Horizontal `HorizontalScrollView` showing bus's last known position
- **Safe-Reach**: Logs to Firebase (extend with Cloud Functions → SMS for production)

---

## Extending to Production
- Replace simulated phone verify → Firebase Phone Auth OTP
- Replace ETA simulation → Google Maps Distance Matrix API
- Add Cloud Functions to trigger FCM on breakdown events
- Add GPS tracking for real-time bus position

---

*MindMatrix VTU Internship Program — Confidential*
