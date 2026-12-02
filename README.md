# DOODLE DON — Android foundation

Version: 0.1.0  
Package: `com.doodledon.app`  
Platform: Native Android (Kotlin + Jetpack Compose)

## Included in this foundation
- Native Android application structure
- DOODLE DON home screen and initial visual identity
- Navigation to Play, Create Room, Join Room, Profile, Customisation, Leaderboard and Settings
- Local display-name editing
- Room entry UI with input validation
- Responsive Compose layouts and lightweight UI components

## Important implementation status
This is the first foundation milestone, NOT a finished multiplayer game.
Create Room, Quick Play and server-side Join Room are intentionally not represented as working multiplayer features yet. They require a real authoritative backend, room/session handling and WebSocket integration.

## Open in Android Studio
1. Extract the ZIP.
2. Open the `DOODLE_DON_Android` folder in Android Studio.
3. Install/use JDK 17.
4. Allow Gradle sync to complete.
5. Run the `app` configuration on an Android device or emulator.

The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Compose BOM 2024.12.01, compile SDK 35 and minimum SDK 23.

## Next milestones
1. Refine the visual identity and navigation.
2. Implement the drawing canvas and local turn prototype.
3. Design the backend protocol and authoritative room state.
4. Add WebSocket multiplayer, server timers, word secrecy and scoring.
5. Add progression, moderation, testing and release configuration.

## Ownership and secrets
Keep signing keys, backend credentials and production secrets out of source control.
