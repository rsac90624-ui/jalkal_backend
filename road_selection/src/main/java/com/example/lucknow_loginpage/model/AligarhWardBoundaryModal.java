package com.example.lucknow_loginpage.model;

public class AligarhWardBoundaryModal {
	private String gid;
	private String name;
	private String shape_leng;
	private String shape_area;
	private String ward_no;
	private String circle_no;
	private String zone_no;
	private String geom;
	public String getGid() {
		return gid;
	}
	public void setGid(String gid) {
		this.gid = gid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getShape_leng() {
		return shape_leng;
	}
	public void setShape_leng(String shape_leng) {
		this.shape_leng = shape_leng;
	}
	public String getShape_area() {
		return shape_area;
	}
	public void setShape_area(String shape_area) {
		this.shape_area = shape_area;
	}
	public String getWard_no() {
		return ward_no;
	}
	public void setWard_no(String ward_no) {
		this.ward_no = ward_no;
	}
	public String getCircle_no() {
		return circle_no;
	}
	public void setCircle_no(String circle_no) {
		this.circle_no = circle_no;
	}
	public String getZone_no() {
		return zone_no;
	}
	public void setZone_no(String zone_no) {
		this.zone_no = zone_no;
	}
	public String getGeom() {
		return geom;
	}
	public void setGeom(String geom) {
		this.geom = geom;
	}
	@Override
	public String toString() {
		return "AligardWardBoundaryModal [gid=" + gid + ", name=" + name + ", shape_leng=" + shape_leng
				+ ", shape_area=" + shape_area + ", ward_no=" + ward_no + ", circle_no=" + circle_no + ", zone_no="
				+ zone_no + ", geom=" + geom + "]";
	}
	

}
