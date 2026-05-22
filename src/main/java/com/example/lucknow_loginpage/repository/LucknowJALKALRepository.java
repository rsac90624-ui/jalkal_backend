package com.example.lucknow_loginpage.repository;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.MohallaDropDownModal;

@Repository
public class LucknowJALKALRepository {
	@Autowired
	private NamedParameterJdbcTemplate nameparametertemplate;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	// Zone Name
	/*
	 * public List<?> getZoneNamesUsingModal() {
	 * 
	 * String sql = "SELECT DISTINCT zone_name FROM public.lucknow_road_net" +
	 * "  ORDER BY zone_name";
	 * 
	 * ResultSetExtractor<List<LucknowRoadNetModal>> extractor = rs -> {
	 * List<LucknowRoadNetModal> list = new ArrayList<>(); while (rs.next()) {
	 * LucknowRoadNetModal zone = new LucknowRoadNetModal();
	 * zone.setZone_name(rs.getString("zone_name"));
	 * //zone.setName(rs.getString("name")); list.add(zone); } return list; };
	 * 
	 * return nameparametertemplate.query(sql, extractor); }
	 */

	// Zone Nos
	public List<LucknowRoadNetModal> getZoneNosUsingModal() {

		String sql = """
				    SELECT DISTINCT zone_no
				    FROM public.lucknow_zone_boundary
				    ORDER BY zone_no
				""";
		ResultSetExtractor<List<LucknowRoadNetModal>> extractor = rs -> {
			List<LucknowRoadNetModal> list = new ArrayList<>();
			while (rs.next()) {
				LucknowRoadNetModal zone = new LucknowRoadNetModal();
				zone.setZone_no(rs.getString("zone_no"));
				// zone.setName(rs.getString("name"));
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
				    FROM public.lucknow_ward_boundary
				    WHERE zone_no = :zone_no
				    ORDER BY ward_no
				""";

		Map<String, Object> params = new HashMap<>();
		// params.put("zone_name", zone_name);
		params.put("zone_no", zone_no);

		return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
			LucknowRoadNetModal ward = new LucknowRoadNetModal();
			ward.setWard_no(rs.getString("ward_no"));
			ward.setWard_name(rs.getString("ward_name"));
			return ward;
		});
	}

	public List<MohallaDropDownModal> getWardNamesUsingModal(String zone_no) {

		String sql = """
				SELECT DISTINCT mohalla.ward_name
				FROM public.lko_zone_mohalla as mohalla
				join public.lucknow_ward_boundary as road
				on mohalla.zone_no = road.zone_no
				where mohalla.zone_no=:zone_no
				ORDER BY mohalla.ward_name;
				""";

		Map<String, Object> params = new HashMap<>();
		// params.put("zone_name", zone_name);
		params.put("zone_no", zone_no);

		return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
			MohallaDropDownModal wardname = new MohallaDropDownModal();
			wardname.setWard_name(rs.getString("ward_name"));
			return wardname;
		});
	}

	// Mohalla Name
	public List<MohallaDropDownModal> getMohallaNamesUsingModal(String ward_name) {

		String sql = """
				SELECT DISTINCT mohalla.mohalla_name
				FROM public.lko_zone_mohalla as mohalla
				join public.lucknow_zone_boundary as road
				on mohalla.zone_no = road.zone_no
				where mohalla.ward_name=:ward_name
				ORDER BY mohalla.mohalla_name;
				""";

		Map<String, Object> params = new HashMap<>();
		// params.put("zone_name", zone_name);
		// params.put("zone_no", zone_no);
		params.put("ward_name", ward_name);

		return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
			MohallaDropDownModal mohallaname = new MohallaDropDownModal();
			mohallaname.setMohalla_name(rs.getString("mohalla_name"));
			return mohallaname;
		});
	}

	public int saveTubewell(Map<String, Object> params) {

		String sql = """
				INSERT INTO lucknow_tubewell_jalkal_updated (
				name, zone_no, ward_no,
				ward_name, mohalla_name, latitude, longitude,
				tw_type, construction_year, constructed_by,
				current_status, mode_of_operation,
				supply_mode1, start_schedule1, end_schedule1,
				supply_mode2, start_schedule2, end_schedule2,
				supply_mode3, start_schedule3, end_schedule3,
				supply_mode4, start_schedule4, end_schedule4,
				supply_mode5, start_schedule5, end_schedule5,
				total_run_time,
				motor_capacity, discharge, column_pipe_depth, pumping_head,
				chlorination_status, electric_connection_no,
				img1, img2, img3, img4,
				strata_chart, wkt, created_at, created_by
				)
				VALUES (
				:name, :zone_no, :ward_no,
				:ward_name, :mohalla_name, :latitude, :longitude,
				:tw_type, :construction_year, :constructed_by,
				:current_status, :mode_of_operation,
				:supply_mode1, CAST(NULLIF(:start_schedule1,'') AS TIME), CAST(NULLIF(:end_schedule1,'') AS TIME),
				:supply_mode2, CAST(NULLIF(:start_schedule2,'') AS TIME), CAST(NULLIF(:end_schedule2,'') AS TIME),
				:supply_mode3, CAST(NULLIF(:start_schedule3,'') AS TIME), CAST(NULLIF(:end_schedule3,'') AS TIME),
				:supply_mode4, CAST(NULLIF(:start_schedule4,'') AS TIME), CAST(NULLIF(:end_schedule4,'') AS TIME),
				:supply_mode5, CAST(NULLIF(:start_schedule5,'') AS TIME), CAST(NULLIF(:end_schedule5,'') AS TIME),
				:total_run_time,
				:motor_capacity,
				:discharge,
				:column_pipe_depth,
				:pumping_head,
				:chlorination_status, :electric_connection_no,
				:img1, :img2, :img3, :img4,
				:strata_chart,
				ST_GeomFromText(:wkt,4326),
				now(),
				:created_by
				)
				RETURNING id
				""";

		KeyHolder keyHolder = new GeneratedKeyHolder();
		nameparametertemplate.update(sql, new MapSqlParameterSource(params), keyHolder, new String[] { "id" } // important
		);

		return keyHolder.getKey().intValue();
	}

// upadate tubewell 

	public int updateTubewell(Map<String, Object> params) {

		String sql = """
				        UPDATE public.tubewell
				        SET
				            name = :name,
				            zone_no = :zone_no,
				            ward_no = :ward_no,
				            ward_name = :ward_name,
				            mohalla_name = :mohalla_name,

				            latitude = :latitude,
				            longitude = :longitude,

				            tw_type = :tw_type,
				            construction_year = :construction_year,
				            constructed_by = :constructed_by,
				            current_status = :current_status,
				            mode_of_operation = :mode_of_operation,

				            supply_mode1 = :supply_mode1,
				            start_schedule1 = :start_schedule1,
				            end_schedule1 = :end_schedule1,

				            supply_mode2 = :supply_mode2,
				            start_schedule2 = :start_schedule2,
				            end_schedule2 = :end_schedule2,

				            supply_mode3 = :supply_mode3,
				            start_schedule3 = :start_schedule3,
				            end_schedule3 = :end_schedule3,

				            supply_mode4 = :supply_mode4,
				            start_schedule4 = :start_schedule4,
				            end_schedule4 = :end_schedule4,

				            supply_mode5 = :supply_mode5,
				            start_schedule5 = :start_schedule5,
				            end_schedule5 = :end_schedule5,

				            total_run_time = :total_run_time,

				            motor_capacity = :motor_capacity,
				            discharge = :discharge,
				            column_pipe_depth = :column_pipe_depth,
				            pumping_head = :pumping_head,

				            chlorination_status = :chlorination_status,
				            electric_connection_no = :electric_connection_no,

				           wkt = CASE
				           WHEN :wkt IS NULL OR :wkt = '' THEN wkt
				           ELSE :wkt
				           END,

				            updated_by = :updated_by,
				            updated_at = NOW()
				        WHERE id = :id
				        """;

		return nameparametertemplate.update(sql, params);
	}

	// Tubewell Image Table
	public void saveTubewellImage(int tubewellId, String imagePath, int order, String username, double longitude,
			double latitude, Timestamp createdAt) {

		String sql = """
				    INSERT INTO lucknow_tubewell_jalkal_updated_images
				    (tubewell_id, image_path, image_order, created_by, created_at,latitude,longitude)
				    VALUES (:tubewell_id,:image_path,:image_order,:created_by,:created_at,:latitude,:longitude)
				""";
		Map<String, Object> params = new HashMap<>();
		params.put("tubewell_id", tubewellId);
		params.put("image_path", imagePath);
		params.put("image_order", order);
		params.put("created_by", username);
		params.put("latitude", latitude);
		params.put("longitude", longitude);
		params.put("created_at", createdAt);

		nameparametertemplate.update(sql, params);
	}

	// Ensure ALL expected keys exist
	private double convertRunTime(Object value) {
		if (value == null)
			return 0;
		String str = value.toString();
		String[] parts = str.split(" ");
		int hours = Integer.parseInt(parts[0]);
		int minutes = Integer.parseInt(parts[2]);
		return hours + (minutes / 60.0);
	}

	// CWR - Submit Form
	public int saveCWR(Map<String, Object> data) {
		// 2️ Create params map
		Map<String, Object> params = new HashMap<>();

		// 3️ Basic fields
		// params.put("asset_id", assetId);
		params.put("name", data.get("name"));
		params.put("zone_no", data.get("zone_no"));
		params.put("ward_no", data.get("ward_no"));
		params.put("ward_name", data.get("ward_name"));
		params.put("mohalla_name", data.get("mohalla_name"));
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
		params.put("created_by", data.get("created_by"));
		params.put("wkt", data.get("wkt"));

		// 4️ PUMPS — THIS IS THE FIX
		int MAX_PUMPS = 10;
		for (int i = 1; i <= MAX_PUMPS; i++) {
			params.put("pump" + i + "_install_year", data.get("pump" + i + "_install_year"));

			params.put("pump" + i + "_capacity", data.get("pump" + i + "_capacity"));

			params.put("pump" + i + "_head", data.get("pump" + i + "_head"));

			params.put("pump" + i + "_discharge", data.get("pump" + i + "_discharge"));
		}
		System.out.println("pump1_capacity = " + params.get("pump1_capacity"));

		// 5️ SQL (unchanged)
		String sql = """
				    INSERT INTO public.lucknow_cwr_jalkal_updated (
				        name, zone_no, ward_no, ward_name, mohalla_name,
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
				        pump8_install_year, pump8_capacity, pump8_head, pump8_discharge,
				        pump9_install_year, pump9_capacity, pump9_head, pump9_discharge,
				        pump10_install_year, pump10_capacity, pump10_head, pump10_discharge,
				        wkt,
				        created_at, created_by
				    )
				    VALUES (
				        :name, :zone_no, :ward_no, :ward_name, :mohalla_name,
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
				        :pump8_install_year, :pump8_capacity, :pump8_head, :pump8_discharge,
				        :pump9_install_year, :pump9_capacity, :pump9_head, :pump9_discharge,
				        :pump10_install_year, :pump10_capacity, :pump10_head, :pump10_discharge,
				        ST_GeomFromText(:wkt, 4326),
				        now(),:created_by
				    )
				    RETURNING id
				""";

		// 6️ Execute with params (NOT data)
		KeyHolder keyHolder = new GeneratedKeyHolder();
		nameparametertemplate.update(sql, new MapSqlParameterSource(params), keyHolder, new String[] { "id" } // important
		);

		return keyHolder.getKey().intValue();
		// return nameparametertemplate.update(sql, params);
	}

	// CWR Image Table
	public void saveCWRImage(int cwrId, String imagePath, int order, String username, Double longitude, Double latitude,
			Timestamp createdAt) {

		String sql = """
				    INSERT INTO lucknow_cwr_jalkal_updated_images
				    (cwr_id, image_path, image_order, created_by, created_at,latitude,longitude)
				    VALUES (:cwr_id,:image_path,:image_order,:created_by,:created_at,:latitude,:longitude)
				""";
		Map<String, Object> params = new HashMap<>();
		params.put("cwr_id", cwrId);
		params.put("image_path", imagePath);
		params.put("image_order", order);
		params.put("created_by", username);
		params.put("latitude", latitude);
		params.put("longitude", longitude);
		params.put("created_at", createdAt);

		nameparametertemplate.update(sql, params);
	}

	// OHT - Submit Form
	public int saveOHT(Map<String, Object> data) {
		Map<String, Object> params = new HashMap<>();

		// params.put("asset_id", assetId);
		params.put("name", data.get("name"));
		params.put("zone_no", data.get("zone_no"));
		params.put("ward_no", data.get("ward_no"));
		params.put("ward_name", data.get("ward_name"));
		params.put("mohalla_name", data.get("mohalla_name"));
		params.put("latitude", data.get("latitude"));
		params.put("longitude", data.get("longitude"));
		params.put("construction_year", data.get("construction_year"));
		params.put("constructed_by", data.get("constructed_by"));
		params.put("electrical_connection_no", data.get("electrical_connection_no"));
		params.put("feeded_by", data.get("feeded_by"));
		params.put("capacity", data.get("capacity"));
		params.put("staging_height", data.get("staging_height"));
		params.put("level_indicator", data.get("level_indicator"));
		params.put("img1", data.get("img1"));
		params.put("img2", data.get("img2"));
		params.put("img3", data.get("img3"));
		params.put("img4", data.get("img4"));
		params.put("created_by", data.get("created_by"));
		params.put("wkt", data.get("wkt"));
		String sql = """
				    INSERT INTO public.lucknow_oht_jalkal_updated (
				        name, zone_no,
				        ward_no, ward_name, mohalla_name,
				        latitude, longitude,
				        construction_year, constructed_by,
				        electrical_connection_no, feeded_by,
				        capacity, staging_height, level_indicator,
				        img1, img2, img3, img4,
				        wkt,
				        created_at, created_by
				    )
				    VALUES (
				        :name, :zone_no,
				        :ward_no, :ward_name, :mohalla_name,
				        :latitude, :longitude,
				        :construction_year, :constructed_by,
				        :electrical_connection_no, :feeded_by,
				        :capacity, :staging_height, :level_indicator,
				        :img1, :img2, :img3, :img4,
				        ST_GeomFromText(:wkt, 4326),
				        now(),:created_by
				    )
				    RETURNING id
				""";
		KeyHolder keyHolder = new GeneratedKeyHolder();
		nameparametertemplate.update(sql, new MapSqlParameterSource(params), keyHolder, new String[] { "id" } // important
		);

		return keyHolder.getKey().intValue();
		// return nameparametertemplate.update(sql, data);
	}

	// OHT Image Table
	public void saveOHTImage(int ohtId, String imagePath, int order, String username, double longitude, double latitude,
			Timestamp createdAt) {

		String sql = """
				        INSERT INTO lucknow_oht_jalkal_updated_images
				        (oht_id, image_path, image_order, created_by, created_at, latitude, longitude)
				        VALUES (:oht_id,:image_path,:image_order,:created_by,:created_at,:latitude,:longitude)
				""";
		Map<String, Object> params = new HashMap<>();
		params.put("oht_id", ohtId);
		params.put("image_path", imagePath);
		params.put("image_order", order);
		params.put("created_by", username);
		params.put("latitude", latitude);
		params.put("longitude", longitude);
		params.put("created_at", createdAt);

		nameparametertemplate.update(sql, params);
	}

}
