package com.example.lucknow_loginpage.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class KanpurRoadNetUpdatedModal extends RoadUpdateModal{
			private String road_id;
			private String zone_no;
			private String zone_name;
			private String ward_no;
			private String ward_name;
			private String ownership;
			private String own_class;
			private String road_name;
			private String category;
			private String condition;
			private String material;
			private String material_c;
			private Double yoc;
			private String cus;
			
			private Double row_meter;
			private Double row_apr;
			private Double carriage_w;
			private Double length_met;
			private Double length_km;

//			private String row_meter;
//			private String row_apr;
			private String rowcls;
//			private String carriage_w;
//			private String length_met;
//			private String length_km;
			private String start_lat;
			private String start_long;
			private String end_lat;
			private String end_long;
			private String gis_id;
			private String major_land;
			private String footpath;
			private String manhole;
			private String median;
			private String drain;
			private String drain_type;
			private String drain_mtrl;
			private String transformer;
			private String rmu;
			private String electric_p;
			private String strt_slr_l;
			private String hp_well;
			private String gov_office;
			private String edu_instit;
			private String bank_atm;
			private String hospital;
			private String stadium;
			private String park;
			private String reli_place;
			private String graveyard;
			private String transport;
			private String water_body;
			private String remark;
			private String gis_id_1;
			private String geom;
			private String cus_class;
			
			public String getRoad_id() {
				return road_id;
			}
			public void setRoad_id(String road_id) {
				this.road_id = road_id;
			}
			public String getZone_no() {
				return zone_no;
			}
			public void setZone_no(String zone_no) {
				this.zone_no = zone_no;
			}
			public String getZone_name() {
				return zone_name;
			}
			public void setZone_name(String zone_name) {
				this.zone_name = zone_name;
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
			public String getOwnership() {
				return ownership;
			}
			public void setOwnership(String ownership) {
				this.ownership = ownership;
			}
			public String getOwn_class() {
				return own_class;
			}
			public void setOwn_class(String own_class) {
				this.own_class = own_class;
			}
			public String getRoad_name() {
				return road_name;
			}
			public void setRoad_name(String road_name) {
				this.road_name = road_name;
			}
			public String getCategory() {
				return category;
			}
			public void setCategory(String category) {
				this.category = category;
			}
			public String getCondition() {
				return condition;
			}
			public void setCondition(String condition) {
				this.condition = condition;
			}
			public String getMaterial() {
				return material;
			}
			public void setMaterial(String material) {
				this.material = material;
			}
			public String getMaterial_c() {
				return material_c;
			}
			public void setMaterial_c(String material_c) {
				this.material_c = material_c;
			}
			public Double getYoc() {
				return yoc;
			}
			public void setYoc(Double yoc) {
				this.yoc = yoc;
			}
			public String getCus() {
				return cus;
			}
			public void setCus(String cus) {
				this.cus = cus;
			}

			public String getRowcls() {
				return rowcls;
			}
			public void setRowcls(String rowcls) {
				this.rowcls = rowcls;
			}

			public Double getRow_meter() {
				return row_meter;
			}
			public void setRow_meter(Double row_meter) {
				this.row_meter = row_meter;
			}
			public Double getRow_apr() {
				return row_apr;
			}
			public void setRow_apr(Double row_apr) {
				this.row_apr = row_apr;
			}
			public Double getCarriage_w() {
				return carriage_w;
			}
			public void setCarriage_w(Double carriage_w) {
				this.carriage_w = carriage_w;
			}
			public Double getLength_met() {
				return length_met;
			}
			public void setLength_met(Double length_met) {
				this.length_met = length_met;
			}
			public Double getLength_km() {
				return length_km;
			}
			public void setLength_km(Double length_km) {
				this.length_km = length_km;
			}
			public String getStart_lat() {
				return start_lat;
			}
			public void setStart_lat(String start_lat) {
				this.start_lat = start_lat;
			}
			public String getStart_long() {
				return start_long;
			}
			public void setStart_long(String start_long) {
				this.start_long = start_long;
			}
			public String getEnd_lat() {
				return end_lat;
			}
			public void setEnd_lat(String end_lat) {
				this.end_lat = end_lat;
			}
			public String getEnd_long() {
				return end_long;
			}
			public void setEnd_long(String end_long) {
				this.end_long = end_long;
			}
			public String getGis_id() {
				return gis_id;
			}
			public void setGis_id(String gis_id) {
				this.gis_id = gis_id;
			}
			public String getMajor_land() {
				return major_land;
			}
			public void setMajor_land(String major_land) {
				this.major_land = major_land;
			}
			public String getFootpath() {
				return footpath;
			}
			public void setFootpath(String footpath) {
				this.footpath = footpath;
			}
			public String getManhole() {
				return manhole;
			}
			public void setManhole(String manhole) {
				this.manhole = manhole;
			}
			public String getMedian() {
				return median;
			}
			public void setMedian(String median) {
				this.median = median;
			}
			public String getDrain() {
				return drain;
			}
			public void setDrain(String drain) {
				this.drain = drain;
			}
			public String getDrain_type() {
				return drain_type;
			}
			public void setDrain_type(String drain_type) {
				this.drain_type = drain_type;
			}
			public String getDrain_mtrl() {
				return drain_mtrl;
			}
			public void setDrain_mtrl(String drain_mtrl) {
				this.drain_mtrl = drain_mtrl;
			}
			public String getTransformer() {
				return transformer;
			}
			public void setTransformer(String transformer) {
				this.transformer = transformer;
			}
			public String getRmu() {
				return rmu;
			}
			public void setRmu(String rmu) {
				this.rmu = rmu;
			}
			public String getElectric_p() {
				return electric_p;
			}
			public void setElectric_p(String electric_p) {
				this.electric_p = electric_p;
			}
			public String getStrt_slr_l() {
				return strt_slr_l;
			}
			public void setStrt_slr_l(String strt_slr_l) {
				this.strt_slr_l = strt_slr_l;
			}
			public String getHp_well() {
				return hp_well;
			}
			public void setHp_well(String hp_well) {
				this.hp_well = hp_well;
			}
			public String getGov_office() {
				return gov_office;
			}
			public void setGov_office(String gov_office) {
				this.gov_office = gov_office;
			}
			public String getEdu_instit() {
				return edu_instit;
			}
			public void setEdu_instit(String edu_instit) {
				this.edu_instit = edu_instit;
			}
			public String getBank_atm() {
				return bank_atm;
			}
			public void setBank_atm(String bank_atm) {
				this.bank_atm = bank_atm;
			}
			public String getHospital() {
				return hospital;
			}
			public void setHospital(String hospital) {
				this.hospital = hospital;
			}
			public String getStadium() {
				return stadium;
			}
			public void setStadium(String stadium) {
				this.stadium = stadium;
			}
			public String getPark() {
				return park;
			}
			public void setPark(String park) {
				this.park = park;
			}
			public String getReli_place() {
				return reli_place;
			}
			public void setReli_place(String reli_place) {
				this.reli_place = reli_place;
			}
			public String getGraveyard() {
				return graveyard;
			}
			public void setGraveyard(String graveyard) {
				this.graveyard = graveyard;
			}
			public String getTransport() {
				return transport;
			}
			public void setTransport(String transport) {
				this.transport = transport;
			}
			
			public String getWater_body() {
				return water_body;
			}
			public void setWater_body(String water_body) {
				this.water_body = water_body;
			}
			public String getRemark() {
				return remark;
			}
			public void setRemark(String remark) {
				this.remark = remark;
			}
			public String getGis_id_1() {
				return gis_id_1;
			}
			public void setGis_id_1(String gis_id_1) {
				this.gis_id_1 = gis_id_1;
			}
			public String getGeom() {
				return geom;
			}
			public void setGeom(String geom) {
				this.geom = geom;
			}
			public String getCus_class() {
				return cus_class;
			}
			public void setCus_class(String cus_class) {
				this.cus_class = cus_class;
			}
			@Override
			public String toString() {
				return "KanpurRoadNetUpdatedModal [road_id=" + road_id + ", zone_no=" + zone_no + ", zone_name="
						+ zone_name + ", ward_no=" + ward_no + ", ward_name=" + ward_name + ", ownership=" + ownership
						+ ", own_class=" + own_class + ", road_name=" + road_name + ", category=" + category
						+ ", condition=" + condition + ", material=" + material + ", material_c=" + material_c + ", yoc="
						+ yoc + ", cus=" + cus + ", row_meter=" + row_meter + ", row_apr=" + row_apr + ", rowcls=" + rowcls
						+ ", carriage_w=" + carriage_w + ", length_met=" + length_met + ", length_km=" + length_km
						+ ", start_lat=" + start_lat + ", start_long=" + start_long + ", end_lat=" + end_lat + ", end_long="
						+ end_long + ", gis_id=" + gis_id + ", major_land=" + major_land + ", footpath=" + footpath
						+ ", manhole=" + manhole + ", median=" + median + ", drain=" + drain + ", drain_type=" + drain_type
						+ ", drain_mtrl=" + drain_mtrl + ", transformer=" + transformer + ", rmu=" + rmu + ", electric_p="
						+ electric_p + ", strt_slr_l=" + strt_slr_l + ", hp_well=" + hp_well + ", gov_office=" + gov_office
						+ ", edu_instit=" + edu_instit + ", bank_atm=" + bank_atm + ", hospital=" + hospital + ", stadium="
						+ stadium + ", park=" + park + ", reli_place=" + reli_place + ", graveyard=" + graveyard
						+ ", transport=" + transport + ", water_body=" + water_body + ", remark=" + remark + ", gis_id_1="
						+ gis_id_1 + ", geom=" + geom + ", cus_class=" + cus_class + "]";
			}
			@Override
		    public String getTableName() {
		        return "kanpur_nn.kanpur_road_net_updated";
		    }
	
		    @Override
		    public Map<String, Object> getColumnValues() {
		        Map<String, Object> map = new LinkedHashMap<>();
		        map.put("road_id", getRoad_id());
		        map.put("zone_no", getZone_no());
		        map.put("zone_name", getZone_name());
		        map.put("ward_no", getWard_no());
		        map.put("ward_name", getWard_name());
		        map.put("ownership", getOwnership());
		        map.put("own_class", getOwn_class());
		        map.put("road_name", getRoad_name());
		        map.put("category", getCategory());
		        map.put("condition", getCondition());
		        map.put("material", getMaterial());
		        map.put("material_c", getMaterial_c());
		        map.put("yoc", getYoc());
		        map.put("cus", getCus());
		        map.put("row_meter", getRow_meter());
		        map.put("row_apr", getRow_apr());
		        map.put("rowcls", getRowcls());
		        map.put("carriage_w", getCarriage_w());
		        map.put("length_met", getLength_met());
		        map.put("length_km", getLength_km());
		        map.put("start_lat", getStart_lat());
		        map.put("start_long", getStart_long());
		        map.put("end_lat", getEnd_lat());
		        map.put("end_long", getEnd_long());
		        map.put("gis_id", getGis_id());
		        map.put("major_land", getMajor_land());
		        map.put("footpath", getFootpath());
		        map.put("manhole", getManhole());
		        map.put("median", getMedian());
		        map.put("drain", getDrain());
		        map.put("drain_type", getDrain_type());
		        map.put("drain_mtrl", getDrain_mtrl());
		        map.put("transformer", getTransformer());
		        map.put("rmu", getRmu());
		        map.put("electric_p", getElectric_p());
		        map.put("strt_slr_l", getStrt_slr_l());
		        map.put("hp_well", getHp_well());
		        map.put("gov_office", getGov_office());
		        map.put("edu_instit", getEdu_instit());
		        map.put("bank_atm", getBank_atm());
		        map.put("hospital", getHospital());
		        map.put("stadium", getStadium());
		        map.put("park", getPark());
		        map.put("reli_place", getReli_place());
		        map.put("graveyard", getGraveyard());
		        map.put("transport", getTransport());
		        map.put("water_body", getWater_body());
		        map.put("remark", getRemark());
		        map.put("gis_id_1", getGis_id_1());
		        map.put("cus_class", getCus_class());
		        return map;
		    }
		}

