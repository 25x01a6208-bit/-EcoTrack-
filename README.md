# Eco-Track – Smart Waste Management Monitoring System

**Institution:** Narsimha Reddy Engineering College  
**Project Type:** Project-Based Learning (PBL)  
**Programming Language:** Java  
**Repository Name:** `EcoTrack`

---

## 1. Project Introduction

**Eco-Track** is a console-based Java application developed as a Project-Based Learning (PBL) project at Narsimha Reddy Engineering College. It models smart waste monitoring across five city locations by tracking waste bin fill levels, classifying each bin's status, alerting operators about potential overflows, generating a priority-based collection route, and providing a hazardous waste response mode.

---

## 2. Abstract

Urban waste collection often follows fixed schedules rather than actual bin fill levels, leading to overflowing bins in busy areas and unnecessary trips to mostly empty locations. **Eco-Track** demonstrates a lightweight software approach to waste monitoring using Java. The program accepts fill-level readings (0–100%) for five predefined bin locations, classifies each bin (`EMPTY`, `LOW`, `MEDIUM`, `FULL`), estimates hours remaining before overflow, triggers alerts at or above 90% fill, sorts bins with 50% or higher fill level in descending order to build an optimized collection route, and supports a dedicated hazardous waste alert mode for Hospital Gate.

---

## 3. Problem Statement

Traditional waste collection systems lack real-time visibility into bin capacity:
- Waste bins in high-traffic areas overflow before scheduled pickup.
- Collection vehicles waste time checking bins that are mostly empty.
- No clear priority order exists for collecting full bins first.
- Hazardous waste incidents require immediate isolation and special dispatch alerts.

Eco-Track addresses these problems through a structured, menu-driven Java monitoring application.

---

## 4. Objectives

- Monitor fill levels (0–100%) for five key waste bin locations with input validation.
- Automatically classify each bin's status based on its fill percentage.
- Estimate approximate hours remaining before each bin overflows.
- Generate immediate overflow alerts for critical bins (90% and above).
- Generate a priority-based collection route ordered from highest to lowest fill level (for bins at 50% or above).
- Provide a hazardous waste response alert for Hospital Gate.

---

## 5. Technologies Used

- **Programming Language:** Java (JDK)
- **Standard Libraries:** `java.util.Scanner`, `java.util.Arrays`
- **Version Control:** Git & GitHub
- **Interface:** Command-Line / Console Application

---

## 6. Data Structures and Algorithms

| Component | Usage in `EcoTrack.java` | Complexity |
| :--- | :--- | :--- |
| `String[] LOCATION` | Stores the 5 fixed bin location names | O(1) lookup by index |
| `int[] fill` | Stores the fill percentage (0–100) for each bin | O(1) read/write |
| `Integer[] order` | Holds bin indices (`0` to `4`) for non-destructive sorting | O(n) space |
| `Arrays.sort()` with lambda comparator | Sorts bin indices descending by fill level (`fill[b] - fill[a]`) | O(n log n) time |
| Conditional Branching (`if-else`, `switch-case`) | Classifies bin status, validates input, triggers overflow alerts, and routes menu actions | O(1) time |
| Loops (`while`, `for`) | Runs the interactive menu and iterates across the 5 bins | O(n) per scan |

*(Here, `n = BINS = 5`.)*

---

## 7. Project Modules

1. **Main Menu Controller (`main`)**
   - Displays the interactive console menu and handles user choices (`1`–`5`) in a loop until exit.
2. **Bin Fill-Level Input Module (Option `1`)**
   - Accepts integer fill levels from `0` to `100` for all 5 bins and re-prompts on invalid values.
3. **Status Classification & Overflow Estimation Module (`getStatus`, `hoursToOverflow`, `overflowAlert`)**
   - Classifies bins using fixed thresholds:
     - `80–100%` → `FULL`
     - `50–79%` → `MEDIUM`
     - `20–49%` → `LOW`
     - `0–19%` → `EMPTY`
   - Estimates remaining hours using `(100 - fill) / 5` (assuming a 5% per hour fill rate).
   - Displays an overflow alert when `fill >= 90`.
4. **Priority-Based Collection Route Module (`collectionRoute`)**
   - Sorts bin indices from highest to lowest fill percentage.
   - Lists collection stops for all bins with `fill >= 50%`.
   - Reports when no bins currently require collection.
