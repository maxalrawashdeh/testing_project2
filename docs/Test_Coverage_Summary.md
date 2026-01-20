# Test Coverage Summary

## Pair-Wise Coverage (PWC) Mapping

This document maps each test case to the specific PWC pairs it covers, demonstrating complete coverage of all 15 feasible pairs.

---

## Coverage Matrix

| Pair ID | Pair Description | Covered by Tests |
|---------|------------------|------------------|
| **P1** | (NEW, 0-9 orders) | T1, T2 |
| **P2** | (NEW, 10+ orders) | ❌ INFEASIBLE - T10 |
| **P3** | (REGULAR, 0-9 orders) | T3, T4 |
| **P4** | (REGULAR, 10+ orders) | T5, T6 |
| **P5** | (PREMIUM, 0-9 orders) | T7, T8 |
| **P6** | (PREMIUM, 10+ orders) | T9 |
| **P7** | (NEW, subscribed) | T1 |
| **P8** | (NEW, not subscribed) | T2 |
| **P9** | (REGULAR, subscribed) | T3, T5 |
| **P10** | (REGULAR, not subscribed) | T4, T6 |
| **P11** | (PREMIUM, subscribed) | T7, T9 |
| **P12** | (PREMIUM, not subscribed) | T8 |
| **P13** | (0-9 orders, subscribed) | T1, T3, T7 |
| **P14** | (0-9 orders, not subscribed) | T2, T4, T8 |
| **P15** | (10+ orders, subscribed) | T5, T9 |
| **P16** | (10+ orders, not subscribed) | T6 |

---

## Test Case Details

### Test Case T1
- **Input**: NEW, 5 orders, subscribed
- **Expected Output**: 7%
- **Calculation**: 5% (base) + 2% (newsletter) = 7%
- **Pairs Covered**: P1, P7, P13

### Test Case T2
- **Input**: NEW, 3 orders, not subscribed
- **Expected Output**: 5%
- **Calculation**: 5% (base) = 5%
- **Pairs Covered**: P1, P8, P14

### Test Case T3
- **Input**: REGULAR, 7 orders, subscribed
- **Expected Output**: 10%
- **Calculation**: 5% (base) + 3% (regular) + 2% (newsletter) = 10%
- **Pairs Covered**: P3, P9, P13

### Test Case T4
- **Input**: REGULAR, 2 orders, not subscribed
- **Expected Output**: 8%
- **Calculation**: 5% (base) + 3% (regular) = 8%
- **Pairs Covered**: P3, P10, P14

### Test Case T5
- **Input**: REGULAR, 15 orders, subscribed
- **Expected Output**: 15%
- **Calculation**: 5% (base) + 3% (regular) + 5% (loyalty) + 2% (newsletter) = 15%
- **Pairs Covered**: P4, P9, P15

### Test Case T6
- **Input**: REGULAR, 12 orders, not subscribed
- **Expected Output**: 13%
- **Calculation**: 5% (base) + 3% (regular) + 5% (loyalty) = 13%
- **Pairs Covered**: P4, P10, P16

### Test Case T7
- **Input**: PREMIUM, 8 orders, subscribed
- **Expected Output**: 12%
- **Calculation**: 5% (base) + 5% (premium) + 2% (newsletter) = 12%
- **Pairs Covered**: P5, P11, P13

### Test Case T8
- **Input**: PREMIUM, 4 orders, not subscribed
- **Expected Output**: 10%
- **Calculation**: 5% (base) + 5% (premium) = 10%
- **Pairs Covered**: P5, P12, P14

### Test Case T9
- **Input**: PREMIUM, 20 orders, subscribed
- **Expected Output**: 15% (capped)
- **Calculation**: 5% (base) + 5% (premium) + 5% (loyalty) + 2% (newsletter) = 17% → **15%** (cap applied)
- **Pairs Covered**: P6, P11, P15

### Test Case T10 (Infeasible)
- **Input**: NEW, 15 orders, subscribed/not subscribed
- **Expected Output**: IllegalArgumentException
- **Justification**: Violates Requirement #5 - NEW customers cannot have 10+ orders
- **Pairs Tested**: P2 (infeasible pair)

---

## Coverage Statistics

| Metric | Value |
|--------|-------|
| Total PWC Pairs | 16 |
| Feasible Pairs | 15 |
| Infeasible Pairs | 1 |
| Test Cases (feasible) | 9 (T1-T9) |
| Test Cases (infeasible) | 1 (T10) |
| **Total Test Cases** | **10** |
| **Coverage Rate** | **100%** (all 16 pairs addressed) |

---

## Verification Checklist

- ✅ All 15 feasible pairs are covered by at least one test case
- ✅ Each test case clearly maps to its covered pairs
- ✅ Infeasible pair (P2) is properly tested with exception handling
- ✅ Discount calculations are verified with assertions
- ✅ Maximum discount cap (15%) is tested
- ✅ Edge cases and boundary conditions are tested
- ✅ Invalid inputs are tested (null, negative values, invalid types)

---

## Additional Test Cases

Beyond the core PWC coverage, the test suite includes:

1. **Boundary Tests**:
   - NEW customer with 9 orders (just below threshold)
   - NEW customer with exactly 10 orders (boundary of infeasible)
   - Customer with 0 orders

2. **Input Validation Tests**:
   - Invalid customer type
   - Null customer type
   - Negative order count

3. **Cap Verification Tests**:
   - Maximum discount enforcement
   - Very high order counts (100 orders)

---

## Conclusion

This test suite achieves:
- **Complete PWC coverage**: All 16 pairs are addressed
- **Minimal redundancy**: Only 9 test cases needed for 15 feasible pairs
- **Robust validation**: Exception handling and edge cases tested
- **Clear traceability**: Each test maps to specific requirements

The implementation successfully demonstrates formal test design principles and ensures the DiscountCalculator behaves correctly under all valid and invalid input conditions.
