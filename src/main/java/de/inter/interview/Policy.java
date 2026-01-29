package de.inter.interview;

import java.time.LocalDate;

// Intentionally mutable data holder without encapsulation
public class Policy {
    public String policyId;
    public String customerName;
    public String product;
    public double monthlyPremium;
    public LocalDate startDate;
}
