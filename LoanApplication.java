package com.customer.demo.entities;

import com.customer.demo.entities.enums.ApplicationStatus;
import com.customer.demo.entities.enums.LoanType;
import com.customer.demo.entities.EmploymentDetails;

import jakarta.persistence.*;

import com.customer.demo.entities.Reference;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String applicationCode; // e.g., LA2025001

    /**
     * ✅ Important Fix: Added cascade so that new customers are auto-saved when saving LoanApplication.
     */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType loanType;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.DRAFT;

    @Column(precision = 15, scale = 2)
    private BigDecimal loanAmountRequired;

    private Integer loanDurationMonths;
    private String purpose;

    private Integer cibilScore;
    private String cibilFile;

    private LocalDateTime submittedDate;

    private String makerComments;
    private String checkerComments;

    /**
     * ✅ These child relationships will now automatically link back to this LoanApplication.
     */
    @OneToOne(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private EmploymentDetails employmentDetails;

    @OneToOne(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private LoanDetails loanDetails;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Document> documents;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExistingLoan> existingLoans;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reference> references;

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getApplicationCode() {
        return applicationCode;
    }

    public void setApplicationCode(String applicationCode) {
        this.applicationCode = applicationCode;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LoanType getLoanType() {
        return loanType;
    }

    public void setLoanType(LoanType loanType) {
        this.loanType = loanType;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public BigDecimal getLoanAmountRequired() {
        return loanAmountRequired;
    }

    public void setLoanAmountRequired(BigDecimal loanAmountRequired) {
        this.loanAmountRequired = loanAmountRequired;
    }

    public Integer getLoanDurationMonths() {
        return loanDurationMonths;
    }

    public void setLoanDurationMonths(Integer loanDurationMonths) {
        this.loanDurationMonths = loanDurationMonths;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Integer getCibilScore() {
        return cibilScore;
    }

    public void setCibilScore(Integer cibilScore) {
        this.cibilScore = cibilScore;
    }

    public String getCibilFile() {
        return cibilFile;
    }

    public void setCibilFile(String cibilFile) {
        this.cibilFile = cibilFile;
    }

    public LocalDateTime getSubmittedDate() {
        return submittedDate;
    }

    public void setSubmittedDate(LocalDateTime submittedDate) {
        this.submittedDate = submittedDate;
    }

    public String getMakerComments() {
        return makerComments;
    }

    public void setMakerComments(String makerComments) {
        this.makerComments = makerComments;
    }

    public String getCheckerComments() {
        return checkerComments;
    }

    public void setCheckerComments(String checkerComments) {
        this.checkerComments = checkerComments;
    }

    public EmploymentDetails getEmploymentDetails() {
        return employmentDetails;
    }

    public void setEmploymentDetails(EmploymentDetails employmentDetails) {
        this.employmentDetails = employmentDetails;
        if (employmentDetails != null) {
            employmentDetails.setLoanApplication(this); // ✅ ensure bidirectional link
        }
    }

    public LoanDetails getLoanDetails() {
        return loanDetails;
    }

    public void setLoanDetails(LoanDetails loanDetails) {
        this.loanDetails = loanDetails;
        if (loanDetails != null) {
            loanDetails.setLoanApplication(this); // ✅ ensure bidirectional link
        }
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
        if (documents != null) {
            documents.forEach(doc -> doc.setLoanApplication(this)); // ✅ link each document
        }
    }

    public List<ExistingLoan> getExistingLoans() {
        return existingLoans;
    }

    public void setExistingLoans(List<ExistingLoan> existingLoans) {
        this.existingLoans = existingLoans;
        if (existingLoans != null) {
            existingLoans.forEach(loan -> loan.setLoanApplication(this));
        }
    }

    public List<Reference> getReferences() {
        return references;
    }

    public void setReferences(List<Reference> references) {
        this.references = references;
        if (references != null) {
            references.forEach(ref -> ref.setLoanApplication(this)); // ✅ link each reference
        }
    }
}
