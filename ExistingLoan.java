package com.customer.demo.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "existing_loans")
public class ExistingLoan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String loanType;
    private String lender;
    private BigDecimal outstandingAmount;
    private BigDecimal emi;
    private Integer tenureRemaining;

    @ManyToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;


}
