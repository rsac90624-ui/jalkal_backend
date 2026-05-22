package com.example.lucknow_loginpage.model;

	import javax.persistence.*;
	import java.time.LocalDateTime;

	@Entity
	@Table(name = "lucknow_oht_jalkal_updated")
	public class OHTLucknowJalkalUpdatedModal {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private Long id;

	    @Column(name = "asset_id")
	    private String assetId;
	    
	    @Column(name = "name")
	    private String name;
	   
	    @Column(name = "zone_no")
	    private String zoneNo;
	    
	    @Column(name = "ward_no")
	    private String wardNo;
	    
	    @Column(name = "ward_name")
	    private String wardName;
	    
	    @Column(name = "mohalla")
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
	    
	    @Column(name = "feeded_by")
	    private String feededBy;
	    
	    @Column(name = "capacity")
	    private Double capacity;

	    @Column(name = "staging_height")
	    private Double stagingHeight;
	    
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
	    
	    @Column(name = "created_at")
	    private LocalDateTime createdAt;
	    
	    @Column(name = "wkt", columnDefinition = "TEXT")
	    private String wkt;
	    
	 // Getters and Setters
	    
		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getAssetId() {
			return assetId;
		}

		public void setAssetId(String assetId) {
			this.assetId = assetId;
		}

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

		public String getFeededBy() {
			return feededBy;
		}

		public void setFeededBy(String feededBy) {
			this.feededBy = feededBy;
		}

		public Double getCapacity() {
			return capacity;
		}

		public void setCapacity(Double capacity) {
			this.capacity = capacity;
		}

		public Double getStagingHeight() {
			return stagingHeight;
		}

		public void setStagingHeight(Double stagingHeight) {
			this.stagingHeight = stagingHeight;
		}

		public String getLevelIndicator() {
			return levelIndicator;
		}

		public void setLevelIndicator(String levelIndicator) {
			this.levelIndicator = levelIndicator;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		public String getWkt() {
		    return wkt;
		}

		public void setWkt(String wkt) {
		    this.wkt = wkt;
		}

		@Override
		public String toString() {
			return "OHTLucknowJalkalUpdatedModal [id=" + id + ", assetId=" + assetId + ", name=" + name + ", zoneNo="
					+ zoneNo + ", wardNo=" + wardNo + ", wardName=" + wardName + ", mohalla=" + mohalla + ", latitude="
					+ latitude + ", longitude=" + longitude + ", constructionYear=" + constructionYear
					+ ", constructedBy=" + constructedBy + ", electricalConnectionNo=" + electricalConnectionNo
					+ ", feededBy=" + feededBy + ", capacity=" + capacity + ", stagingHeight=" + stagingHeight
					+ ", levelIndicator=" + levelIndicator + ", img1=" + img1 + ", img2=" + img2 + ", img3=" + img3
					+ ", img4=" + img4 + ", createdAt=" + createdAt + ", wkt=" + wkt + "]";
		}
		
	    
	}

