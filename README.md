# 🎸 Music Studio Management System

A Java-based CLI application designed to streamline music studio rental operations, inventory management, preset instrument selection, and automated utility cost estimation.

---

## 🛠️ Key Features
- **Preset Model via Enums:** Standardized instrument selection (`GuitarModel`, `KeyboardModel`) using parameterized Enums to enforce data integrity and eliminate manual entry errors.
- **Fast Catalog Search:** Integrated O(1) lookup mechanism utilizing a `HashMap` data structure based on registration codes.
- **Functional Calculations (Stream API):** Functional data aggregation for total rental revenue and operational electricity costs via Java Stream API (`mapToInt`, `filter`, `sum`).
- **Defensive Input Validation:** Interactive exception handling (`try-catch`) protecting user input flows from runtime type mismatch errors.

---

## 🏗️ Architecture & OOP Design Patterns
Built on Object-Oriented Programming (OOP) best practices and clean code principles:
- **Abstraction & Inheritance:** `MusicalInstrument` serves as the abstract base class for `Guitar` and `Keyboard`.
- **Interface Segregation:** `Powerable` defines the contract for electrical-dependent instruments.
- **Polymorphism:** Dynamic runtime method invocation and type checking (`instanceof`).
- **Encapsulation:** Restricted member access with immutability where applicable and clean accessor methods.

---

## 🛠️ Tech Stack & Requirements
- **Language:** Java 8+
- **Build / IDE Compatibility:** NetBeans / IntelliJ IDEA / VS Code / Eclipse
- **Core Libraries:** Java Collections Framework, Java Stream API

---

## 👨‍💻 Author
**Ranggah Rajasa Rudiwangsa**  
- GitHub: [@ranggahrajasa](https://github.com/ranggahrajasa)

---

## 🚀 Getting Started

### Prerequisites
Make sure you have **JDK 8** or higher installed on your system.

### Installation & Execution
1. **Clone the repository:**
   ```bash
   git clone https://github.com/ranggahrajasa/studio-musik-java.git

2. **Navigate to the project directory:**
   ```bash
   cd studio-musik-java

3. **Open in your preferred IDE and run the main entry point class:**
   ``` bash
   com.mycompany.Studio.MainInventory.java
