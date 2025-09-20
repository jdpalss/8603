package com.supplychain.carbon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;

@Entity
@Table(name = "companies", indexes = {
    @Index(name = "idx_company_business_number", columnList = "businessNumber"),
    @Index(name = "idx_company_tier_level", columnList = "tierLevel")
})
public class Company extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Pattern(regexp = "\\d{3}-\\d{2}-\\d{5}", message = "사업자등록번호는 XXX-XX-XXXXX 형식이어야 합니다")
    @Column(name = "business_number", unique = true, nullable = false, length = 12)
    private String businessNumber;

    @NotBlank
    @Column(name = "company_name", nullable = false, length = 200)
    private String companyName;

    @NotBlank
    @Column(name = "ceo_name", nullable = false, length = 100)
    private String ceoName;

    @Column(name = "address", length = 500)
    private String address;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tier_level", nullable = false)
    private TierLevel tierLevel;

    @Column(name = "industry_type", length = 100)
    private String industryType;

    @Column(name = "employee_count")
    private Integer employeeCount;

    @Column(name = "annual_revenue")
    private Long annualRevenue;

    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users;

    @OneToMany(mappedBy = "upperTierCompany", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SupplyChain> upperSupplyChains;

    @OneToMany(mappedBy = "lowerTierCompany", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SupplyChain> lowerSupplyChains;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CarbonEmission> carbonEmissions;

    public enum TierLevel {
        OEM("OEM (완성차업체)"),
        TIER1("1차 협력사"),
        TIER2("2차 협력사"),
        TIER3("3차 협력사"),
        TIER4("4차 협력사");

        private final String description;

        TierLevel(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public Company() {}

    public Company(String businessNumber, String companyName, String ceoName, TierLevel tierLevel) {
        this.businessNumber = businessNumber;
        this.companyName = companyName;
        this.ceoName = ceoName;
        this.tierLevel = tierLevel;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessNumber() {
        return businessNumber;
    }

    public void setBusinessNumber(String businessNumber) {
        this.businessNumber = businessNumber;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCeoName() {
        return ceoName;
    }

    public void setCeoName(String ceoName) {
        this.ceoName = ceoName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TierLevel getTierLevel() {
        return tierLevel;
    }

    public void setTierLevel(TierLevel tierLevel) {
        this.tierLevel = tierLevel;
    }

    public String getIndustryType() {
        return industryType;
    }

    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public Integer getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(Integer employeeCount) {
        this.employeeCount = employeeCount;
    }

    public Long getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(Long annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<SupplyChain> getUpperSupplyChains() {
        return upperSupplyChains;
    }

    public void setUpperSupplyChains(List<SupplyChain> upperSupplyChains) {
        this.upperSupplyChains = upperSupplyChains;
    }

    public List<SupplyChain> getLowerSupplyChains() {
        return lowerSupplyChains;
    }

    public void setLowerSupplyChains(List<SupplyChain> lowerSupplyChains) {
        this.lowerSupplyChains = lowerSupplyChains;
    }

    public List<CarbonEmission> getCarbonEmissions() {
        return carbonEmissions;
    }

    public void setCarbonEmissions(List<CarbonEmission> carbonEmissions) {
        this.carbonEmissions = carbonEmissions;
    }
}