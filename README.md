# ERAU Parking Finder — Campus Management & Transit Engine

A multi-tier software engineering system built to optimize, track, and validate real-time university parking facility allocations, institutional user registry streams, and chronological vehicle check-in/check-out timing profiles. The project features a robust Java-based blueprint and execution model integrated with an interactive, responsive web deployment wrapper.

---

## 🏗️ Technical Architecture Overview

This application implements a decoupled, multi-tier execution paradigm ensuring an explicit **Separation of Concerns (SoC)**. The software lifecycle progressed from initial structural data specifications down into an asynchronous, browser-based user client.

                ┌───────────────────────────────┐
                │       User / Browser          │
                │  (index.html / signup.html)   │
                └───────────────────────────────┘
                                │
     Submits Auth / Ingress     │    Triggers Action
                                │    (dashboard.html)
                                ▼
                ┌───────────────────────────────┐
                │    Interface Script Events    │
                │  (Interaction-For-Website.js) │
                └───────────────────────────────┘
                                │
                                │ Directs Data & State Updates
                                ▼
                ┌───────────────────────────────┐
                │     Client Web Engine Layer   │
                │   (parking-lot-backend.js)    │
                └───────────────────────────────┘
                                │
         Mirrors Core Architectural Blueprint Specifications
                                ▼
                ┌───────────────────────────────┐
                │    Java Systems Blueprint     │
                │   (ParkingLot / Manager)      │
                └───────────────────────────────┘

The system is partitioned into four core operational domains:
1. **Core Capacity Engine (Java Specification Layer):** Models spatial boundaries, processes vehicle ingress/egress updates, maintains permit type validation matrices, and triggers alert thresholds.
2. **Identity & Authentication Registry:** Enforces institutional credentials, validates structural identity profiles, and streams text records to permanent storage.
3. **Chronological Auditing Track:** Formulates server-side database mocks to track, increment, and record vehicular check-in/check-out duration indices.
4. **Production Web Interface Wrapper:** Translates the backend algorithmic math rules and lot limits into a live user-facing visual grid utilizing browser storage state persistence.

---

## 🛠️ Technical Skill Matrix Demonstrated

* **Backend Software Engineering:** Object-Oriented Design (OOD), test-harness implementation, runtime state management, dynamic configuration parsing, and algorithm mapping.
* **Systems Analysis & Quality Assurance:** Cross-language logic tracing, boundary-value testing, use-case mapping, and full-stack integration validation.
* **Languages & Environments:** Java (JDK 8+ Core Engine), JavaScript (ES6 Frontend Interface), HTML5, CSS3.
* **Data Structures & Collections:** High-efficiency data modeling and runtime access via `HashMap`, `HashSet`, and `ArrayList`.
* **Defensive Software Engineering:** Multi-tier `try-catch` block patterns targeting parsing anomalies (`NumberFormatException`, `IllegalArgumentException`, `IOException`).
* **Asynchronous Web Integration:** Client-side state persistence matching asynchronous browser events through stateless Document Object Model (DOM) rendering arrays.

---

## 📂 Repository Directory Layout

The workspace isolates the central architectural blueprints inside a dedicated backend core tier, completely separated from the visual production client assets:

campus-parking-management-engine/  
├── backend-core/              # Core Java Architecture & Simulation Tier (Authored by @cdaily1)
│   ├── Main.java                  # Standalone local test driver and logic verification harness
│   ├── ParkingLot.java           # Lot entity tracking, permit allocation, and threshold math
│   └── ParkingLotManager.java    # Dynamic double-delimiter configuration parser string engine
├── web-production/                # Production Frontend Client Deployment Files (Authored by @Domz12345)
│   ├── index.html                 # Application portal entryway and login panel UI
│   ├── signup.html                # User registration form with permit selection UI
│   ├── dashboard.html             # Real-time parking allocation interactive grid view
│   ├── style.css                  # Typography variables, custom styles, and responsive layout rules
│   ├── parking-lot-backend.js     # JavaScript translation of the Java logic constraints
│   ├── Interaction-For-Website.js # DOM manipulation scripts, form submit listeners, and state hooks
│   └── 1.png                      # Graphical interface layout asset
├── .gitignore                     # Git configuration specifying ignored target build artifacts (*.class)
└── README.md                      # Systems analysis documentation, QA matrices, and team directory

📝 Systems Engineering & Quality Assurance Documentation
Derived from the system's official design specifications, the application was engineered under strict software constraints to maintain structural data alignment between backend logic patterns and frontend web wrappers.

1. Product Scope & Operational Parameters

The system functions as an institutional real-time parking spot finder and status tracking platform.

Target Audience: Institutional commuters (students, faculty, staff) and parking network administrators.

Access Control Guardrails: The authentication framework is explicitly sandboxed to enforce institutional data safety. The entry validation loops reject any registration parameters that do not map directly to official domains (@my.erau.edu or @erau.edu).

