# Eco-Track Project Notes

## System Overview
**Project:** Eco-Track – Smart Waste Management Monitoring System  
**Institution:** Narsimha Reddy Engineering College  
**Language:** Java (Console Application)

## Program Flow

```text
Start
  │
  ▼
Initialize 5 bins & LOCATION[]
  │
  ▼
Display Menu (1–5)
  ├── 1. Enter Bin Fill Levels (validates 0–100)
  ├── 2. Show Bin Status (classifies status, estimates overflow hrs, alerts if >= 90%)
  ├── 3. Generate Collection Route (sorts descending, shows bins >= 50%)
  ├── 4. Hazardous Waste Mode (Hospital Gate alert & RESTRICTED notice)
  └── 5. Exit
```

## Classification Rules

| Fill Level (%) | Status | Overflow Alert | Included in Collection Route |
| :---: | :---: | :---: | :---: |
| `0 – 19` | `EMPTY` | No | No |
| `20 – 49` | `LOW` | No | No |
| `50 – 79` | `MEDIUM` | No | Yes |
| `80 – 89` | `FULL` | No | Yes |
| `90 – 100` | `FULL` | Yes | Yes |

## Overflow Time Estimation Formula
```text
hoursToOverflow = (100 - fill) / 5
```
Assumes a constant fill rate of 5% per hour (integer division).

## Suggested Test Values for Live Demo
Use these inputs during Option `1` to demonstrate every branch of the program:
- Bin 1 (`Market Road`): `92` → `FULL`, triggers `ALERT` (≥ 90%), Stop 1 in route
- Bin 2 (`Bus Stand`): `65` → `MEDIUM`, included in route
- Bin 3 (`City Park`): `30` → `LOW`, excluded from route
- Bin 4 (`Hospital Gate`): `85` → `FULL`, included in route (no overflow alert)
- Bin 5 (`College Campus`): `10` → `EMPTY`, excluded from route

Also test an invalid value such as `120` or `-5` to show input validation.
