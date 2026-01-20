# Project 2: Premium Discount Eligibility System

## Group Members
- **Student Name**: Baker Omar Abed Alfattah Aladham  
- **Student ID**: [2137952]  

- **Student Name**: Wael Mohammad Hasan Rawshdeh 
- **Student ID**: [2037774]  

---

## Project Overview
This project implements a **DiscountCalculator** system that calculates premium discounts based on customer status, purchase history, and newsletter subscription. The project demonstrates formal Model-Driven Test Design (MDTD) using:
- Input Space Partitioning (ISP)
- Pair-Wise Coverage (PWC)
- Infeasibility Analysis

---

## Project Structure
```
discount-calculator-project/
├── README.md
├── pom.xml
├── docs/
│   ├── IDM_Table.md
│   └── PWC_Analysis.md
├── src/
│   ├── main/java/com/discount/
│   │   └── DiscountCalculator.java
│   └── test/java/com/discount/
│       └── DiscountCalculatorTest.java
```

---

## System Requirements

### Functional Requirements
1. **Base Discount**: All customers receive a 5% base discount
2. **Subscription Bonus**: +2% if subscribed to newsletter
3. **Customer Type Bonus**:
   - NEW: +0%
   - REGULAR: +3%
   - PREMIUM: +5%
4. **Loyalty Bonus**: +5% if totalOrdersInLastYear ≥ 10
5. **Exclusion Rule**: NEW customers cannot have 10+ orders (throws IllegalArgumentException)
6. **Maximum Discount**: Capped at 15%

---

## How to Build and Run

### Prerequisites
- Java JDK 11 or higher
- Maven 3.6 or higher

### Build the Project
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Generate Test Report
```bash
mvn surefire-report:report
```

---

## Documentation
- **Input Domain Model (IDM)**: See `docs/IDM_Table.md`
- **Pair-Wise Coverage Analysis**: See `docs/PWC_Analysis.md`

---

## Test Coverage Summary
- **Total PWC Requirements**: 16 pairs
- **Infeasible Requirements**: 1 pair (NEW customer with 10+ orders)
- **Feasible Requirements**: 15 pairs
- **Test Cases Implemented**: 9 JUnit tests covering all 15 feasible pairs + 1 test for infeasible case

---

## Repository Information
- **GitHub Repository**: [Your Private Repository URL]
- **Instructor Access**: Granted to [Instructor GitHub Username]

---

## Notes
This project fulfills all requirements for Project 2 of the Software Testing course, including:
- ✅ Formal Input Domain Modeling
- ✅ Complete Pair-Wise Coverage derivation
- ✅ Infeasibility analysis and justification
- ✅ Full JUnit test automation
- ✅ Proper documentation and version control
