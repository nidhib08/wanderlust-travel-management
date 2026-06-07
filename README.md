# Wanderlust — Travel Management System

A console-based Java travel management application that allows customers to browse, filter, and book curated tour packages across India — with admin functionality to manage the package catalogue.

---

## Tech Stack

| Component | Technology |
|---|---|
| Language | Java |
| Data Structures | LinkedHashMap, ArrayList |
| OOP | Encapsulation, Modular design |
| Date/Time | java.time (LocalDate, LocalDateTime) |
| Input | java.util.Scanner |

---

## Features

### Customer
- Browse 9 curated tour packages across India
- View specialty categories — Chota Break, Youth Adventure, Spiritual, Honeymoon
- **Search by city** — find packages containing a specific destination
- **Filter by budget** — view only packages within a specified price range
- View day-by-day itinerary for each package
- Hotel room booking using 2D array — floor and room selection
- Price calculation with 18% GST and food charges
- Email validation with while-loop retry
- Final bill generation with customer details, dates, and total cost

### Admin
- Add new tour packages with itinerary
- Remove existing specialty categories
- View updated package catalogue

---

## Data Structure Design

**Why LinkedHashMap?**

LinkedHashMap was chosen over HashMap because it maintains **insertion order** — packages are displayed in the order they were added, giving a natural and consistent browsing experience for customers. HashMap would randomise the display order on each run.

```java
// Nested LinkedHashMap structure
LinkedHashMap<String, LinkedHashMap<String, String>> tourDetails
// Outer key: Tour ID (e.g. "2100")
// Inner map: package details (name, cities, days, specialization)
```

---

## Tour Packages

| ID | Package | Cities | Days | Category |
|---|---|---|---|---|
| 2100 | Magical Manali | Manali, Delhi | 6 | Chota Break |
| 2101 | Unparalleled Kerala | Kochi, Munnar | 4 | Chota Break |
| 2102 | Historical Maharashtra | Mumbai, Nashik, Aurangabad | 4 | Chota Break |
| 2103 | Amazing Goa | Panji, Candolim | 3 | Youth Adventure |
| 2104 | Offbeat Andaman | Port Blair, Mayabundar | 8 | Youth Adventure |
| 2105 | Mesmerizing Kedarnath | Kedarnath, Badrinath | 5 | Spiritual |
| 2106 | Divine Odyssey Orissa | Bhubaneswar, Puri | 4 | Spiritual |
| 2107 | Ooty & Mysore with Bangalore | Bangalore, Mysore, Ooty | 5 | Honeymoon |
| 2108 | Colourful Rajasthan | Jaipur, Jodhpur, Jaisalmer, Udaipur | 8 | Honeymoon |

---

## Price Calculation

```
Total = (Base Price × Members) + (Base Price × Members × 0.18 GST) + (300 × Members food charge)
```

---

## Project Structure

```
wanderlust-travel-management/
├── src/
│   └── WanderlustTours.java    ← complete application
├── .gitignore
└── README.md
```

---

## How to Run

**Requirements:** Java JDK 8+

```bash
# Compile
javac src/WanderlustTours.java -d out/

# Run
java -cp out/ Test
```

---

## OOP Concepts Applied

- **Encapsulation** — customer data (name, email, age) managed within the MiniProject class
- **Modular design** — separate methods for each feature (search, sort, booking, billing)
- **Exception handling** — try-catch for date parsing, while-loop for email validation
- **Java Collections Framework** — LinkedHashMap for ordered package storage and retrieval

---

## Author

Nidhi Borkar — Computer Engineering, Cummins College of Engineering for Women, Pune