2. High-Level Use Cases Monitored

Use Case 1: Account Provisioning: User inputs first name, last name, valid institutional email, password, and parking pass color. The registry maps the parameters, ensures domain compliance, and commits the entry.

Use Case 2: Real-Time Availability Check: Commuter accesses the dashboard. The system evaluates the permit scope and filters the visual interface to display only the lots matching the user's specific access tier.

Use Case 3: Space Check-In/Check-Out: User parks or leaves a lot via the UI. The underlying logic checks boundary bounds, alters active vacancy numbers, and commits time-stamping metadata logs.


### 3. Functional Specification & Cross-Language Logic Mirroring

To drive the web views, the core Java validation algorithms and mathematical definitions were translated into browser-side JavaScript utilities. The table below traces this precise logic translation:

| Feature Target | Java Architecture Specification (`.java`) | Production Frontend Web Translation (`.js`) |
| :--- | :--- | :--- |
| **Capacity Warning Alert** | `(capacity - occupied) <= nearFullThreshold` | `(this.capacity - this.occupied) <= this.nearFullThreshold` |
| **Permit Level Security** | Cross-checks lot parameter strings against the active user object variables. | Evaluates `this.allowedPermitTypes` arrays matching current browser session properties. |
| **Ingress Spot Allocation** | Bounds check `occupied < capacity` before executing state increment `occupied++`. | Validates lot space bounds before modifying client-side view elements. |
| **Egress Spot Release** | Bounds check `occupied > 0` before running state decrement `occupied--`. | Safeguards tracking counts with `this.occupied > 0` boundary protection. |

4. Integration Quality Assurance & Test Matrix
While the final full-stack deployment utilizes client-side web engines to run inside the web browser, the core backend logical system modules were evaluated locally inside a standalone test driver (Main.java). This custom-built test harness verified object behavior, configuration parsing rules, and algorithmic edge cases before logic schemas were finalized:

Test Profile 01: Underflow Boundaries (The "Ghost Vehicle" Paradox)

Objective: Attempt to dispatch vehicle exit requests (leaveLot()) against an entirely vacant parking asset tracking array.

System Response: Conditional safeguards block variable mutation once values drop to zero, successfully protecting the system from negative integer data corruption.

Test Profile 02: Over-Allocation Bounds (The Overflow Paradox)

Objective: Stress-test entry limits by pushing active incoming parkCar() requests directly into a structural lot array where occupied == capacity.

System Response: The engine short-circuits the mutation loop, handles the capacity barrier gracefully, flags the interface, and leaves total lot values unaffected.

Test Profile 03: String Formatting & Malformed Parameter Processing

Objective: Inject malformed lines, empty strings, or non-numeric metadata directly into the double-delimiter dataset parser engine.

System Response: Nested try-catch blocks capture execution failures (NumberFormatException), output explicit debugging notifications, isolate the malformed data string, and ensure the active execution engine does not crash.

👥 Team & Contributions
This application was engineered as a collaborative software development project. Source-code modules, system parameters, and architectural domains are mapped below to preserve exact team attribution:

Charles Daily (@cdaily1) – Backend Software Engineer & Systems Analyst

Engineered and programmed the complete core backend processing architectures, operational simulation models, and standalone testing executables (ParkingLot.java, ParkingLotManager.java, and Main.java).

Developed the nested data tokenization string parsing engines using double-delimiters (.split(",") and .split("\\|")) to initialize lot metadata arrays in memory.

Formulated edge-case test profiles, integration quality assurance checks, and architectural boundary rules to guarantee system stability.

Compiled comprehensive system analysis documentation tracing the cross-language translation mappings between Java blueprints and JavaScript engine logic.

Dominic Ziccardi (@Domz12345) – Full-Stack Web Interface Developer

Authored the production web layouts, responsive user views, forms, and custom stylesheets (index.html, dashboard.html, signup.html, and style.css).

Programmed the application state event listeners (Interaction-For-Website.js) managing active login and signup submissions.

Directly adapted the underlying Java architectural constraints into stateless, asynchronous browser components (parking-lot-backend.js) driven by localStorage persistence.

Jayda Miller (@Millj33) – User Authentication Systems Developer

Modeled the foundational user identity entities (User.java) and authored file stream serialization rules (UserRegistration.java) using sequential I/O patterns.

Programmed initial console authentication validation filters, mapping verification queries explicitly to institutional domain parameters (@erau.edu / @my.erau.edu).

Daryela Cisneros (@cisnerd4) – Data Auditing & Tracking Engineer

Engineered the chronological logging data structures and tracking models regulating system timing layers (VehicleTimeStamp.java and VehicleTimeStampDB.java).

Programmed the text database pipeline files writing audits to permanent logs (TimeStampRecord.java) and authored console test runners (VehicleTimeStampTest.java) to validate time-stamping increment routines.