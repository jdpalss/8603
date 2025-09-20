package com.supplychain.carbon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "emission_factors", indexes = {
    @Index(name = "idx_emission_factor_category", columnList = "category"),
    @Index(name = "idx_emission_factor_scope", columnList = "emissionScope"),
    @Index(name = "idx_emission_factor_validity", columnList = "validFrom,validTo"),
    @Index(name = "idx_emission_factor_region", columnList = "region")
})
public class EmissionFactor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "factor_name", nullable = false, length = 200)
    private String factorName; // 배출계수명

    @NotBlank
    @Column(name = "category", nullable = false, length = 100)
    private String category; // 카테고리 (전력, 도시가스, 휘발유 등)

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "emission_scope", nullable = false)
    private CarbonEmission.EmissionScope emissionScope;

    @NotNull
    @Positive
    @Column(name = "factor_value", precision = 10, scale = 6, nullable = false)
    private BigDecimal factorValue; // 배출계수 값

    @NotBlank
    @Column(name = "unit", nullable = false, length = 50)
    private String unit; // 단위 (kgCO2e/kWh, kgCO2e/L 등)

    @Column(name = "region", length = 100)
    private String region; // 지역 (한국, 미국, EU 등)

    @NotNull
    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom; // 유효시작일

    @Column(name = "valid_to")
    private LocalDate validTo; // 유효종료일

    @Column(name = "source_organization", length = 200)
    private String sourceOrganization; // 발행기관

    @Column(name = "source_document", length = 500)
    private String sourceDocument; // 출처문서

    @Column(name = "calculation_method", length = 1000)
    private String calculationMethod; // 계산방법

    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "notes", length = 2000)
    private String notes;

    // Constructors
    public EmissionFactor() {}

    public EmissionFactor(String factorName, String category, CarbonEmission.EmissionScope emissionScope,
                         BigDecimal factorValue, String unit, LocalDate validFrom) {
        this.factorName = factorName;
        this.category = category;
        this.emissionScope = emissionScope;
        this.factorValue = factorValue;
        this.unit = unit;
        this.validFrom = validFrom;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFactorName() {
        return factorName;
    }

    public void setFactorName(String factorName) {
        this.factorName = factorName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public CarbonEmission.EmissionScope getEmissionScope() {
        return emissionScope;
    }

    public void setEmissionScope(CarbonEmission.EmissionScope emissionScope) {
        this.emissionScope = emissionScope;
    }

    public BigDecimal getFactorValue() {
        return factorValue;
    }

    public void setFactorValue(BigDecimal factorValue) {
        this.factorValue = factorValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public String getSourceOrganization() {
        return sourceOrganization;
    }

    public void setSourceOrganization(String sourceOrganization) {
        this.sourceOrganization = sourceOrganization;
    }

    public String getSourceDocument() {
        return sourceDocument;
    }

    public void setSourceDocument(String sourceDocument) {
        this.sourceDocument = sourceDocument;
    }

    public String getCalculationMethod() {
        return calculationMethod;
    }

    public void setCalculationMethod(String calculationMethod) {
        this.calculationMethod = calculationMethod;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}