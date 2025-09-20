package com.supplychain.carbon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "supply_chains",
    uniqueConstraints = @UniqueConstraint(columnNames = {"upper_tier_company_id", "lower_tier_company_id"}),
    indexes = {
        @Index(name = "idx_supply_chain_upper", columnList = "upper_tier_company_id"),
        @Index(name = "idx_supply_chain_lower", columnList = "lower_tier_company_id"),
        @Index(name = "idx_supply_chain_status", columnList = "status")
    })
public class SupplyChain extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "upper_tier_company_id", nullable = false)
    private Company upperTierCompany;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lower_tier_company_id", nullable = false)
    private Company lowerTierCompany;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.ACTIVE;

    @Column(name = "contract_start_date")
    private LocalDate contractStartDate;

    @Column(name = "contract_end_date")
    private LocalDate contractEndDate;

    @Column(name = "business_scope", length = 1000)
    private String businessScope;

    @Column(name = "annual_transaction_amount")
    private Long annualTransactionAmount;

    @Column(name = "data_sharing_enabled", nullable = false)
    private Boolean dataSharingEnabled = true;

    @Column(name = "notes", length = 2000)
    private String notes;

    public enum Status {
        ACTIVE("활성"),
        INACTIVE("비활성"),
        PENDING("승인대기"),
        SUSPENDED("중단");

        private final String description;

        Status(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public SupplyChain() {}

    public SupplyChain(Company upperTierCompany, Company lowerTierCompany) {
        this.upperTierCompany = upperTierCompany;
        this.lowerTierCompany = lowerTierCompany;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Company getUpperTierCompany() {
        return upperTierCompany;
    }

    public void setUpperTierCompany(Company upperTierCompany) {
        this.upperTierCompany = upperTierCompany;
    }

    public Company getLowerTierCompany() {
        return lowerTierCompany;
    }

    public void setLowerTierCompany(Company lowerTierCompany) {
        this.lowerTierCompany = lowerTierCompany;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getContractStartDate() {
        return contractStartDate;
    }

    public void setContractStartDate(LocalDate contractStartDate) {
        this.contractStartDate = contractStartDate;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    public String getBusinessScope() {
        return businessScope;
    }

    public void setBusinessScope(String businessScope) {
        this.businessScope = businessScope;
    }

    public Long getAnnualTransactionAmount() {
        return annualTransactionAmount;
    }

    public void setAnnualTransactionAmount(Long annualTransactionAmount) {
        this.annualTransactionAmount = annualTransactionAmount;
    }

    public Boolean getDataSharingEnabled() {
        return dataSharingEnabled;
    }

    public void setDataSharingEnabled(Boolean dataSharingEnabled) {
        this.dataSharingEnabled = dataSharingEnabled;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}