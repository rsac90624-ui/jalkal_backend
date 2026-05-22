package com.example.lucknow_loginpage.model;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

@Entity
@Table(name = "lucknow_tubewell_jalkal_updated")
public class TubeWellLucknowJalkalUpdatedModal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---------- BASIC ----------
    /*@Column(name = "asset_id", unique = true, nullable = false)
    private String assetId;*/

    @Column(name = "name", nullable = false)
    private String name;

    // ---------- LOCATION ----------
    
    @Column(name = "zone_no")
    private String zoneNo;

    @Column(name = "ward_name")
    private String wardName;

    @Column(name = "ward_no")
    private String wardNo;

    @Column(name = "mohalla_name")
    private String mohalla;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    // ---------- TYPE ----------
    @Column(name = "tw_type")
    private String twType;

    // ---------- CONSTRUCTION ----------
    @Column(name = "construction_year")
    private Integer constructionYear;

    @Column(name = "constructed_by")
    private String constructedBy;

    // ---------- OPERATION ----------
    @Column(name = "current_status")
    private String currentStatus;

    @Column(name = "mode_of_operation")
    private String modeOfOperation;

    @Column(name = "supply_mode")
    private String supplyMode;

    // ---------- TECHNICAL ----------
    @Column(name = "motor_capacity")
    private String motorCapacity;

    @Column(name = "discharge")
    private Double dischargeLpm;

    @Column(name = "column_pipe_depth")
    private Double columnPipeDepthFt;

    @Column(name = "pumping_head")
    private Double pumpingHeadM;

    @Column(name = "chlorination_status")
    private String chlorinationStatus;

    @Column(name = "electric_connection_no")
    private String electricConnectionNo;

    // ---------- STRATA CHART (BASE64) ----------
    @Column(name = "strata_chart", columnDefinition = "TEXT")
    private String strataChartBase64;

    // ---------- PHOTOS (BASE64) ----------
    @Column(name = "img1", columnDefinition = "TEXT")
    private String img1;

    @Column(name = "img2", columnDefinition = "TEXT")
    private String img2;

    @Column(name = "img3", columnDefinition = "TEXT")
    private String img3;

    @Column(name = "img4", columnDefinition = "TEXT")
    private String img4;

    // ---------- AUDIT ----------
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "wkt", columnDefinition = "TEXT")
    private String wkt;
    
    /*@PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }*/
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
       // this.createdBy = LoggedUserUtil.getCurrentUsername(); // from security context
    }


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	/*public String getAssetId() {
		return assetId;
	}

	public void setAssetId(String assetId) {
		this.assetId = assetId;
	}*/

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getZoneNo() {
		return zoneNo;
	}

	public void setZoneNo(String zoneNo) {
		this.zoneNo = zoneNo;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public String getWardNo() {
		return wardNo;
	}

	public void setWardNo(String wardNo) {
		this.wardNo = wardNo;
	}

	public String getMohalla() {
		return mohalla;
	}

	public void setMohalla(String mohalla) {
		this.mohalla = mohalla;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public String getTwType() {
		return twType;
	}

	public void setTwType(String twType) {
		this.twType = twType;
	}

	public Integer getConstructionYear() {
		return constructionYear;
	}

	public void setConstructionYear(Integer constructionYear) {
		this.constructionYear = constructionYear;
	}

	public String getConstructedBy() {
		return constructedBy;
	}

	public void setConstructedBy(String constructedBy) {
		this.constructedBy = constructedBy;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

	public String getModeOfOperation() {
		return modeOfOperation;
	}

	public void setModeOfOperation(String modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}

	public String getSupplyMode() {
		return supplyMode;
	}

	public void setSupplyMode(String supplyMode) {
		this.supplyMode = supplyMode;
	}

	public String getMotorCapacity() {
		return motorCapacity;
	}

	public void setMotorCapacity(String motorCapacity) {
		this.motorCapacity = motorCapacity;
	}

	public Double getDischargeLpm() {
		return dischargeLpm;
	}

	public void setDischargeLpm(Double dischargeLpm) {
		this.dischargeLpm = dischargeLpm;
	}

	public Double getColumnPipeDepthFt() {
		return columnPipeDepthFt;
	}

	public void setColumnPipeDepthFt(Double columnPipeDepthFt) {
		this.columnPipeDepthFt = columnPipeDepthFt;
	}

	public Double getPumpingHeadM() {
		return pumpingHeadM;
	}

	public void setPumpingHeadM(Double pumpingHeadM) {
		this.pumpingHeadM = pumpingHeadM;
	}

	public String getChlorinationStatus() {
		return chlorinationStatus;
	}

	public void setChlorinationStatus(String chlorinationStatus) {
		this.chlorinationStatus = chlorinationStatus;
	}

	public String getElectricConnectionNo() {
		return electricConnectionNo;
	}

	public void setElectricConnectionNo(String electricConnectionNo) {
		this.electricConnectionNo = electricConnectionNo;
	}

	public String getStrataChartBase64() {
		return strataChartBase64;
	}

	public void setStrataChartBase64(String strataChartBase64) {
		this.strataChartBase64 = strataChartBase64;
	}

	public String getImg1() {
		return img1;
	}

	public void setImg1(String img1) {
		this.img1 = img1;
	}

	public String getImg2() {
		return img2;
	}

	public void setImg2(String img2) {
		this.img2 = img2;
	}

	public String getImg3() {
		return img3;
	}

	public void setImg3(String img3) {
		this.img3 = img3;
	}

	public String getImg4() {
		return img4;
	}

	public void setImg4(String img4) {
		this.img4 = img4;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	
	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getWkt() {
	    return wkt;
	}

	public void setWkt(String wkt) {
	    this.wkt = wkt;
	}

	@Override
	public String toString() {
		return "TubeWellLucknowJalkalUpdatedModal [id=" + id + ",  name=" 
	            + name + ", zoneNo=" + zoneNo + ", wardName=" + wardName + ", wardNo=" + wardNo + ", mohalla="
				+ mohalla + ", latitude=" + latitude + ", longitude=" + longitude + ", twType=" + twType
				+ ", constructionYear=" + constructionYear + ", constructedBy=" + constructedBy + ", currentStatus="
				+ currentStatus + ", modeOfOperation=" + modeOfOperation + ", supplyMode=" + supplyMode
				+ ", motorCapacity=" + motorCapacity + ", dischargeLpm=" + dischargeLpm + ", columnPipeDepthFt="
				+ columnPipeDepthFt + ", pumpingHeadM=" + pumpingHeadM + ", chlorinationStatus=" + chlorinationStatus
				+ ", electricConnectionNo=" + electricConnectionNo + ", strataChartBase64=" + strataChartBase64
				+ ", img1=" + img1 + ", img2=" + img2 + ", img3=" + img3 + ", img4=" + img4 + ", createdAt=" + createdAt
				+", createdBy=" + createdBy + ", wkt=" + wkt + "]";
	}
	
}
