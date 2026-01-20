# Input Domain Model (IDM) Table

## Characteristics and Choices

The input domain for the `calculateDiscount` method consists of three characteristics, each partitioned into disjoint and complete choices (blocks).

| Characteristic ID | Characteristic Name | Choices (Blocks) | Description |
|-------------------|---------------------|------------------|-------------|
| **C1** | `customerType` | **C1.1**: "NEW"<br>**C1.2**: "REGULAR"<br>**C1.3**: "PREMIUM" | The type of customer:<br>- NEW: New customer (+0% bonus)<br>- REGULAR: Regular customer (+3% bonus)<br>- PREMIUM: Premium customer (+5% bonus) |
| **C2** | `totalOrdersInLastYear` | **C2.1**: [0-9] (Less than 10 orders)<br>**C2.2**: [10+] (10 or more orders) | Number of orders in the last year:<br>- [0-9]: Does not qualify for loyalty bonus<br>- [10+]: Qualifies for +5% loyalty bonus |
| **C3** | `isSubscribedToNewsletter` | **C3.1**: true<br>**C3.2**: false | Newsletter subscription status:<br>- true: Subscribed (+2% bonus)<br>- false: Not subscribed (+0%) |

---

## Partitioning Justification

### C1: customerType
- **Disjoint**: Each customer can only belong to one type (NEW, REGULAR, or PREMIUM)
- **Complete**: All possible customer types are covered as per requirements
- **Basis**: Functional Requirement #3 specifies three distinct customer types with different discount bonuses

### C2: totalOrdersInLastYear
- **Partition Point**: The value 10 is critical because it determines eligibility for the loyalty bonus
- **Disjoint**: A value cannot be both less than 10 and greater than or equal to 10
- **Complete**: All non-negative integers are covered by these two blocks
- **Basis**: Functional Requirement #4 states "If totalOrdersInLastYear is 10 or more, add 5% discount"
- **Choice Selection**:
  - **C2.1 [0-9]**: Representative value = 5 (typical case with no loyalty bonus)
  - **C2.2 [10+]**: Representative value = 15 (typical case with loyalty bonus)

### C3: isSubscribedToNewsletter
- **Disjoint**: Boolean values are mutually exclusive (true or false)
- **Complete**: Boolean type has only two possible values
- **Basis**: Functional Requirement #2 specifies newsletter subscription affects discount

---

## Summary
- **Total Characteristics**: 3
- **Total Choices**: 3 + 2 + 2 = 7 choices
- **Input Space Size**: 3 × 2 × 2 = 12 possible input combinations

**Note**: Due to the Exclusion Rule (Requirement #5), not all 12 combinations are valid. The combination of (NEW, 10+ orders) is explicitly infeasible.
