package com.example.lucknow_loginpage.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.TubeWellLucknowJalkalUpdatedModal;

@Repository
public class LucknowJALKALRepository {
	@Autowired
	private NamedParameterJdbcTemplate nameparametertemplate;

	// Zone Name
	/*public List<?> getZoneNamesUsingModal() {

		String sql = "SELECT DISTINCT zone_name FROM public.lucknow_road_net" 
				+ "  ORDER BY zone_name";

		ResultSetExtractor<List<LucknowRoadNetModal>> extractor = rs -> {
			List<LucknowRoadNetModal> list = new ArrayList<>();
			while (rs.next()) {
				LucknowRoadNetModal zone = new LucknowRoadNetModal();
				zone.setZone_name(rs.getString("zone_name"));
				//zone.setName(rs.getString("name"));
				list.add(zone);
			}
			return list;
		};

		return nameparametertemplate.query(sql, extractor);
	}*/
	
  //Zone Nos
	public List<LucknowRoadNetModal> getZoneNosUsingModal() {

		String sql = """
				    SELECT DISTINCT zone_no
				    FROM public.lucknow_road_net
				    ORDER BY zone_no
				""";
		ResultSetExtractor<List<LucknowRoadNetModal>> extractor = rs -> {
			List<LucknowRoadNetModal> list = new ArrayList<>();
			while (rs.next()) {
				LucknowRoadNetModal zone = new LucknowRoadNetModal();
				zone.setZone_no(rs.getString("zone_no"));
				//zone.setName(rs.getString("name"));
				list.add(zone);
			}
			return list;
		};

		return nameparametertemplate.query(sql, extractor);
	}
	
