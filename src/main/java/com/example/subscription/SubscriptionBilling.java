package com.example.subscription;

import com.acme.billing.BillingClient;
import java.math.BigDecimal;

public class SubscriptionBilling {

    private final BillingClient billingClient;

    public SubscriptionBilling(BillingClient billingClient) {
        this.billingClient = billingClient;
    }

    public String renew(String customerId, BigDecimal amount) {
        return billingClient.charge(customerId, amount);
    }
}
