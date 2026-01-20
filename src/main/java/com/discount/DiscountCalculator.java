package com.discount;

/**
 * Premium Discount Eligibility System
 * 
 * Calculates discount percentages based on customer type, purchase history,
 * and newsletter subscription status.
 * 
 * @author Abd Alrahman Alzaro
 * @version 1.0
 */
public class DiscountCalculator {
    
    // Constants for discount calculation
    private static final int BASE_DISCOUNT = 5;
    private static final int NEWSLETTER_BONUS = 2;
    private static final int REGULAR_BONUS = 3;
    private static final int PREMIUM_BONUS = 5;
    private static final int LOYALTY_BONUS = 5;
    private static final int LOYALTY_THRESHOLD = 10;
    private static final int MAX_DISCOUNT = 15;
    
    /**
     * Calculates a premium discount based on customer status and purchase history.
     * 
     * Functional Requirements:
     * 1. Base Discount: All customers get 5%
     * 2. Subscription Bonus: +2% if subscribed to newsletter
     * 3. Customer Type: NEW (+0%), REGULAR (+3%), PREMIUM (+5%)
     * 4. Loyalty Bonus: +5% if totalOrdersInLastYear >= 10
     * 5. Exclusion Rule: NEW customers cannot have 10+ orders (throws exception)
     * 6. Maximum: 15% cap
     * 
     * @param customerType - "NEW", "REGULAR", or "PREMIUM"
     * @param totalOrdersInLastYear - Integer (0 or greater)
     * @param isSubscribedToNewsletter - Boolean
     * @return The final discount percentage (0 to 15)
     * @throws IllegalArgumentException if customerType is invalid or if NEW customer has 10+ orders
     */
    public int calculateDiscount(String customerType, int totalOrdersInLastYear, 
                                 boolean isSubscribedToNewsletter) {
        
        // Input validation
        if (customerType == null) {
            throw new IllegalArgumentException("Customer type cannot be null");
        }
        
        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException("Total orders cannot be negative");
        }
        
        // Validate customer type
        if (!customerType.equals("NEW") && !customerType.equals("REGULAR") 
            && !customerType.equals("PREMIUM")) {
            throw new IllegalArgumentException("Invalid customer type: " + customerType 
                + ". Must be NEW, REGULAR, or PREMIUM");
        }
        
        // REQUIREMENT #5: Exclusion Rule
        // NEW customers cannot have 10 or more orders
        if (customerType.equals("NEW") && totalOrdersInLastYear >= LOYALTY_THRESHOLD) {
            throw new IllegalArgumentException(
                "Invalid combination: NEW customer cannot have " + totalOrdersInLastYear 
                + " orders (10 or more). This violates business rule #5.");
        }
        
        // Start with base discount
        int discount = BASE_DISCOUNT;
        
        // REQUIREMENT #2: Newsletter subscription bonus
        if (isSubscribedToNewsletter) {
            discount += NEWSLETTER_BONUS;
        }
        
        // REQUIREMENT #3: Customer type bonus
        switch (customerType) {
            case "NEW":
                // NEW customers get +0% (no additional bonus)
                break;
            case "REGULAR":
                discount += REGULAR_BONUS;
                break;
            case "PREMIUM":
                discount += PREMIUM_BONUS;
                break;
        }
        
        // REQUIREMENT #4: Loyalty bonus
        if (totalOrdersInLastYear >= LOYALTY_THRESHOLD) {
            discount += LOYALTY_BONUS;
        }
        
        // REQUIREMENT #6: Cap at maximum discount
        if (discount > MAX_DISCOUNT) {
            discount = MAX_DISCOUNT;
        }
        
        return discount;
    }
    
    /**
     * Provides a detailed breakdown of the discount calculation.
     * Useful for debugging and understanding discount composition.
     * 
     * @param customerType - "NEW", "REGULAR", or "PREMIUM"
     * @param totalOrdersInLastYear - Integer (0 or greater)
     * @param isSubscribedToNewsletter - Boolean
     * @return A string describing the discount breakdown
     */
    public String getDiscountBreakdown(String customerType, int totalOrdersInLastYear, 
                                       boolean isSubscribedToNewsletter) {
        StringBuilder breakdown = new StringBuilder();
        int total = 0;
        
        breakdown.append("Discount Breakdown:\n");
        breakdown.append("- Base Discount: ").append(BASE_DISCOUNT).append("%\n");
        total += BASE_DISCOUNT;
        
        if (isSubscribedToNewsletter) {
            breakdown.append("- Newsletter Bonus: +").append(NEWSLETTER_BONUS).append("%\n");
            total += NEWSLETTER_BONUS;
        }
        
        switch (customerType) {
            case "REGULAR":
                breakdown.append("- Regular Customer Bonus: +").append(REGULAR_BONUS).append("%\n");
                total += REGULAR_BONUS;
                break;
            case "PREMIUM":
                breakdown.append("- Premium Customer Bonus: +").append(PREMIUM_BONUS).append("%\n");
                total += PREMIUM_BONUS;
                break;
        }
        
        if (totalOrdersInLastYear >= LOYALTY_THRESHOLD) {
            breakdown.append("- Loyalty Bonus (").append(totalOrdersInLastYear)
                     .append(" orders): +").append(LOYALTY_BONUS).append("%\n");
            total += LOYALTY_BONUS;
        }
        
        int finalDiscount = Math.min(total, MAX_DISCOUNT);
        if (total > MAX_DISCOUNT) {
            breakdown.append("- Cap Applied: ").append(total).append("% → ")
                     .append(MAX_DISCOUNT).append("%\n");
        }
        
        breakdown.append("\nFinal Discount: ").append(finalDiscount).append("%");
        
        return breakdown.toString();
    }
}
