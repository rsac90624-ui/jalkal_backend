package com.example.lucknow_loginpage.model;
import java.time.LocalDateTime;
import org.locationtech.jts.geom.MultiLineString;

public class Road {
    private Long gid;
    private String roadId;
    public String getRoadId() {
		return roadId;
	}
	public void setRoadId(String roadId) {
		this.roadId = roadId;
	}
	private String name;
    private String zoneName;
    private String wardNo;
    public String getZoneName() {
		return zoneName;
	}
	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}
	public String getWardNo() {
		return wardNo;
	}
	public void setWardNo(String wardNo) {
		this.wardNo = wardNo;
	}
    private MultiLineString geom;
	public Long getId() {
		return gid;
	}
	public void setId(Long gid) {
		this.gid = gid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public MultiLineString getGeom() {
		return geom;
	}
	public void setGeom(MultiLineString geom) {
		this.geom = geom;
	}
	
    private Boolean isConfirmed = false;
    private LocalDateTime confirmedAt;
	public Boolean getIsConfirmed() {
		return isConfirmed;
	}
	public void setIsConfirmed(Boolean isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	public LocalDateTime getConfirmedAt() {
		return confirmedAt;
	}
	public void setConfirmedAt(LocalDateTime confirmedAt) {
		this.confirmedAt = confirmedAt;
	}
}