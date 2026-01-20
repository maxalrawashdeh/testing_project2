package com.discount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Suite for DiscountCalculator
 * 
 * This test suite provides complete Pair-Wise Coverage (PWC) for all feasible
 * test requirements and validates the infeasible case handling.
 * 
 * Coverage Summary:
 * - Total PWC Requirements: 16 pairs
 * - Feasible Pairs Tested: 15 pairs
 * - Infeasible Pair Tested: 1 pair (NEW with 10+ orders)
 * - Total Test Cases: 10
 * 
 * @author Abd Alrahman Alzaro
 * @version 1.0
 */
public class DiscountCalculatorTest {
    
    private DiscountCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new DiscountCalculator();
    }
    
    // ========================================================================
    // FEASIBLE TEST CASES - Covering all 15 feasible PWC pairs
    // ========================================================================
    
    /**
     * Test Case T1: NEW customer, < 10 orders, subscribed
     * Covers Pairs: P1 (NEW, 0-9), P7 (NEW, true), P13 (0-9, true)
     * 
     * Expected: 5% (base) + 2% (newsletter) = 7%
     */
    @Test
    @DisplayName("T1: NEW customer with few orders and newsletter subscription")
    public void testNewCustomerFewOrdersSubscribed() {
        int discount = calculator.calculateDiscount("NEW", 5, true);
        assertEquals(7, discount, 
            "NEW customer with 5 orders and newsletter should get 7% discount");
    }
    
    /**
     * Test Case T2: NEW customer, < 10 orders, not subscribed
     * Covers Pairs: P1 (NEW, 0-9), P8 (NEW, false), P14 (0-9, false)
     * 
     * Expected: 5% (base) = 5%
     */
    @Test
    @DisplayName("T2: NEW customer with few orders and no newsletter subscription")
    public void testNewCustomerFewOrdersNotSubscribed() {
        int discount = calculator.calculateDiscount("NEW", 3, false);
        assertEquals(5, discount, 
            "NEW customer with 3 orders and no newsletter should get 5% discount");
    }
    
    /**
     * Test Case T3: REGULAR customer, < 10 orders, subscribed
     * Covers Pairs: P3 (REGULAR, 0-9), P9 (REGULAR, true), P13 (0-9, true)
     * 
     * Expected: 5% (base) + 3% (regular) + 2% (newsletter) = 10%
     */
    @Test
    @DisplayName("T3: REGULAR customer with few orders and newsletter subscription")
    public void testRegularCustomerFewOrdersSubscribed() {
        int discount = calculator.calculateDiscount("REGULAR", 7, true);
        assertEquals(10, discount, 
            "REGULAR customer with 7 orders and newsletter should get 10% discount");
    }
    
    /**
     * Test Case T4: REGULAR customer, < 10 orders, not subscribed
     * Covers Pairs: P3 (REGULAR, 0-9), P10 (REGULAR, false), P14 (0-9, false)
     * 
     * Expected: 5% (base) + 3% (regular) = 8%
     */
    @Test
    @DisplayName("T4: REGULAR customer with few orders and no newsletter subscription")
    public void testRegularCustomerFewOrdersNotSubscribed() {
        int discount = calculator.calculateDiscount("REGULAR", 2, false);
        assertEquals(8, discount, 
            "REGULAR customer with 2 orders and no newsletter should get 8% discount");
    }
    
    /**
     * Test Case T5: REGULAR customer, >= 10 orders, subscribed
     * Covers Pairs: P4 (REGULAR, 10+), P9 (REGULAR, true), P15 (10+, true)
     * 
     * Expected: 5% (base) + 3% (regular) + 5% (loyalty) + 2% (newsletter) = 15%
     */
    @Test
    @DisplayName("T5: REGULAR customer with many orders and newsletter subscription")
    public void testRegularCustomerManyOrdersSubscribed() {
        int discount = calculator.calculateDiscount("REGULAR", 15, true);
        assertEquals(15, discount, 
            "REGULAR customer with 15 orders and newsletter should get 15% discount (capped)");
    }
    
    /**
     * Test Case T6: REGULAR customer, >= 10 orders, not subscribed
     * Covers Pairs: P4 (REGULAR, 10+), P10 (REGULAR, false), P16 (10+, false)
     * 
     * Expected: 5% (base) + 3% (regular) + 5% (loyalty) = 13%
     */
    @Test
    @DisplayName("T6: REGULAR customer with many orders and no newsletter subscription")
    public void testRegularCustomerManyOrdersNotSubscribed() {
        int discount = calculator.calculateDiscount("REGULAR", 12, false);
        assertEquals(13, discount, 
            "REGULAR customer with 12 orders and no newsletter should get 13% discount");
    }
    
    /**
     * Test Case T7: PREMIUM customer, < 10 orders, subscribed
     * Covers Pairs: P5 (PREMIUM, 0-9), P11 (PREMIUM, true), P13 (0-9, true)
     * 
     * Expected: 5% (base) + 5% (premium) + 2% (newsletter) = 12%
     */
    @Test
    @DisplayName("T7: PREMIUM customer with few orders and newsletter subscription")
    public void testPremiumCustomerFewOrdersSubscribed() {
        int discount = calculator.calculateDiscount("PREMIUM", 8, true);
        assertEquals(12, discount, 
            "PREMIUM customer with 8 orders and newsletter should get 12% discount");
    }
    
    /**
     * Test Case T8: PREMIUM customer, < 10 orders, not subscribed
     * Covers Pairs: P5 (PREMIUM, 0-9), P12 (PREMIUM, false), P14 (0-9, false)
     * 
     * Expected: 5% (base) + 5% (premium) = 10%
     */
    @Test
    @DisplayName("T8: PREMIUM customer with few orders and no newsletter subscription")
    public void testPremiumCustomerFewOrdersNotSubscribed() {
        int discount = calculator.calculateDiscount("PREMIUM", 4, false);
        assertEquals(10, discount, 
            "PREMIUM customer with 4 orders and no newsletter should get 10% discount");
    }
    
    /**
     * Test Case T9: PREMIUM customer, >= 10 orders, subscribed
     * Covers Pairs: P6 (PREMIUM, 10+), P11 (PREMIUM, true), P15 (10+, true)
     * 
     * Expected: 5% (base) + 5% (premium) + 5% (loyalty) + 2% (newsletter) = 17%
     * Capped at: 15%
     */
    @Test
    @DisplayName("T9: PREMIUM customer with many orders and newsletter subscription (cap test)")
    public void testPremiumCustomerManyOrdersSubscribed() {
        int discount = calculator.calculateDiscount("PREMIUM", 20, true);
        assertEquals(15, discount, 
            "PREMIUM customer with 20 orders and newsletter should get 15% discount (capped from 17%)");
    }
    
    // ========================================================================
    // INFEASIBLE TEST CASE - Verifying constraint enforcement
    // ========================================================================
    
    /**
     * Test Case T10: NEW customer with >= 10 orders (INFEASIBLE)
     * Tests Pair: P2 (NEW, 10+) - This pair is infeasible per Requirement #5
     * 
     * Expected: IllegalArgumentException thrown
     * 
     * Justification: Functional Requirement #5 explicitly states:
     * "A customer cannot be both a 'NEW' customer AND have 10 or more total
     * orders in the last year. This combination is infeasible and should result
     * in an IllegalArgumentException."
     */
    @Test
    @DisplayName("T10: NEW customer with 10+ orders throws IllegalArgumentException")
    public void testNewCustomerWithManyOrdersThrowsException() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateDiscount("NEW", 15, true),
            "NEW customer with 10+ orders should throw IllegalArgumentException"
        );
        
        // Verify the exception message mentions the business rule violation
        String message = exception.getMessage();
        assertTrue(message.contains("NEW") && message.contains("10"),
            "Exception message should reference NEW customer and order threshold");
    }
    
    /**
     * Test boundary case: NEW customer with exactly 10 orders
     * This is also infeasible per the >= 10 rule
     */
    @Test
    @DisplayName("T10b: NEW customer with exactly 10 orders throws IllegalArgumentException")
    public void testNewCustomerWithExactlyTenOrdersThrowsException() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateDiscount("NEW", 10, false),
            "NEW customer with exactly 10 orders should throw IllegalArgumentException"
        );
    }
    
    // ========================================================================
    // ADDITIONAL EDGE CASE TESTS
    // ========================================================================
    
    /**
     * Edge case: NEW customer with 9 orders (boundary - should succeed)
     */
    @Test
    @DisplayName("Edge: NEW customer with 9 orders (boundary test)")
    public void testNewCustomerWithNineOrders() {
        int discount = calculator.calculateDiscount("NEW", 9, false);
        assertEquals(5, discount, 
            "NEW customer with 9 orders should succeed with 5% discount");
    }
    
    /**
     * Edge case: Customer with 0 orders
     */
    @Test
    @DisplayName("Edge: Customer with zero orders")
    public void testCustomerWithZeroOrders() {
        int discount = calculator.calculateDiscount("PREMIUM", 0, true);
        assertEquals(12, discount, 
            "PREMIUM customer with 0 orders and newsletter should get 12% discount");
    }
    
    /**
     * Edge case: Invalid customer type
     */
    @Test
    @DisplayName("Edge: Invalid customer type throws exception")
    public void testInvalidCustomerType() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateDiscount("GOLD", 5, true),
            "Invalid customer type should throw IllegalArgumentException"
        );
    }
    
    /**
     * Edge case: Null customer type
     */
    @Test
    @DisplayName("Edge: Null customer type throws exception")
    public void testNullCustomerType() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateDiscount(null, 5, true),
            "Null customer type should throw IllegalArgumentException"
        );
    }
    
    /**
     * Edge case: Negative orders
     */
    @Test
    @DisplayName("Edge: Negative orders throws exception")
    public void testNegativeOrders() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateDiscount("NEW", -1, true),
            "Negative orders should throw IllegalArgumentException"
        );
    }
    
    // ========================================================================
    // DISCOUNT CAP VERIFICATION TESTS
    // ========================================================================
    
    /**
     * Verify 15% cap is enforced for PREMIUM with all bonuses
     */
    @Test
    @DisplayName("Cap: Maximum discount is 15%")
    public void testMaximumDiscountCap() {
        // PREMIUM (5) + Base (5) + Loyalty (5) + Newsletter (2) = 17% → capped to 15%
        int discount = calculator.calculateDiscount("PREMIUM", 10, true);
        assertEquals(15, discount, 
            "Maximum discount should be capped at 15%");
        
        // Verify it doesn't exceed even with very high order count
        discount = calculator.calculateDiscount("PREMIUM", 100, true);
        assertEquals(15, discount, 
            "Maximum discount should remain 15% regardless of order count");
    }
}