	// Ward No
	public List<LucknowRoadNetModal> getWardNosUsingModal(String zone_no) {

		String sql = """
				    SELECT DISTINCT ward_no, ward_name
				    FROM public.lucknow_road_net
				    WHERE zone_no = :zone_no
				    ORDER BY ward_no
				""";

		Map<String, Object> params = new HashMap<>();
		//params.put("zone_name", zone_name);
		params.put("zone_no", zone_no);

		return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
			LucknowRoadNetModal ward = new LucknowRoadNetModal();
			ward.setWard_no(rs.getString("ward_no"));
			ward.setWard_name(rs.getString("ward_name"));
			return ward;
		});
	}
	
	// Ward Name
		public List<LucknowRoadNetModal> getWardNamesUsingModal(String zone_no,String ward_no) {

			String sql = """
					    SELECT DISTINCT ward_name
					    FROM public.lucknow_road_net
					    WHERE zone_no = :zone_no
					    and ward_no = :ward_no
					    ORDER BY ward_name
					""";

			Map<String, Object> params = new HashMap<>();
			//params.put("zone_name", zone_name);
			params.put("zone_no", zone_no);
			params.put("ward_no", ward_no);

			return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
				LucknowRoadNetModal wardname = new LucknowRoadNetModal();
				wardname.setWard_name(rs.getString("ward_name"));
				return wardname;
			});
		}
		

	/*public int saveJalkal(TubeWellUpdatedModal model) {




	    String sql = """
	        INSERT INTO public.lucknow_tubewell_jalkal_updated (
	            gid, ward_no, ward_name,
	            zone_no, zone_name, id,
	            width, depth, material,
	            condition, const_year, type,
	            ownership, status, length, remark, geom
	        )
	        VALUES (
	            :gid, :ward_no, :ward_name,
	            :zone_no, :zone_name, :id,
	            :width, :depth, :material,
	            :condition, :const_year, :type,
	            :ownership, :status, :length,
	            :remark, ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326)
	        )
	    """;
	    //System.out.println("GEOM JSON = " + model.getGeom());

	    return nameparametertemplate.update(
	        sql,
	        new BeanPropertySqlParameterSource(model)
	    );
	}*/
		// Tubewell - Submit Form
		public int saveTubewell(Map<String, Object> data) {

		    // Ensure ALL expected keys exist
		    Map<String, Object> params = new HashMap<>();

		    params.put("asset_id", data.get("asset_id"));
		    params.put("name", data.get("name"));
		    params.put("zone_no", data.get("zone_no"));
		    params.put("ward_no", data.get("ward_no"));
		    params.put("ward_name", data.get("ward_name"));
		    params.put("mohalla", data.get("mohalla"));
		    params.put("latitude", data.get("latitude"));
		    params.put("longitude", data.get("longitude"));
		    params.put("img1", data.get("img1"));
		    params.put("img2", data.get("img2"));
		    params.put("img3", data.get("img3"));
		    params.put("img4", data.get("img4"));
		    params.put("tw_type", data.get("tw_type"));
		    params.put("construction_year", data.get("construction_year"));
		    params.put("constructed_by", data.get("constructed_by"));
		    params.put("current_status", data.get("current_status"));
		    params.put("mode_of_operation", data.get("mode_of_operation"));
		    params.put("supply_mode", data.get("supply_mode"));
		    params.put("motor_capacity", data.get("motor_capacity"));
		    params.put("discharge", data.get("discharge"));
		    params.put("column_pipe_depth", data.get("column_pipe_depth"));
		    params.put("pumping_head", data.get("pumping_head"));
		    params.put("chlorination_status", data.get("chlorination_status"));
		    params.put("electric_connection_no", data.get("electric_connection_no"));
		    params.put("strata_chart", data.get("strata_chart"));

		    String sql = """
		        INSERT INTO lucknow_tubewell_jalkal_updated (
		            asset_id, name, zone_no, ward_no,
		            ward_name, mohalla, latitude, longitude,
		            tw_type, construction_year, constructed_by,
		            current_status, mode_of_operation, supply_mode,
		            motor_capacity, discharge, column_pipe_depth, pumping_head,
		            chlorination_status, electric_connection_no, img1, img2, img3, img4,
		            strata_chart, wkt, created_at
		        )
		        VALUES (
		            :asset_id, :name, :zone_no, :ward_no,
		            :ward_name, :mohalla, :latitude, :longitude,
		            :tw_type, :construction_year, :constructed_by,
		            :current_status, :mode_of_operation, :supply_mode,
		            :motor_capacity, :discharge, :column_pipe_depth, :pumping_head,
		            :chlorination_status, :electric_connection_no, 
		            :img1, :img2, :img3, :img4, :strata_chart,
		            ST_GeomFromText(:wkt, 4326),
		            now()
		        )
		    """;

		    return nameparametertemplate.update(sql, params);
		}
		
		// Sewage - Submit Form
		public int saveSewage(Map<String, Object> data) {

		    String sql = """
		        INSERT INTO public.lucknow_sewage_jalkal_updated (
		            asset_id, name,
		            zone_no, ward_no, ward_name,
		            latitude, longitude,
		            length, diameter,
		            ownership, pipe_material, flow_direction,
		            construction_year, condition_rating,
		            blockage_history, overflow_history,
		            desiltation_frequency,
		            last_maintenance_type,
		            maintenance_month, maintenance_year,
		            wkt,
		            created_at
		        )
		        VALUES (
		            :asset_id, :name,
		            :zone_no, :ward_no, :ward_name,
		            :latitude, :longitude,
		            :length, :diameter,
		            :ownership, :pipe_material, :flow_direction,
		            :construction_year, :condition_rating,
		            :blockage_history, :overflow_history,
		            :desiltation_frequency,
		            :last_maintenance_type,
		            :maintenance_month, :maintenance_year,
		            ST_GeomFromText(:wkt, 4326),
		            now()
		        )
		    """;

		    return nameparametertemplate.update(sql, data);
		}

     // CWR - Submit Form
		/*public int saveCWR(Map<String, Object> data) {
			//Map<String, Object> params = new HashMap<>();
			data.put("pump1_install_year", pump1InstallYear);
			data.put("pump1_capacity", pump1Capacity);
			data.put("pump1_head", pump1Head);
			data.put("pump1_discharge",pump1Discharge);
			data.put("pump2_install_year", pump2InstallYear);
			data.put("pump2_capacity", pump2Capacity);
			data.put("pump2_head", pump2Head);
			data.put("pump2_discharge", pump2Discharge);
			data.put("pump3_install_year", pump3InstallYear);
			data.put("pump3_capacity", pump3Capacity);
			data.put("pump3_head", pump3Head);
			data.put("pump3_discharge", pump3Discharge);
			data.put("pump4_install_year", pump4InstallYear);
			data.put("pump4_capacity", pump4Capacity);
			data.put("pump4_head", pump4Head);
			data.put("pump4_discharge", pump4Discharge);
			data.put("pump5_install_year", pump5InstallYear);
			data.put("pump5_capacity", pump5Capacity);
			data.put("pump5_head", pump5Head);
			data.put("pump5_discharge", pump5Discharge);
			data.put("pump6_install_year", pump6InstallYear);
			data.put("pump6_capacity", pump6Capacity);
			data.put("pump6_head", pump6Head);
			data.put("pump6_discharge", pump6Discharge);
			data.put("pump7_install_year", pump7InstallYear);
			data.put("pump7_capacity", pump7Capacity);
			data.put("pump7_head", pump7Head);
			data.put("pump7_discharge", pump7Discharge);

		    String sql = """
		        INSERT INTO public.lucknow_cwr_jalkal_updated (
		                    asset_id, name, zone_no, 
				            ward_no, ward_name, mohalla,
				            latitude, longitude,
				            construction_year, constructed_by,
				            electrical_connection_no, supply_mode,
				            capacity, level_indicator,
				            img1, img2, img3, img4,
				            pump1_install_year, pump1_capacity, pump1_head, pump1_discharge,
				            pump2_install_year, pump2_capacity, pump2_head, pump2_discharge,
				            pump3_install_year, pump3_capacity, pump3_head, pump3_discharge,
				            pump4_install_year, pump4_capacity, pump4_head, pump4_discharge,
				            pump5_install_year, pump5_capacity, pump5_head, pump5_discharge,
				            pump6_install_year, pump6_capacity, pump6_head, pump6_discharge,
				            pump7_install_year, pump7_capacity, pump7_head, pump7_discharge,
				            created_at
				        )
				        VALUES (
				            :asset_id, :name, :zone_no, 
				            :ward_no, :ward_name, :mohalla,
				            :latitude, :longitude,
				            :construction_year, :constructed_by,
				            :electrical_connection_no, :supply_mode,
				            :capacity, :level_indicator,
				            :img1, :img2, :img3, :img4,
				            :pump1_install_year, :pump1_capacity, :pump1_head, :pump1_discharge,
				            :pump2_install_year, :pump2_capacity, :pump2_head, :pump2_discharge,
				            :pump3_install_year, :pump3_capacity, :pump3_head, :pump3_discharge,
				            :pump4_install_year, :pump4_capacity, :pump4_head, :pump4_discharge,
				            :pump5_install_year, :pump5_capacity, :pump5_head, :pump5_discharge,
				            :pump6_install_year, :pump6_capacity, :pump6_head, :pump6_discharge,
				            :pump7_install_year, :pump7_capacity, :pump7_head, :pump7_discharge,
				            now()
				        )
				    """;

		    return nameparametertemplate.update(sql, data);
		}*/
		// CWR - Submit Form
		public int saveCWR(Map<String, Object> data) {
			
			// Prepare parameters to insert into SQL query
		    String sql = """
			INSERT INTO public.lucknow_cwr_jalkal_updated (
		}
			    asset_id, name, zone_no, ward_no, ward_name, mohalla,
			    latitude, longitude, construction_year, constructed_by,
			    electrical_connection_no, supply_mode, capacity, level_indicator,
			    img1, img2, img3, img4,
			    pump1_install_year, pump1_capacity, pump1_head, pump1_discharge,
			    pump2_install_year, pump2_capacity, pump2_head, pump2_discharge,
			    pump3_install_year, pump3_capacity, pump3_head, pump3_discharge,
			    pump4_install_year, pump4_capacity, pump4_head, pump4_discharge,
			    pump5_install_year, pump5_capacity, pump5_head, pump5_discharge,
			    pump6_install_year, pump6_capacity, pump6_head, pump6_discharge,
			    pump7_install_year, pump7_capacity, pump7_head, pump7_discharge,
			    wkt,
			    created_at
			)
			VALUES (
			    :asset_id, :name, :zone_no, :ward_no, :ward_name, :mohalla,
			    :latitude, :longitude, :construction_year, :constructed_by,
			    :electrical_connection_no, :supply_mode, :capacity, :level_indicator,
			    :img1, :img2, :img3, :img4,
			    :pump1_install_year, :pump1_capacity, :pump1_head, :pump1_discharge,
			    :pump2_install_year, :pump2_capacity, :pump2_head, :pump2_discharge,
			    :pump3_install_year, :pump3_capacity, :pump3_head, :pump3_discharge,
			    :pump4_install_year, :pump4_capacity, :pump4_head, :pump4_discharge,
			    :pump5_install_year, :pump5_capacity, :pump5_head, :pump5_discharge,
			    :pump6_install_year, :pump6_capacity, :pump6_head, :pump6_discharge,
			    :pump7_install_year, :pump7_capacity, :pump7_head, :pump7_discharge,
			    ST_GeomFromText(:wkt, 4326),
			    now()
			   )
            """;
		    // Execute the SQL query
		    return nameparametertemplate.update(sql, data);
		}
		
		/*public int saveCWR(Map<String, Object> data) {
		    // Pump data extraction from the map
		    Integer pump1InstallYear = (Integer) data.get("pump1_install_year");
		    Double pump1Capacity = (Double) data.get("pump1_capacity");
		    Double pump1Head = (Double) data.get("pump1_head");
		    Double pump1Discharge = (Double) data.get("pump1_discharge");

		    Integer pump2InstallYear = (Integer) data.get("pump2_install_year");
		    Double pump2Capacity = (Double) data.get("pump2_capacity");
		    Double pump2Head = (Double) data.get("pump2_head");
		    Double pump2Discharge = (Double) data.get("pump2_discharge");

		    Integer pump3InstallYear = (Integer) data.get("pump3_install_year");
		    Double pump3Capacity = (Double) data.get("pump3_capacity");
		    Double pump3Head = (Double) data.get("pump3_head");
		    Double pump3Discharge = (Double) data.get("pump3_discharge");

		    Integer pump4InstallYear = (Integer) data.get("pump4_install_year");
		    Double pump4Capacity = (Double) data.get("pump4_capacity");
		    Double pump4Head = (Double) data.get("pump4_head");
		    Double pump4Discharge = (Double) data.get("pump4_discharge");

		    Integer pump5InstallYear = (Integer) data.get("pump5_install_year");
		    Double pump5Capacity = (Double) data.get("pump5_capacity");
		    Double pump5Head = (Double) data.get("pump5_head");
		    Double pump5Discharge = (Double) data.get("pump5_discharge");

		    Integer pump6InstallYear = (Integer) data.get("pump6_install_year");
		    Double pump6Capacity = (Double) data.get("pump6_capacity");
		    Double pump6Head = (Double) data.get("pump6_head");
		    Double pump6Discharge = (Double) data.get("pump6_discharge");

		    Integer pump7InstallYear = (Integer) data.get("pump7_install_year");
		    Double pump7Capacity = (Double) data.get("pump7_capacity");
		    Double pump7Head = (Double) data.get("pump7_head");
		    Double pump7Discharge = (Double) data.get("pump7_discharge");

		    // Prepare parameters to insert into SQL query
		    String sql = """
		        INSERT INTO public.lucknow_cwr_jalkal_updated (
		            asset_id, name, zone_no, ward_no, ward_name, mohalla,
		            latitude, longitude, construction_year, constructed_by,
		            electrical_connection_no, supply_mode, capacity, level_indicator,
		            img1, img2, img3, img4,
		            pump1_install_year, pump1_capacity, pump1_head, pump1_discharge,
		            pump2_install_year, pump2_capacity, pump2_head, pump2_discharge,
		            pump3_install_year, pump3_capacity, pump3_head, pump3_discharge,
		            pump4_install_year, pump4_capacity, pump4_head, pump4_discharge,
		            pump5_install_year, pump5_capacity, pump5_head, pump5_discharge,
		            pump6_install_year, pump6_capacity, pump6_head, pump6_discharge,
		            pump7_install_year, pump7_capacity, pump7_head, pump7_discharge,
		            wkt,
		            created_at
		        )
		        VALUES (
		            :asset_id, :name, :zone_no, :ward_no, :ward_name, :mohalla,
		            :latitude, :longitude, :construction_year, :constructed_by,
		            :electrical_connection_no, :supply_mode, :capacity, :level_indicator,
		            :img1, :img2, :img3, :img4,
		            :pump1_install_year, :pump1_capacity, :pump1_head, :pump1_discharge,
		            :pump2_install_year, :pump2_capacity, :pump2_head, :pump2_discharge,
		            :pump3_install_year, :pump3_capacity, :pump3_head, :pump3_discharge,
		            :pump4_install_year, :pump4_capacity, :pump4_head, :pump4_discharge,
		            :pump5_install_year, :pump5_capacity, :pump5_head, :pump5_discharge,
		            :pump6_install_year, :pump6_capacity, :pump6_head, :pump6_discharge,
		            :pump7_install_year, :pump7_capacity, :pump7_head, :pump7_discharge,
		             ST_GeomFromText(:wkt, 4326),
		            now()
		        )
		    """;

		    // Add all parameters to the map
		    Map<String, Object> params = new HashMap<>();
		    params.put("asset_id", data.get("asset_id"));
		    params.put("name", data.get("name"));
		    params.put("zone_no", data.get("zone_no"));
		    params.put("ward_no", data.get("ward_no"));
		    params.put("ward_name", data.get("ward_name"));
		    params.put("mohalla", data.get("mohalla"));
		    params.put("latitude", data.get("latitude"));
		    params.put("longitude", data.get("longitude"));
		    params.put("construction_year", data.get("construction_year"));
		    params.put("constructed_by", data.get("constructed_by"));
		    params.put("electrical_connection_no", data.get("electrical_connection_no"));
		    params.put("supply_mode", data.get("supply_mode"));
		    params.put("capacity", data.get("capacity"));
		    params.put("level_indicator", data.get("level_indicator"));
		    params.put("img1", data.get("img1"));
		    params.put("img2", data.get("img2"));
		    params.put("img3", data.get("img3"));
		    params.put("img4", data.get("img4"));
		    params.put("wkt", data.get("wkt"));
		    
		    // Add pump data to params
		    params.put("pump1_install_year", pump1InstallYear);
		    params.put("pump1_capacity", pump1Capacity);
		    params.put("pump1_head", pump1Head);
		    params.put("pump1_discharge", pump1Discharge);
		    params.put("pump2_install_year", pump2InstallYear);
		    params.put("pump2_capacity", pump2Capacity);
		    params.put("pump2_head", pump2Head);
		    params.put("pump2_discharge", pump2Discharge);
		    params.put("pump3_install_year", pump3InstallYear);
		    params.put("pump3_capacity", pump3Capacity);
		    params.put("pump3_head", pump3Head);
		    params.put("pump3_discharge", pump3Discharge);
		    params.put("pump4_install_year", pump4InstallYear);
		    params.put("pump4_capacity", pump4Capacity);
		    params.put("pump4_head", pump4Head);
		    params.put("pump4_discharge", pump4Discharge);
		    params.put("pump5_install_year", pump5InstallYear);
		    params.put("pump5_capacity", pump5Capacity);
		    params.put("pump5_head", pump5Head);
		    params.put("pump5_discharge", pump5Discharge);
		    params.put("pump6_install_year", pump6InstallYear);
		    params.put("pump6_capacity", pump6Capacity);
		    params.put("pump6_head", pump6Head);
		    params.put("pump6_discharge", pump6Discharge);
		    params.put("pump7_install_year", pump7InstallYear);
		    params.put("pump7_capacity", pump7Capacity);
		    params.put("pump7_head", pump7Head);
		    params.put("pump7_discharge", pump7Discharge);

		    // Execute the SQL query
		    return nameparametertemplate.update(sql, params);
		}*/

		
		// OHT - Submit Form
		public int saveOHT(Map<String, Object> data) {

			 String sql = """
				        INSERT INTO public.lucknow_oht_jalkal_updated (
				            asset_id, name, zone_no, 
				            ward_no, ward_name, mohalla,
				            latitude, longitude,
				            construction_year, constructed_by,
				            electrical_connection_no, feeded_by,
				            capacity, staging_height, level_indicator,
				            img1, img2, img3, img4,
				            wkt,
				            created_at
				        )
				        VALUES (
				            :asset_id, :name, :zone_no, 
				            :ward_no, :ward_name, :mohalla,
				            :latitude, :longitude,
				            :construction_year, :constructed_by,
				            :electrical_connection_no, :feeded_by,
				            :capacity, :staging_height, :level_indicator,
				            :img1, :img2, :img3, :img4,
				            ST_GeomFromText(:wkt, 4326),
				            now()
				        )
				    """;

		    return nameparametertemplate.update(sql, data);
		}

}
