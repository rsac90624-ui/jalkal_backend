
	package com.example.lucknow_loginpage.model;

	import java.time.LocalDateTime;
	import javax.persistence.*;

	@Entity
	@Table(name = "lucknow_sewage_jalkal_updated")
	public class SewageLucknowJalkalUpdatedModal {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // ---------- BASIC ----------
	    @Column(name = "asset_id", nullable = false, unique = true)
	    private String assetId;

	    @Column(name = "name")
	    private String name;

	    // ---------- LOCATION ----------
	    @Column(name = "zone_no")
	    private String zoneNo;

	    @Column(name = "ward_no")
	    private String wardNo;

	    @Column(name = "ward_name")
	    private String wardName;

	    @Column(name = "latitude")
	    private Double latitude;

	    @Column(name = "longitude")
	    private Double longitude;

	    // ---------- DIMENSIONS ----------
	    @Column(name = "length")
	    private Double length;

	    @Column(name = "diameter")
	    private Double diameter;

	    // ---------- TECHNICAL ----------
	    @Column(name = "ownership")
	    private String ownership;

	    @Column(name = "pipe_material")
	    private String pipeMaterial;

	    @Column(name = "flow_direction")
	    private String flowDirection;

	    @Column(name = "construction_year")
	    private Integer constructionYear;
	    
	    @Column(name = "condition_rating")
	    private String conditionRating;

	    // ---------- MAINTENANCE ----------
	    @Column(name = "blockage_history")
	    private String blockageHistory;

	    @Column(name = "overflow_history")
	    private String overflowHistory;

	    @Column(name = "desiltation_frequency")
	    private String desiltationFrequency;

	    @Column(name = "last_maintenance_type")
	    private String lastMaintenanceType;

	    @Column(name = "maintenance_month")
	    private String maintenanceMonth;

	    @Column(name = "maintenance_year")
	    private Integer maintenanceYear;

	    // ---------- AUDIT ----------
	    @Column(name = "created_at", updatable = false)
	    private LocalDateTime createdAt;

	    @Column(name = "wkt", columnDefinition = "TEXT")
	    private String wkt;
	    
	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = LocalDateTime.now();
	    }
	    

	    // ---------- GETTERS & SETTERS ----------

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

	    public Double getLength() { 
	    	return length; 
	    	}
	    public void setLength(Double length) { 
	    	this.length = length; 
	    	}

	    public Double getDiameter() {
	    	return diameter;
	    	}
	    public void setDiameter(Double diameter) { 
	    	this.diameter = diameter; 
	    	}

	    public String getOwnership() { 
	    	return ownership; 
	    	}
	    public void setOwnership(String ownership) { 
	    	this.ownership = ownership; 
	    	}

	    public String getPipeMaterial() { 
	    	return pipeMaterial; 
	    	}
	    public void setPipeMaterial(String pipeMaterial) { 
	    	this.pipeMaterial = pipeMaterial; 
	    	}

	    public String getFlowDirection() { 
	    	return flowDirection; 
	    	}
	    public void setFlowDirection(String flowDirection) { 
	    	this.flowDirection = flowDirection; 
	    	}

	    public String getConditionRating() { 
	    	return conditionRating; 
	    	}
	    public void setConditionRating(String conditionRating) { 
	    	this.conditionRating = conditionRating; 
	    	}

	    public String getBlockageHistory() { 
	    	return blockageHistory; 
	    	}
	    public void setBlockageHistory(String blockageHistory) { 
	    	this.blockageHistory = blockageHistory; 
	    	}

	    public String getOverflowHistory() {
            return overflowHistory; 
           }
	    public void setOverflowHistory(String overflowHistory) {  
	    	this.overflowHistory = overflowHistory;
	    	}

	    public String getDesiltationFrequency() { 
	    	return desiltationFrequency; 
	    	}
	    public void setDesiltationFrequency(String desiltationFrequency) { 
	    	this.desiltationFrequency = desiltationFrequency; 
	    	}

	    public String getLastMaintenanceType() { 
	    	return lastMaintenanceType; 
	    	}
	    public void setLastMaintenanceType(String lastMaintenanceType) { 
	    	this.lastMaintenanceType = lastMaintenanceType; 
	    	}

	    public String getMaintenanceMonth() { 
	    	return maintenanceMonth; 
	    	}
	    public void setMaintenanceMonth(String maintenanceMonth) { 
	    	this.maintenanceMonth = maintenanceMonth; 
	    	}

	    public Integer getMaintenanceYear() { 
	    	return maintenanceYear; 
	    	}
	    public void setMaintenanceYear(Integer maintenanceYear) { 
	    	this.maintenanceYear = maintenanceYear; 
	    	}
	    

		public Integer getConstructionYear() {
			return constructionYear;
		}

		public void setConstructionYear(Integer constructionYear) {
			this.constructionYear = constructionYear;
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
			return "SewageLucknowJalkalUpdatedModal [id=" + id + ", assetId=" + assetId + ", name=" + name + ", zoneNo="
					+ zoneNo + ", wardNo=" + wardNo + ", wardName=" + wardName + ", latitude=" + latitude
					+ ", longitude=" + longitude + ", length=" + length + ", diameter=" + diameter + ", ownership="
					+ ownership + ", pipeMaterial=" + pipeMaterial + ", flowDirection=" + flowDirection
					+ ", constructionYear=" + constructionYear + ", conditionRating=" + conditionRating
					+ ", blockageHistory=" + blockageHistory + ", overflowHistory=" + overflowHistory
					+ ", desiltationFrequency=" + desiltationFrequency + ", lastMaintenanceType=" + lastMaintenanceType
					+ ", maintenanceMonth=" + maintenanceMonth + ", maintenanceYear=" + maintenanceYear + ", createdAt="
					+ createdAt + ", wkt=" + wkt + "]";
		}
		
	    
	}


