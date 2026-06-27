# Mod Day Counter

A premium, lightweight **Fabric mod** for Minecraft 26.2 that persists and displays a counter of the days passed in-game. Specifically, this counter increments each time a player skips the night by sleeping.

---

## 🌟 Features

* **Sleeping Day Tracker**: Automatically increments the count when the night is successfully skipped by players sleeping in beds.
* **Persistent World Data**: Count is saved automatically inside the world's directory using Minecraft 26.2's new codec-based serialization (`SavedDataType` and `RecordCodecBuilder`), preventing progress loss on restarts.
* **Top-Right HUD Display**: Displays the current count (`Day X`) in the top-right corner of the screen using the modern Fabric `HudElementRegistry`.
* **F1 Interface Toggle**: Automatically hides the overlay when the GUI is toggled off (F1 key) for screenshot compatibility.
* **Server-to-Client Synchronization**: Fully integrated custom packet payloads (`SleepCountPayload`) ensure counts stay synced in multiplayer and singleplayer worlds alike.

---

## ⚙️ Requirements

* **Minecraft**: `26.2`
* **Fabric Loader**: `0.15.0` or newer
* **Fabric API**: `0.153.0` or newer
* **Java Development Kit**: JDK 25 or 26

---

## 🛠️ Contributor Commands

Contributors can manage and build the mod using the following Gradle commands. Make sure you have your `JAVA_HOME` pointing to a JDK 25+ installation (e.g., `/opt/homebrew/opt/openjdk` on macOS).

### 1. Compile and Build
Builds the production-ready mod JAR file (remapped and ready for use).
```bash
JAVA_HOME=/opt/homebrew/opt/openjdk ./gradlew clean build
```
The output JAR file will be generated in `build/libs/mod_day_counter-1.0.0.jar`.

### 2. Launch Development Client
Runs a test instance of Minecraft with the mod preloaded for debugging.
```bash
JAVA_HOME=/opt/homebrew/opt/openjdk ./gradlew runClient
```

### 3. Launch Development Server
Runs a test instance of a dedicated server with the mod preloaded.
```bash
JAVA_HOME=/opt/homebrew/opt/openjdk ./gradlew runServer
```

---

## 🚀 Supporter & Testing Commands

To run this mod in your normal Minecraft Launcher instance, copy the built jar to your local game `mods` folder:

### Copy to Local Mods Folder (macOS)
```bash
cp build/libs/mod_day_counter-1.0.0.jar ~/Library/Application\ Support/minecraft/mods/
```

### Copy to Local Mods Folder (Windows PowerShell)
```powershell
Copy-Item "build/libs/mod_day_counter-1.0.0.jar" -Destination "$env:APPDATA\.minecraft\mods"
```
