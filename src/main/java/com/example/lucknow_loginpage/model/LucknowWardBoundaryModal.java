package com.example.lucknow_loginpage.model;

public class LucknowWardBoundaryModal {
	private String id;
	private String geom;
	//private String Id;
	private String ward_no;
	private String Ward_name;
	private String Zone_no;
	private String Remark;
	private String Area;
	private String Ward;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getGeom() {
		return geom;
	}
	public void setGeom(String geom) {
		this.geom = geom;
	}

	/*
	 * public String getId() { return Id; } public void setId(String id) { Id = id;
	 * }
	 */
	public String getWard_no() {
		return ward_no;
	}
	public void setWard_no(String ward_no) {
		this.ward_no = ward_no;
	}
	public String getWard_name() {
		return Ward_name;
	}
	public void setWard_name(String ward_name) {
		Ward_name = ward_name;
	}
	public String getZone_no() {
		return Zone_no;
	}
	public void setZone_no(String zone_no) {
		Zone_no = zone_no;
	}
	public String getRemark() {
		return Remark;
	}
	public void setRemark(String remark) {
		Remark = remark;
	}
	public String getArea() {
		return Area;
	}
	public void setArea(String area) {
		Area = area;
	}
	public String getWard() {
		return Ward;
	}
	public void setWard(String ward) {
		Ward = ward;
	}
	@Override
	public String toString() {
		return "LucknowWardBoundaryModay [id=" + id + ", geom=" + geom + ", ward_no=" + ward_no
				+ ", Ward_name=" + Ward_name + ", Zone_no=" + Zone_no + ", Remark=" + Remark + ", Area=" + Area
				+ ", Ward=" + Ward + "]";
	}
	

}
