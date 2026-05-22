package com.example.lucknow_loginpage.model;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.locationtech.jts.geom.Geometry;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "lucknow_cwr_jalkal_updated")
public class CWRJalkalLucknowUpdatedModal {
		    @Id
		    @GeneratedValue(strategy = GenerationType.IDENTITY)
		    @Column(name = "id")
		    private Long id;

		    /*@Column(name = "asset_id")
		    private String assetId;*/
		    
		    @Column(name = "name")
		    private String name;
		   
		    @Column(name = "zone_no")
		    private String zoneNo;
		    
		    @Column(name = "ward_no")
		    private String wardNo;
		    
		    @Column(name = "ward_name")
		    private String wardName;
		    
		    @Column(name = "mohalla_name")
		    private String mohalla;
		    
		    @Column(name = "latitude")
		    private Double latitude;

		    @Column(name = "longitude")
		    private Double longitude;
		    
		 // ---------- CONSTRUCTION ----------
		    @Column(name = "construction_year")
		    private Integer constructionYear;

		    @Column(name = "constructed_by")
		    private String constructedBy;
		    
		    @Column(name = "electrical_connection_no")
		    private String electricalConnectionNo;
		    
		    @Column(name = "supply_mode")
		    private String supplyMode;
		    
		    @Column(name = "capacity")
		    private Double capacity;

		    @Column(name = "level_indicator")
		    private String levelIndicator;
		    
		    // ---------- PHOTOS (BASE64) ----------
		    @Column(name = "img1", columnDefinition = "TEXT")
		    private String img1;

		    @Column(name = "img2", columnDefinition = "TEXT")
		    private String img2;

		    @Column(name = "img3", columnDefinition = "TEXT")
		    private String img3;

		    @Column(name = "img4", columnDefinition = "TEXT")
		    private String img4;
		    
