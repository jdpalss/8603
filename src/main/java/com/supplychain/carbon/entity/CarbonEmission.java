package com.supplychain.carbon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "carbon_emissions", indexes = {
    @Index(name = "idx_carbon_emission_company", columnList = "company_id"),
    @Index(name = "idx_carbon_emission_period", columnList = "reportingYear,reportingMonth"),
    @Index(name = "idx_carbon_emission_scope", columnList = "emissionScope"),
    @Index(name = "idx_carbon_emission_status", columnList = "status")
})
public class CarbonEmission extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @NotNull
    @Column(name = "reporting_year", nullable = false)
    private Integer reportingYear;

    @NotNull
    @Column(name = "reporting_month", nullable = false)
    private Integer reportingMonth;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "emission_scope", nullable = false)
    private EmissionScope emissionScope;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "emission_category", nullable = false)
    private EmissionCategory emissionCategory;

    @NotNull
    @PositiveOrZero
    @Column(name = "emission_amount", precision = 15, scale = 3, nullable = false)
    private BigDecimal emissionAmount; // CO2e (톤)

    @Column(name = "activity_data", precision = 15, scale = 3)
    private BigDecimal activityData; // 활동 데이터

    @Column(name = "emission_factor", precision = 10, scale = 6)
    private BigDecimal emissionFactor; // 배출계수

    @Column(name = "unit", length = 50)
    private String unit; // 단위 (kWh, L, kg 등)

    @Column(name = "calculation_method", length = 200)
    private String calculationMethod; // 계산 방법

    @Column(name = "data_source", length = 500)
    private String dataSource; // 데이터 출처

    @Column(name = "verification_status")
    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus = VerificationStatus.UNVERIFIED;

    @Column(name = "verified_date")
    private LocalDate verifiedDate;

    @Column(name = "verified_by")
    private String verifiedBy;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.DRAFT;

    @Column(name = "notes", length = 2000)
    private String notes;

    @OneToMany(mappedBy = "carbonEmission", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PartLCA> partLCAs;

    public enum EmissionScope {
        SCOPE1("Scope 1 - 직접배출"),
        SCOPE2("Scope 2 - 간접배출(전력)"),
        SCOPE3("Scope 3 - 기타간접배출");

        private final String description;

        EmissionScope(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public enum EmissionCategory {
        // Scope 1 카테고리
        STATIONARY_COMBUSTION("고정연소"),
        MOBILE_COMBUSTION("이동연소"),
        PROCESS_EMISSIONS("공정배출"),
        FUGITIVE_EMISSIONS("누출배출"),

        // Scope 2 카테고리
        PURCHASED_ELECTRICITY("구매전력"),
        PURCHASED_STEAM("구매스팀"),
        PURCHASED_HEATING("구매난방"),
        PURCHASED_COOLING("구매냉방"),

        // Scope 3 카테고리
        PURCHASED_GOODS("구매제품/서비스"),
        CAPITAL_GOODS("자본재"),
        FUEL_ENERGY("연료/에너지"),
        TRANSPORTATION("운송"),
        WASTE_DISPOSAL("폐기물처리"),
        BUSINESS_TRAVEL("출장"),
        EMPLOYEE_COMMUTING("통근"),
        LEASED_ASSETS("임차자산"),
        DOWNSTREAM_TRANSPORTATION("하류운송"),
        PROCESSING_SOLD_PRODUCTS("판매제품가공"),
        USE_SOLD_PRODUCTS("판매제품사용"),
        END_OF_LIFE("제품수명종료"),
        DOWNSTREAM_LEASED_ASSETS("하류임차자산"),
        FRANCHISES("프랜차이즈"),
        INVESTMENTS("투자");

        private final String description;

        EmissionCategory(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public enum VerificationStatus {
        UNVERIFIED("미검증"),
        VERIFIED("검증완료"),
        REJECTED("검증거부");

        private final String description;

        VerificationStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public enum Status {
        DRAFT("임시저장"),
        SUBMITTED("제출"),
        APPROVED("승인"),
        REJECTED("반려");

        private final String description;

        Status(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public CarbonEmission() {}

    public CarbonEmission(Company company, Integer reportingYear, Integer reportingMonth,
                         EmissionScope emissionScope, EmissionCategory emissionCategory, BigDecimal emissionAmount) {
        this.company = company;
        this.reportingYear = reportingYear;
        this.reportingMonth = reportingMonth;
        this.emissionScope = emissionScope;
        this.emissionCategory = emissionCategory;
        this.emissionAmount = emissionAmount;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Integer getReportingYear() {
        return reportingYear;
    }

    public void setReportingYear(Integer reportingYear) {
        this.reportingYear = reportingYear;
    }

    public Integer getReportingMonth() {
        return reportingMonth;
    }

    public void setReportingMonth(Integer reportingMonth) {
        this.reportingMonth = reportingMonth;
    }

    public EmissionScope getEmissionScope() {
        return emissionScope;
    }

    public void setEmissionScope(EmissionScope emissionScope) {
        this.emissionScope = emissionScope;
    }

    public EmissionCategory getEmissionCategory() {
        return emissionCategory;
    }

    public void setEmissionCategory(EmissionCategory emissionCategory) {
        this.emissionCategory = emissionCategory;
    }

    public BigDecimal getEmissionAmount() {
        return emissionAmount;
    }

    public void setEmissionAmount(BigDecimal emissionAmount) {
        this.emissionAmount = emissionAmount;
    }

    public BigDecimal getActivityData() {
        return activityData;
    }

    public void setActivityData(BigDecimal activityData) {
        this.activityData = activityData;
    }

    public BigDecimal getEmissionFactor() {
        return emissionFactor;
    }

    public void setEmissionFactor(BigDecimal emissionFactor) {
        this.emissionFactor = emissionFactor;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCalculationMethod() {
        return calculationMethod;
    }

    public void setCalculationMethod(String calculationMethod) {
        this.calculationMethod = calculationMethod;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public LocalDate getVerifiedDate() {
        return verifiedDate;
    }

    public void setVerifiedDate(LocalDate verifiedDate) {
        this.verifiedDate = verifiedDate;
    }

    public String getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(String verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<PartLCA> getPartLCAs() {
        return partLCAs;
    }

    public void setPartLCAs(List<PartLCA> partLCAs) {
        this.partLCAs = partLCAs;
    }
}