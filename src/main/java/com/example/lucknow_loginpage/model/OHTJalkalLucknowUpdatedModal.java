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
@Table(name = "lucknow_oht_jalkal_updated")
public class OHTJalkalLucknowUpdatedModal {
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
	    
	    @OneToMany(mappedBy = "oht", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	    @JsonIgnore
	    private List<OHTJalkalLucknowUpdatedImagesModal> extraImages;
	    
	    @Column(name = "created_at", updatable = false)
	    private LocalDateTime createdAt;
	    
	    @Column(name = "created_by", updatable = false)
	    private String createdBy;

	    
	    /*@Column(name = "wkt", columnDefinition = "TEXT")
	    private String wkt;*/
	    @Column(name = "wkt", columnDefinition = "geometry(Point,4326)")
	    private Geometry wkt;
	    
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
			return "OHTJalkalLucknowUpdatedModal [id=" + id + ", name=" + name + ", zoneNo=" + zoneNo + ", wardNo="
					+ wardNo + ", wardName=" + wardName + ", mohalla=" + mohalla + ", latitude=" + latitude
					+ ", longitude=" + longitude + ", constructionYear=" + constructionYear + ", constructedBy="
					+ constructedBy + ", electricalConnectionNo=" + electricalConnectionNo + ", feededBy=" + feededBy
					+ ", capacity=" + capacity + ", stagingHeight=" + stagingHeight + ", levelIndicator="
					+ levelIndicator + ", img1=" + img1 + ", img2=" + img2 + ", img3=" + img3 + ", img4=" + img4
					+ ", createdAt=" + createdAt + ", createdBy=" + createdBy
					+ ", wkt=" + wkt + "]";
		}

	}

