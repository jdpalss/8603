package com.supplychain.carbon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
@Table(name = "part_lca", indexes = {
    @Index(name = "idx_part_lca_carbon_emission", columnList = "carbon_emission_id"),
    @Index(name = "idx_part_lca_part_code", columnList = "partCode"),
    @Index(name = "idx_part_lca_lifecycle_stage", columnList = "lifecycleStage")
})
public class PartLCA extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carbon_emission_id", nullable = false)
    private CarbonEmission carbonEmission;

    @NotBlank
    @Column(name = "part_code", nullable = false, length = 100)
    private String partCode; // 부품코드

    @NotBlank
    @Column(name = "part_name", nullable = false, length = 200)
    private String partName; // 부품명

    @Column(name = "part_category", length = 100)
    private String partCategory; // 부품 카테고리

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "lifecycle_stage", nullable = false)
    private LifecycleStage lifecycleStage;

    @NotNull
    @PositiveOrZero
    @Column(name = "emission_amount", precision = 15, scale = 3, nullable = false)
    private BigDecimal emissionAmount; // CO2e (kg)

    @Column(name = "quantity", precision = 10, scale = 3)
    private BigDecimal quantity; // 수량

    @Column(name = "unit", length = 50)
    private String unit; // 단위

    @Column(name = "weight", precision = 10, scale = 3)
    private BigDecimal weight; // 중량 (kg)

    @Column(name = "material", length = 200)
    private String material; // 재질

    @Column(name = "manufacturing_location", length = 200)
    private String manufacturingLocation; // 제조지역

    @Column(name = "transportation_distance", precision = 10, scale = 2)
    private BigDecimal transportationDistance; // 운송거리 (km)

    @Column(name = "calculation_method", length = 500)
    private String calculationMethod; // 계산방법

    @Column(name = "data_source", length = 500)
    private String dataSource; // 데이터 출처

    @Column(name = "notes", length = 1000)
    private String notes;

    public enum LifecycleStage {
        RAW_MATERIAL("원자재 추출"),
        MANUFACTURING("제조"),
        TRANSPORTATION("운송"),
        USE_PHASE("사용"),
        END_OF_LIFE("폐기");

        private final String description;

        LifecycleStage(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public PartLCA() {}

    public PartLCA(CarbonEmission carbonEmission, String partCode, String partName,
                   LifecycleStage lifecycleStage, BigDecimal emissionAmount) {
        this.carbonEmission = carbonEmission;
        this.partCode = partCode;
        this.partName = partName;
        this.lifecycleStage = lifecycleStage;
        this.emissionAmount = emissionAmount;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CarbonEmission getCarbonEmission() {
        return carbonEmission;
    }

    public void setCarbonEmission(CarbonEmission carbonEmission) {
        this.carbonEmission = carbonEmission;
    }

    public String getPartCode() {
        return partCode;
    }

    public void setPartCode(String partCode) {
        this.partCode = partCode;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getPartCategory() {
        return partCategory;
    }

    public void setPartCategory(String partCategory) {
        this.partCategory = partCategory;
    }

    public LifecycleStage getLifecycleStage() {
        return lifecycleStage;
    }

    public void setLifecycleStage(LifecycleStage lifecycleStage) {
        this.lifecycleStage = lifecycleStage;
    }

    public BigDecimal getEmissionAmount() {
        return emissionAmount;
    }

    public void setEmissionAmount(BigDecimal emissionAmount) {
        this.emissionAmount = emissionAmount;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getManufacturingLocation() {
        return manufacturingLocation;
    }

    public void setManufacturingLocation(String manufacturingLocation) {
        this.manufacturingLocation = manufacturingLocation;
    }

    public BigDecimal getTransportationDistance() {
        return transportationDistance;
    }

    public void setTransportationDistance(BigDecimal transportationDistance) {
        this.transportationDistance = transportationDistance;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}