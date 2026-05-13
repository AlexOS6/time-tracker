# JavaFX Time-Tracker Application
#### author Alex O'Sullivan
#### Java25

## Description
A lightweight JavaFX desktop application that runs a stopwatch and tracks time, 
using persistent storage to save state upon closing and reopening.
Users can pause, reset, or export tracked time to a monthly report text file.
---
## Features
- Start/Pause timer
- Reset timer
- Export monthly time report to a .txt file.
- Automatically saves timer state between sessions.
- JavaFX desktop interface
---
## Tech Stack
- Java 25
- JavaFX 26
- Gradle (Kotlin DSL)
- CSS (JavaFX styling)
---
## Installation
#### Clone the repository and open the directory
```bash
git clone https://github.com/AlexOs6/time-tracker.git
cd time-tracker
```
---
## Running the Application
In the time-tracker directory:
#### macOS
```bash
./gradlew run
```
#### Windows (Command Prompt)
```bash
gradlew run
```
---
## Data Files
The application generates local files:
- 'timetracker.properties': stores timer state
- 'Month_Report.txt': exported monthly report
---
## Project Structure
```text
src/
 └── main/
     ├── java/
     │    └── ie/alexos/timetracker/
     │         Exporter.java
     │         Main.java
     │         TimerStorage.java
     │         TimeUtil.java
     └── resources/
          style.css
```
---
## Screenshot
![Screenshot](docs/screenshot.png)