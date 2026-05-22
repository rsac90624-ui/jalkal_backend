package com.example.lucknow_loginpage.model;


public class MohallaDropDownModal {
	
	private String zone_no;
    private String ward_name;
    private String mohalla_name;
    
	public String getZone_no() {
		return zone_no;
	}
	public void setZone_no(String zone_no) {
		this.zone_no = zone_no;
	}
	public String getWard_name() {
		return ward_name;
	}
	public void setWard_name(String ward_name) {
		this.ward_name = ward_name;
	}
	public String getMohalla_name() {
		return mohalla_name;
	}
	public void setMohalla_name(String mohalla_name) {
		this.mohalla_name = mohalla_name;
	}
	
	@Override
	public String toString() {
		return "MohallaDropDownModal [zone_no=" + zone_no + ", ward_name=" + ward_name + ", mohalla_name="
				+ mohalla_name + "]";
	}
	
}