5. **Hazardous Waste Mode (`hazardousMode`)**
   - Displays a hazardous waste detection alert for Hospital Gate, notes dispatch of a special collection vehicle, and marks the area as `RESTRICTED` until safe disposal is complete.

---

## 8. Features & Monitored Bin Locations

### Key Features
- Waste bin fill-level monitoring with range validation (`0–100%`)
- Bin status classification (`EMPTY`, `LOW`, `MEDIUM`, `FULL`)
- Overflow alerts at `90%+` fill level with estimated time to overflow
- Priority-based collection route (highest fill level first, threshold `>= 50%`)
- Hazardous waste management mode for Hospital Gate

### Five Monitored Bin Locations
1. **Market Road**
2. **Bus Stand**
3. **City Park**
4. **Hospital Gate**
5. **College Campus**

---

## 9. Repository Structure

```text
EcoTrack/
├── src/
│   └── EcoTrack.java
├── docs/
│   └── PROJECT_NOTES.md
├── screenshots/
│   └── README.md
├── README.md
└── .gitignore
```

---

## 10. Installation Instructions (Windows)

1. **Install Java Development Kit (JDK)**
   - Download an LTS release of JDK (for example, JDK 17 or JDK 21) from Oracle or Eclipse Adoptium (Temurin).
   - Run the installer and accept the option to add Java to `PATH` (or add the JDK `bin` folder to your Windows Environment Variables `Path`).
2. **Verify Java Installation**
   - Open **Command Prompt** or **PowerShell** and run:
     ```powershell
     java -version
     javac -version
     ```
   - Both commands should print version numbers.
3. **Clone This Repository**
   ```powershell
   git clone https://github.com/<your-github-username>/EcoTrack.git
   cd EcoTrack
   ```

---

## 11. How to Compile and Run the Java Code

> **Note:** In Java, a `public class EcoTrack` must be saved in a file named `EcoTrack.java`. This repository stores it at `src/EcoTrack.java`.

### Option A: Recommended (keeps `.class` files in `out/`, ignored by Git)
From the `EcoTrack` root directory:
```powershell
javac -d out src/EcoTrack.java
java -cp out EcoTrack
```

### Option B: Compile and Run Inside `src/`
```powershell
cd src
javac EcoTrack.java
java EcoTrack
```
*(Remember to avoid committing generated `.class` files; `.gitignore` already ignores them.)*

---

## 12. Screenshots

> Replace the instructions below with real screenshots captured after running `EcoTrack.java` on your computer. Save images inside the `screenshots/` folder and then uncomment the Markdown links.

Suggested screenshots to add:
1. `screenshots/menu.png` – Main menu screen
2. `screenshots/bin-status.png` – Bin status output with overflow alert (test with a value `>= 90`)
3. `screenshots/collection-route.png` – Priority-based collection route output
4. `screenshots/hazardous-mode.png` – Hazardous waste mode alert output

Example Markdown once you add the real images:
```markdown
### Main Menu
![Main Menu](screenshots/menu.png)

### Bin Status & Overflow Alert
![Bin Status](screenshots/bin-status.png)

### Optimized Collection Route
![Collection Route](screenshots/collection-route.png)

### Hazardous Waste Mode
![Hazardous Waste Mode](screenshots/hazardous-mode.png)
```

---

## 13. Team Members

*Replace the placeholders below with your actual team details and verified contributions.*

| S.No | Name | Roll Number | GitHub Username | Actual Contribution / Module |
| :---: | :--- | :--- | :--- | :--- |
| 1 | `[Member 1 Name]` | `[Roll No]` | `[@username1]` | `[Actual work completed]` |
| 2 | `[Member 2 Name]` | `[Roll No]` | `[@username2]` | `[Actual work completed]` |
| 3 | `[Member 3 Name]` | `[Roll No]` | `[@username3]` | `[Actual work completed]` |
| 4 | `[Member 4 Name]` | `[Roll No]` | `[@username4]` | `[Actual work completed]` |

---

## 14. Future Enhancements

*(Planned improvements — not yet implemented in the current version.)*

- Integration with IoT ultrasonic sensors for automatic real-time fill-level updates.
- Persistent storage using files or a database to track historical fill trends.
- Web or mobile dashboard with graphical bin status indicators.
- Map/GPS-based route optimization factoring in road distance and traffic.
- Support for dynamic location lists and multi-location hazardous waste detection.
- Input error handling for non-numeric console entries.
