package com.example.lucknow_loginpage.model;

public class KanpurWardBoundaryModal {
	private String gid;
	private String id;
	private String ward_no;
	private String ward_name;
	private String zone_no;
	private String remark;
	private String geom;
	public String getGid() {
		return gid;
	}
	public void setGid(String gid) {
		this.gid = gid;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getWard_no() {
		return ward_no;
	}
	public void setWard_no(String ward_no) {
		this.ward_no = ward_no;
	}
	public String getWard_name() {
		return ward_name;
	}
	public void setWard_name(String ward_name) {
		this.ward_name = ward_name;
	}
	public String getZone_no() {
		return zone_no;
	}
	public void setZone_no(String zone_no) {
		this.zone_no = zone_no;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getGeom() {
		return geom;
	}
	public void setGeom(String geom) {
		this.geom = geom;
	}
	@Override
	public String toString() {
		return "KanpurWardBoundaryModal [gid=" + gid + ", id=" + id + ", ward_no=" + ward_no + ", ward_name="
				+ ward_name + ", zone_no=" + zone_no + ", remark=" + remark + ", geom=" + geom + "]";
	}
	

}
