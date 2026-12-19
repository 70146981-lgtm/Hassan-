BLOODLINK - BLOOD DONOR APP
Android Studio | Java | XML

PROJECT OPENING
1. Extract the project ZIP.
2. Open Android Studio and choose Open.
3. Select the BloodDonorApp_Easy project folder (the folder containing settings.gradle).
4. Allow Android Studio to sync the Gradle project. Internet may be required to download dependencies.
5. Run the app on an Android emulator or device (minimum Android 7.0 / API 24).

MAIN FEATURES ALREADY IN THIS PROJECT
- Register and login using the local Room database.
- Donor and recipient account types.
- Donor availability switch.
- Create blood requests and view matching requests.
- Donor can accept a request; recipient can mark it completed.
- Blood group compatibility matching in MainActivity.
- SharedPreferences login session.
- Notification channel and local notifications.
- AlarmManager donation reminder (demo interval: 15 minutes).
- JobScheduler checks for pending requests.
- Settings screen with notification switches and city preference.
- Updated red-and-white BloodLink interface using Java and XML.
- RecyclerView with a custom Adapter and ViewHolder (card layout) for the blood requests list.

IMPORTANT NOTES
- Notifications currently implemented in this project are LOCAL notifications. Firebase Cloud Messaging (FCM) push notifications are not active yet.
- To enable real FCM push notifications, create a Firebase project, register the Android app with package name com.example.blooddonor, download google-services.json into the app/ folder, and complete the Firebase Gradle/plugin setup. This configuration is unique to the Firebase project and cannot be generated without its owner configuration.
- GPS / live location is not implemented.
- The supplied source archive contained gradle-wrapper.properties, but did not contain the Gradle wrapper scripts (gradlew / gradlew.bat) or gradle-wrapper.jar. Open and sync the project through Android Studio; if Android Studio asks for a Gradle wrapper, generate it from the installed Gradle 8.2 distribution.

TEST FLOW
1. Register a Recipient account (for example, blood group A+).
2. Register a Donor account (for example, O-).
3. Login as Recipient and create a blood request.
4. Logout, login as Donor, and tap a compatible pending request to accept it.
5. Logout, login as Recipient, and tap the accepted request to mark it completed.
6. Open Settings to change city and notification preferences.

COURSE CONCEPTS USED
Java, XML layouts, RecyclerView / Adapter / ViewHolder, Room Entity / DAO / Database, LiveData, ViewModel,
SharedPreferences, PreferenceFragmentCompat, Notification Channel,
NotificationCompat, BroadcastReceiver, AlarmManager, and JobScheduler.
