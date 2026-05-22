package com.example.lucknow_loginpage.model;

import java.time.LocalDateTime;


import java.time.LocalTime;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import org.locationtech.jts.geom.Geometry;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "lucknow_tubewell_jalkal_updated")

public class TubewellJalkalLucknowUpdatedModal {
	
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

	    //---------Running State--------
	    @Column(name="supply_mode1")
	    private String supplyMode1;

	    @Column(name="start_schedule1")
	    private LocalTime startSchedule1;

	    @Column(name="end_schedule1")
	    private LocalTime endSchedule1;

	    @Column(name="supply_mode2")
	    private String supplyMode2;
	    
	    @Column(name="start_schedule2")
	    private LocalTime startSchedule2;

	    @Column(name="end_schedule2")
	    private LocalTime endSchedule2;

	    @Column(name="supply_mode3")
	    private String supplyMode3;
	    
	    @Column(name="start_schedule3")
	    private LocalTime startSchedule3;

	    @Column(name="end_schedule3")
	    private LocalTime endSchedule3;

	    @Column(name="supply_mode4")
	    private String supplyMode4;
	    
	    @Column(name="start_schedule4")
	    private LocalTime startSchedule4;

	    @Column(name="end_schedule4")
	    private LocalTime endSchedule4;

	    @Column(name="supply_mode5")
	    private String supplyMode5;
	    
	    @Column(name="start_schedule5")
	    private LocalTime startSchedule5;

	    @Column(name="end_schedule5")
	    private LocalTime endSchedule5;

	    @Column(name="total_run_time")
	    private Double totalRunTime;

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
	    
	    @OneToMany(mappedBy = "tubewell", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	    @JsonIgnore
	    private List<TubewellJalkalUpdatedImagesModal> extraImages;
	    // ---------- AUDIT ----------
	    @Column(name = "created_by", updatable = false)
	    private String createdBy;

	    @Column(name = "created_at", updatable = false)
	    private LocalDateTime createdAt;

	    /*@Column(name = "wkt", columnDefinition = "TEXT")
	    private String wkt;*/
	    
	    @Column(name = "wkt", columnDefinition = "geometry(Point,4326)")
	    private Geometry wkt;
	    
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
           
		public String getSupplyMode1() {
			return supplyMode1;
		}

		public void setSupplyMode1(String supplyMode1) {
			this.supplyMode1 = supplyMode1;
		}

		public LocalTime getStartSchedule1() {
			return startSchedule1;
		}

		public void setStartSchedule1(LocalTime startSchedule1) {
			this.startSchedule1 = startSchedule1;
		}

		public LocalTime getEndSchedule1() {
			return endSchedule1;
		}

		public void setEndSchedule1(LocalTime endSchedule1) {
			this.endSchedule1 = endSchedule1;
		}

		public String getSupplyMode2() {
			return supplyMode2;
		}

		public void setSupplyMode2(String supplyMode2) {
			this.supplyMode2 = supplyMode2;
		}

		public LocalTime getStartSchedule2() {
			return startSchedule2;
		}

		public void setStartSchedule2(LocalTime startSchedule2) {
			this.startSchedule2 = startSchedule2;
		}


		public LocalTime getEndSchedule2() {
			return endSchedule2;
		}


		public void setEndSchedule2(LocalTime endSchedule2) {
			this.endSchedule2 = endSchedule2;
		}


		public String getSupplyMode3() {
			return supplyMode3;
		}


		public void setSupplyMode3(String supplyMode3) {
			this.supplyMode3 = supplyMode3;
		}


		public LocalTime getStartSchedule3() {
			return startSchedule3;
		}


		public void setStartSchedule3(LocalTime startSchedule3) {
			this.startSchedule3 = startSchedule3;
		}


		public LocalTime getEndSchedule3() {
			return endSchedule3;
		}


		public void setEndSchedule3(LocalTime endSchedule3) {
			this.endSchedule3 = endSchedule3;
		}

        
		public String getSupplyMode4() {
			return supplyMode4;
		}


		public void setSupplyMode4(String supplyMode4) {
			this.supplyMode4 = supplyMode4;
		}


		public LocalTime getStartSchedule4() {
			return startSchedule4;
		}


		public void setStartSchedule4(LocalTime startSchedule4) {
			this.startSchedule4 = startSchedule4;
		}


		public LocalTime getEndSchedule4() {
			return endSchedule4;
		}


		public void setEndSchedule4(LocalTime endSchedule4) {
			this.endSchedule4 = endSchedule4;
		}

         
		public String getSupplyMode5() {
			return supplyMode5;
		}


		public void setSupplyMode5(String supplyMode5) {
			this.supplyMode5 = supplyMode5;
		}


		public LocalTime getStartSchedule5() {
			return startSchedule5;
		}


		public void setStartSchedule5(LocalTime startSchedule5) {
			this.startSchedule5 = startSchedule5;
		}


		public LocalTime getEndSchedule5() {
			return endSchedule5;
		}


		public void setEndSchedule5(LocalTime endSchedule5) {
			this.endSchedule5 = endSchedule5;
		}


		public Double getTotalRunTime() {
			return totalRunTime;
		}


		public void setTotalRunTime(Double totalRunTime) {
			this.totalRunTime = totalRunTime;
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

		public Geometry getWkt() {
			return wkt;
		}


		public void setWkt(Geometry wkt) {
			this.wkt = wkt;
		}


		@Override
		public String toString() {
			return "TubewellJalkalLucknowUpdatedModal [id=" + id + ", name=" + name + ", zoneNo=" + zoneNo
					+ ", wardName=" + wardName + ", wardNo=" + wardNo + ", mohalla=" + mohalla + ", latitude="
					+ latitude + ", longitude=" + longitude + ", twType=" + twType + ", constructionYear="
					+ constructionYear + ", constructedBy=" + constructedBy + ", currentStatus=" + currentStatus
					+ ", modeOfOperation=" + modeOfOperation + ", supplyMode1=" + supplyMode1 + ", startSchedule1="
					+ startSchedule1 + ", endSchedule1=" + endSchedule1 + ", supplyMode2=" + supplyMode2
					+ ", startSchedule2=" + startSchedule2 + ", endSchedule2=" + endSchedule2 + ", supplyMode3="
					+ supplyMode3 + ", startSchedule3=" + startSchedule3 + ", endSchedule3=" + endSchedule3
					+ ", supplyMode4=" + supplyMode4 + ", startSchedule4=" + startSchedule4 + ", endSchedule4="
					+ endSchedule4 + ", supplyMode5=" + supplyMode5 + ", startSchedule5=" + startSchedule5
					+ ", endSchedule5=" + endSchedule5 + ", totalRunTime=" + totalRunTime + ", motorCapacity="
					+ motorCapacity + ", dischargeLpm=" + dischargeLpm + ", columnPipeDepthFt=" + columnPipeDepthFt
					+ ", pumpingHeadM=" + pumpingHeadM + ", chlorinationStatus=" + chlorinationStatus
					+ ", electricConnectionNo=" + electricConnectionNo + ", strataChartBase64=" + strataChartBase64
					+ ", img1=" + img1 + ", img2=" + img2 + ", img3=" + img3 + ", img4=" + img4  + ", createdBy=" + createdBy + ", createdAt=" + createdAt + ", wkt=" + wkt
					+ "]";
		}

	}