		    @OneToMany(mappedBy = "cwr", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
		    @JsonIgnore
		    private List<CWRJalkalLucknowUpdatedImagesModal> extraImages;
		    
		    @Column(name = "created_at", updatable = false)
		    private LocalDateTime createdAt;
		    
		    @Column(name = "created_by", updatable = false)
		    private String createdBy;

		   /* @Column(name = "wkt", columnDefinition = "TEXT")
		    private String wkt;*/
		    @Column(name = "wkt", columnDefinition = "geometry(Point,4326)")
		    private Geometry wkt;
		    
		 // Pump 1
		    @Column(name = "pump1_install_year")
		    private Integer pump1InstallYear;

		    @Column(name = "pump1_capacity")
		    private Double pump1Capacity;

		    @Column(name = "pump1_head")
		    private Double pump1Head;

		    @Column(name = "pump1_discharge")
		    private Double pump1Discharge;
		    
		 // Pump 2
		    @Column(name = "pump2_install_year")
		    private Integer pump2InstallYear;

		    @Column(name = "pump2_capacity")
		    private Double pump2Capacity;

		    @Column(name = "pump2_head")
		    private Double pump2Head;

		    @Column(name = "pump2_discharge")
		    private Double pump2Discharge;
		    
		 // Pump 3
		    @Column(name = "pump3_install_year")
		    private Integer pump3InstallYear;

		    @Column(name = "pump3_capacity")
		    private Double pump3Capacity;

		    @Column(name = "pump3_head")
		    private Double pump3Head;

		    @Column(name = "pump3_discharge")
		    private Double pump3Discharge;
		    
		 // Pump 4
		    @Column(name = "pump4_install_year")
		    private Integer pump4InstallYear;

		    @Column(name = "pump4_capacity")
		    private Double pump4Capacity;

		    @Column(name = "pump4_head")
		    private Double pump4Head;

		    @Column(name = "pump4_discharge")
		    private Double pump4Discharge;
		    
		 // Pump 5
		    @Column(name = "pump5_install_year")
		    private Integer pump5InstallYear;

		    @Column(name = "pump5_capacity")
		    private Double pump5Capacity;

		    @Column(name = "pump5_head")
		    private Double pump5Head;

		    @Column(name = "pump5_discharge")
		    private Double pump5Discharge;
		    
		 // Pump 6
		    @Column(name = "pump6_install_year")
		    private Integer pump6InstallYear;

		    @Column(name = "pump6_capacity")
		    private Double pump6Capacity;

		    @Column(name = "pump6_head")
		    private Double pump6Head;

		    @Column(name = "pump6_discharge")
		    private Double pump6Discharge;
		    
		 // Pump 7
		    @Column(name = "pump7_install_year")
		    private Integer pump7InstallYear;

		    @Column(name = "pump7_capacity")
		    private Double pump7Capacity;

		    @Column(name = "pump7_head")
		    private Double pump7Head;

		    @Column(name = "pump7_discharge")
		    private Double pump7Discharge;
		    
		 // Pump 8
		    @Column(name = "pump8_install_year")
		    private Integer pump8InstallYear;

		    @Column(name = "pump8_capacity")
		    private Double pump8Capacity;

		    @Column(name = "pump8_head")
		    private Double pump8Head;

		    @Column(name = "pump8_discharge")
		    private Double pump8Discharge;
		    
		    
		 // Pump 9
		    @Column(name = "pump9_install_year")
		    private Integer pump9InstallYear;

		    @Column(name = "pump9_capacity")
		    private Double pump9Capacity;

		    @Column(name = "pump9_head")
		    private Double pump9Head;

		    @Column(name = "pump9_discharge")
		    private Double pump9Discharge;
		    
		    
		 // Pump 10
		    @Column(name = "pump10_install_year")
		    private Integer pump10InstallYear;

		    @Column(name = "pump10_capacity")
		    private Double pump10Capacity;

		    @Column(name = "pump10_head")
		    private Double pump10Head;

		    @Column(name = "pump10_discharge")
		    private Double pump10Discharge;
		    
		 // Getters and Setters
		    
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

			public String getWardNo() {
				return wardNo;
			}

			public void setWardNo(String wardNo) {
				this.wardNo = wardNo;
			}

			public String getWardName() {
				return wardName;
			}

			public void setWardName(String wardName) {
				this.wardName = wardName;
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

			public String getElectricalConnectionNo() {
				return electricalConnectionNo;
			}

			public void setElectricalConnectionNo(String electricalConnectionNo) {
				this.electricalConnectionNo = electricalConnectionNo;
			}

			public String getSupplyMode() {
				return supplyMode;
			}

			public void setSupplyMode(String supplyMode) {
				this.supplyMode = supplyMode;
			}

			public Double getCapacity() {
				return capacity;
			}

			public void setCapacity(Double capacity) {
				this.capacity = capacity;
			}

			public String getLevelIndicator() {
				return levelIndicator;
			}

			public void setLevelIndicator(String levelIndicator) {
				this.levelIndicator = levelIndicator;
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

			public Integer getPump1InstallYear() {
				return pump1InstallYear;
			}

			public void setPump1InstallYear(Integer pump1InstallYear) {
				this.pump1InstallYear = pump1InstallYear;
			}

			public Double getPump1Capacity() {
				return pump1Capacity;
			}

			public void setPump1Capacity(Double pump1Capacity) {
				this.pump1Capacity = pump1Capacity;
			}

			public Double getPump1Head() {
				return pump1Head;
			}

			public void setPump1Head(Double pump1Head) {
				this.pump1Head = pump1Head;
			}

			public Double getPump1Discharge() {
				return pump1Discharge;
			}

			public void setPump1Discharge(Double pump1Discharge) {
				this.pump1Discharge = pump1Discharge;
			}

			public Integer getPump2InstallYear() {
				return pump2InstallYear;
			}

			public void setPump2InstallYear(Integer pump2InstallYear) {
				this.pump2InstallYear = pump2InstallYear;
			}

			public Double getPump2Capacity() {
				return pump2Capacity;
			}

			public void setPump2Capacity(Double pump2Capacity) {
				this.pump2Capacity = pump2Capacity;
			}

			public Double getPump2Head() {
				return pump2Head;
			}

			public void setPump2Head(Double pump2Head) {
				this.pump2Head = pump2Head;
			}

			public Double getPump2Discharge() {
				return pump2Discharge;
			}

			public void setPump2Discharge(Double pump2Discharge) {
				this.pump2Discharge = pump2Discharge;
			}

			public Integer getPump3InstallYear() {
				return pump3InstallYear;
			}

			public void setPump3InstallYear(Integer pump3InstallYear) {
				this.pump3InstallYear = pump3InstallYear;
			}

			public Double getPump3Capacity() {
				return pump3Capacity;
			}

			public void setPump3Capacity(Double pump3Capacity) {
				this.pump3Capacity = pump3Capacity;
			}

			public Double getPump3Head() {
				return pump3Head;
			}

			public void setPump3Head(Double pump3Head) {
				this.pump3Head = pump3Head;
			}

			public Double getPump3Discharge() {
				return pump3Discharge;
			}

			public void setPump3Discharge(Double pump3Discharge) {
				this.pump3Discharge = pump3Discharge;
			}

			public Integer getPump4InstallYear() {
				return pump4InstallYear;
			}

			public void setPump4InstallYear(Integer pump4InstallYear) {
				this.pump4InstallYear = pump4InstallYear;
			}

			public Double getPump4Capacity() {
				return pump4Capacity;
			}

			public void setPump4Capacity(Double pump4Capacity) {
				this.pump4Capacity = pump4Capacity;
			}

			public Double getPump4Head() {
				return pump4Head;
			}

			public void setPump4Head(Double pump4Head) {
				this.pump4Head = pump4Head;
			}

			public Double getPump4Discharge() {
				return pump4Discharge;
			}

			public void setPump4Discharge(Double pump4Discharge) {
				this.pump4Discharge = pump4Discharge;
			}

			public Integer getPump5InstallYear() {
				return pump5InstallYear;
			}

			public void setPump5InstallYear(Integer pump5InstallYear) {
				this.pump5InstallYear = pump5InstallYear;
			}

			public Double getPump5Capacity() {
				return pump5Capacity;
			}

			public void setPump5Capacity(Double pump5Capacity) {
				this.pump5Capacity = pump5Capacity;
			}

			public Double getPump5Head() {
				return pump5Head;
			}

			public void setPump5Head(Double pump5Head) {
				this.pump5Head = pump5Head;
			}

			public Double getPump5Discharge() {
				return pump5Discharge;
			}

			public void setPump5Discharge(Double pump5Discharge) {
				this.pump5Discharge = pump5Discharge;
			}

			public Integer getPump6InstallYear() {
				return pump6InstallYear;
			}

			public void setPump6InstallYear(Integer pump6InstallYear) {
				this.pump6InstallYear = pump6InstallYear;
			}

			public Double getPump6Capacity() {
				return pump6Capacity;
			}

			public void setPump6Capacity(Double pump6Capacity) {
				this.pump6Capacity = pump6Capacity;
			}

			public Double getPump6Head() {
				return pump6Head;
			}

			public void setPump6Head(Double pump6Head) {
				this.pump6Head = pump6Head;
			}

			public Double getPump6Discharge() {
				return pump6Discharge;
			}

			public void setPump6Discharge(Double pump6Discharge) {
				this.pump6Discharge = pump6Discharge;
			}

			public Integer getPump7InstallYear() {
				return pump7InstallYear;
			}

			public void setPump7InstallYear(Integer pump7InstallYear) {
				this.pump7InstallYear = pump7InstallYear;
			}

			public Double getPump7Capacity() {
				return pump7Capacity;
			}

			public void setPump7Capacity(Double pump7Capacity) {
				this.pump7Capacity = pump7Capacity;
			}

			public Double getPump7Head() {
				return pump7Head;
			}

			public void setPump7Head(Double pump7Head) {
				this.pump7Head = pump7Head;
			}

			public Double getPump7Discharge() {
				return pump7Discharge;
			}

			public void setPump7Discharge(Double pump7Discharge) {
				this.pump7Discharge = pump7Discharge;
			}

			public Integer getPump8InstallYear() {
				return pump8InstallYear;
			}

			public void setPump8InstallYear(Integer pump8InstallYear) {
				this.pump8InstallYear = pump8InstallYear;
			}

			public Double getPump8Capacity() {
				return pump8Capacity;
			}

			public void setPump8Capacity(Double pump8Capacity) {
				this.pump8Capacity = pump8Capacity;
			}

			public Double getPump8Head() {
				return pump8Head;
			}

			public void setPump8Head(Double pump8Head) {
				this.pump8Head = pump8Head;
			}

			public Double getPump8Discharge() {
				return pump8Discharge;
			}

			public void setPump8Discharge(Double pump8Discharge) {
				this.pump8Discharge = pump8Discharge;
			}

			public Integer getPump9InstallYear() {
				return pump9InstallYear;
			}

			public void setPump9InstallYear(Integer pump9InstallYear) {
				this.pump9InstallYear = pump9InstallYear;
			}

			public Double getPump9Capacity() {
				return pump9Capacity;
			}

			public void setPump9Capacity(Double pump9Capacity) {
				this.pump9Capacity = pump9Capacity;
			}

			public Double getPump9Head() {
				return pump9Head;
			}

			public void setPump9Head(Double pump9Head) {
				this.pump9Head = pump9Head;
			}

			public Double getPump9Discharge() {
				return pump9Discharge;
			}

			public void setPump9Discharge(Double pump9Discharge) {
				this.pump9Discharge = pump9Discharge;
			}

			public Integer getPump10InstallYear() {
				return pump10InstallYear;
			}

			public void setPump10InstallYear(Integer pump10InstallYear) {
				this.pump10InstallYear = pump10InstallYear;
			}

			public Double getPump10Capacity() {
				return pump10Capacity;
			}

			public void setPump10Capacity(Double pump10Capacity) {
				this.pump10Capacity = pump10Capacity;
			}

			public Double getPump10Head() {
				return pump10Head;
			}

			public void setPump10Head(Double pump10Head) {
				this.pump10Head = pump10Head;
			}

			public Double getPump10Discharge() {
				return pump10Discharge;
			}

			public void setPump10Discharge(Double pump10Discharge) {
				this.pump10Discharge = pump10Discharge;
			}

			@Override
			public String toString() {
				return "CWRJalkalLucknowUpdatedModal [id=" + id + ", name=" + name + ", zoneNo=" + zoneNo + ", wardNo="
						+ wardNo + ", wardName=" + wardName + ", mohalla=" + mohalla + ", latitude=" + latitude
						+ ", longitude=" + longitude + ", constructionYear=" + constructionYear + ", constructedBy="
						+ constructedBy + ", electricalConnectionNo=" + electricalConnectionNo + ", supplyMode="
						+ supplyMode + ", capacity=" + capacity + ", levelIndicator=" + levelIndicator + ", img1="
						+ img1 + ", img2=" + img2 + ", img3=" + img3 + ", img4=" + img4  + ", createdAt=" + createdAt + ", createdBy=" + createdBy + ", wkt=" + wkt
						+ ", pump1InstallYear=" + pump1InstallYear + ", pump1Capacity=" + pump1Capacity + ", pump1Head="
						+ pump1Head + ", pump1Discharge=" + pump1Discharge + ", pump2InstallYear=" + pump2InstallYear
						+ ", pump2Capacity=" + pump2Capacity + ", pump2Head=" + pump2Head + ", pump2Discharge="
						+ pump2Discharge + ", pump3InstallYear=" + pump3InstallYear + ", pump3Capacity=" + pump3Capacity
						+ ", pump3Head=" + pump3Head + ", pump3Discharge=" + pump3Discharge + ", pump4InstallYear="
						+ pump4InstallYear + ", pump4Capacity=" + pump4Capacity + ", pump4Head=" + pump4Head
						+ ", pump4Discharge=" + pump4Discharge + ", pump5InstallYear=" + pump5InstallYear
						+ ", pump5Capacity=" + pump5Capacity + ", pump5Head=" + pump5Head + ", pump5Discharge="
						+ pump5Discharge + ", pump6InstallYear=" + pump6InstallYear + ", pump6Capacity=" + pump6Capacity
						+ ", pump6Head=" + pump6Head + ", pump6Discharge=" + pump6Discharge + ", pump7InstallYear="
						+ pump7InstallYear + ", pump7Capacity=" + pump7Capacity + ", pump7Head=" + pump7Head
						+ ", pump7Discharge=" + pump7Discharge + ", pump8InstallYear=" + pump8InstallYear
						+ ", pump8Capacity=" + pump8Capacity + ", pump8Head=" + pump8Head + ", pump8Discharge="
						+ pump8Discharge + ", pump9InstallYear=" + pump9InstallYear + ", pump9Capacity=" + pump9Capacity
						+ ", pump9Head=" + pump9Head + ", pump9Discharge=" + pump9Discharge + ", pump10InstallYear="
						+ pump10InstallYear + ", pump10Capacity=" + pump10Capacity + ", pump10Head=" + pump10Head
						+ ", pump10Discharge=" + pump10Discharge + "]";
			}

	}

