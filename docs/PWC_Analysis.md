# Pair-Wise Coverage (PWC) Analysis

## Overview
This document presents the complete Pair-Wise Coverage (PWC) test requirements for the DiscountCalculator system, identifies infeasible requirements, and provides formal justification.

---

## Complete PWC Requirements

### Group 1: C1 × C2 (customerType × totalOrdersInLastYear)

| Pair ID | customerType | totalOrdersInLastYear | Status |
|---------|--------------|----------------------|---------|
| P1 | NEW (C1.1) | [0-9] (C2.1) | ✅ Feasible |
| P2 | NEW (C1.1) | [10+] (C2.2) | ❌ **INFEASIBLE** |
| P3 | REGULAR (C1.2) | [0-9] (C2.1) | ✅ Feasible |
| P4 | REGULAR (C1.2) | [10+] (C2.2) | ✅ Feasible |
| P5 | PREMIUM (C1.3) | [0-9] (C2.1) | ✅ Feasible |
| P6 | PREMIUM (C1.3) | [10+] (C2.2) | ✅ Feasible |

**Subtotal**: 6 pairs (5 feasible, 1 infeasible)

---

### Group 2: C1 × C3 (customerType × isSubscribedToNewsletter)

| Pair ID | customerType | isSubscribedToNewsletter | Status |
|---------|--------------|-------------------------|---------|
| P7 | NEW (C1.1) | true (C3.1) | ✅ Feasible |
| P8 | NEW (C1.1) | false (C3.2) | ✅ Feasible |
| P9 | REGULAR (C1.2) | true (C3.1) | ✅ Feasible |
| P10 | REGULAR (C1.2) | false (C3.2) | ✅ Feasible |
| P11 | PREMIUM (C1.3) | true (C3.1) | ✅ Feasible |
| P12 | PREMIUM (C1.3) | false (C3.2) | ✅ Feasible |

**Subtotal**: 6 pairs (all feasible)

---

### Group 3: C2 × C3 (totalOrdersInLastYear × isSubscribedToNewsletter)

| Pair ID | totalOrdersInLastYear | isSubscribedToNewsletter | Status |
|---------|----------------------|-------------------------|---------|
| P13 | [0-9] (C2.1) | true (C3.1) | ✅ Feasible |
| P14 | [0-9] (C2.1) | false (C3.2) | ✅ Feasible |
| P15 | [10+] (C2.2) | true (C3.1) | ✅ Feasible |
| P16 | [10+] (C2.2) | false (C3.2) | ✅ Feasible |

**Subtotal**: 4 pairs (all feasible)

---

## Summary Statistics

| Metric | Count |
|--------|-------|
| **Total PWC Requirements** | 16 pairs |
| **Feasible Requirements** | 15 pairs |
| **Infeasible Requirements** | 1 pair |
| **Feasibility Rate** | 93.75% |

---

## Infeasibility Analysis

### Infeasible Pair: P2 (NEW, 10+)

**Pair**: (customerType = "NEW", totalOrdersInLastYear = 10+)

**Formal Justification**:

This pair is **infeasible** due to **Functional Requirement #5 (Exclusion Rule)**, which explicitly states:

> *"A customer cannot be both a 'NEW' customer AND have 10 or more total orders in the last year. This combination is infeasible and should result in an IllegalArgumentException in the implemented code."*

**Logical Reasoning**:
1. A "NEW" customer, by definition, is someone who has recently joined and should not have extensive purchase history
2. Having 10 or more orders in the last year indicates an established relationship, contradicting the "NEW" status
3. This represents a **domain constraint** that makes this combination logically impossible in the real-world business context

**Implementation Requirement**:
- The `calculateDiscount` method must throw an `IllegalArgumentException` when invoked with `customerType = "NEW"` and `totalOrdersInLastYear >= 10`
- This ensures the constraint is enforced at runtime

**Testing Approach**:
- A dedicated JUnit test case using `assertThrows(IllegalArgumentException.class, ...)` must verify this behavior
- This test confirms that the implementation correctly rejects invalid input combinations

---

## Test Case Coverage Strategy

To achieve complete PWC coverage, we need a minimal set of test cases that covers all 15 feasible pairs. The following test suite accomplishes this:

### Minimal Test Suite (9 Test Cases)

| Test ID | customerType | totalOrdersInLastYear | isSubscribedToNewsletter | Pairs Covered |
|---------|--------------|----------------------|-------------------------|---------------|
| T1 | NEW | 5 | true | P1, P7, P13 |
| T2 | NEW | 5 | false | P1, P8, P14 |
| T3 | REGULAR | 5 | true | P3, P9, P13 |
| T4 | REGULAR | 5 | false | P3, P10, P14 |
| T5 | REGULAR | 15 | true | P4, P9, P15 |
| T6 | REGULAR | 15 | false | P4, P10, P16 |
| T7 | PREMIUM | 5 | true | P5, P11, P13 |
| T8 | PREMIUM | 5 | false | P5, P12, P14 |
| T9 | PREMIUM | 15 | true | P6, P11, P15 |
| T10 (Infeasible) | NEW | 15 | true/false | Verifies IllegalArgumentException |

**Coverage Verification**:
- All 15 feasible pairs are covered by T1-T9
- P1: T1, T2
- P3: T3, T4
- P4: T5, T6
- P5: T7, T8
- P6: T9
- P7: T1
- P8: T2
- P9: T3, T5
- P10: T4, T6
- P11: T7, P9
- P12: T8
- P13: T1, T3, T7
- P14: T2, T4, T8
- P15: T5, T9
- P16: T6

---

## Conclusion

The PWC analysis has successfully:
1. ✅ Identified all 16 required pairs across the three characteristics
2. ✅ Formally justified the single infeasible pair (P2: NEW with 10+ orders)
3. ✅ Designed a minimal test suite covering all 15 feasible pairs
4. ✅ Included verification for the infeasible case

This ensures comprehensive test coverage while respecting the domain constraints specified in the requirements.
