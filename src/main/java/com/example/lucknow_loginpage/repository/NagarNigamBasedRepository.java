package com.example.lucknow_loginpage.repository;

import java.util.ArrayList;


import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.locationtech.jts.io.WKTReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

import com.example.lucknow_loginpage.model.AligarhRoadNetModal;
import com.example.lucknow_loginpage.model.KanpurRoadNetModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.model.AligarhWardBoundaryModal;
import com.example.lucknow_loginpage.model.KanpurWardBoundaryModal;
import com.example.lucknow_loginpage.model.LucknowWardBoundaryModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.RoadNetworkTable;
import com.example.lucknow_loginpage.model.RoadUpdateModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;

@Repository
public class NagarNigamBasedRepository {

	@Autowired
	private NamedParameterJdbcTemplate nameparametertemplate;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	// Nagar Nigam Options

	public List<NagarNigamModal> findByAll() {
		String sql = "SELECT nigam_id, name FROM nagar_nigam "+
				" WHERE name NOT IN (SELECT nagarnigam FROM users_from_up)";

		ResultSetExtractor<List<NagarNigamModal>> extractor = rs -> {
			List<NagarNigamModal> list = new ArrayList<>();
			while (rs.next()) {
				NagarNigamModal nagar = new NagarNigamModal();
				nagar.setNigam_id(rs.getString("nigam_id"));
				nagar.setName(rs.getString("name"));
				list.add(nagar);
			}
			return list;
		};

		return nameparametertemplate.query(sql, extractor);
	}

	// Modals for Road  

	private Class<?> getModelClassByNigam(String nagarnigam) {

		switch (nagarnigam.trim()) {
		case "Lucknow Nagar Nigam":
			return LucknowRoadNetModal.class;

		case "Kanpur Nagar Nigam":
			return KanpurRoadNetModal.class;

		case "Aligarh Nagar Nigam":
			return AligarhRoadNetModal.class;

		default:
			throw new IllegalArgumentException("Invalid Nagar Nigam: " + nagarnigam);
		}
	}

	// Tables for different schema's tables 

	private String getTableNameByNigam(String nagarnigam) {
		if (nagarnigam == null)
			return null;

		switch (nagarnigam.trim()) {
		case "Lucknow Nagar Nigam":
			return "public.lucknow_road_net";
		case "Kanpur Nagar Nigam":
			return "kanpur_nn.kanpur_road_net";
		case "Aligarh Nagar Nigam":
			return "alg_nn.aligarh_road_net_updated";
		default:
			return null;
		}
	}

	/*
	 * private Map<String, String> getTablesByNagar(String nigam) {
	 * 
	 * Map<String, String> tables = new HashMap<>();
	 * 
	 * switch (nigam.toLowerCase()) { case "Lucknow Nagar Nigam":
	 * tables.put("roads", "public.lucknow_road_net"); tables.put("wardboundary",
	 * "public.lucknow_ward_boundary"); break;
	 * 
	 * case "Kanpur Nagar Nigam": tables.put("roads", "kanpur_nn.kanpur_road_net");
	 * tables.put("wardboundary", "kanpur_nn.kanpur_ward_boundary"); break;
	 * 
	 * case "Aligarh Nagar Nigam": tables.put("roads",
	 * "alg_nn.aligarh_road_net_updated"); tables.put("wardboundary",
	 * "alg_nn.aligarh_ward_boundary"); break;
	 * 
	 * default: throw new RuntimeException("Invalid Nagar Nigam!"); }
	 * 
	 * return tables;
	 }*/

	// Map for Road table from different schemas

	public Map<String, String> roadTableMap = Map.of(
			"Lucknow Nagar Nigam", "public.lucknow_road_net",
			"Kanpur Nagar Nigam",  "kanpur_nn.kanpur_road_net",
			"Aligarh Nagar Nigam", "alg_nn.aligarh_road_net_updated"
			);

	// Map for Ward table from different schemas

	public Map<String, String> wardTableMap = Map.of(
			"Lucknow Nagar Nigam", "public.lucknow_ward_boundary",
			"Kanpur Nagar Nigam",  "kanpur_nn.kanpur_ward_boundary",
			"Aligarh Nagar Nigam", "alg_nn.aligarh_ward_boundary"
			);


	public String getUserNigam(String username, String password) {
		String sql = "SELECT nagarnigam FROM public.users_from_up WHERE username = :username AND password = :password";
		Map<String, Object> p = new HashMap<>();
		p.put("username", username);
		p.put("password", password);

		List<String> res = nameparametertemplate.query(sql, p, (rs, rowNum) -> rs.getString("nagarnigam"));
		return res.isEmpty() ? null : res.get(0);
	}

	public List<UserCredentialModal> findByAllUser() {
		String sql = "SELECT id, username, password, nagarnigam FROM public.users_from_up";

		ResultSetExtractor<List<UserCredentialModal>> extractor = rs -> {
			List<UserCredentialModal> list = new ArrayList<>();
			while (rs.next()) {
				UserCredentialModal user = new UserCredentialModal();
				user.setId(rs.getString("id"));
				user.setUsername(rs.getString("username"));
				user.setPassword(rs.getString("password"));
				user.setNagarnigam(rs.getString("nagarnigam"));
				list.add(user);
			}
			return list;
		};

		return nameparametertemplate.query(sql, extractor);
	}

	// login

	public boolean isValidUser(String username, String password) {
		String sql = "SELECT COUNT(*) as cnt FROM public.users_from_up WHERE username = :username AND password = :password";
		Map<String, Object> p = new HashMap<>();
		p.put("username", username);
		p.put("password", password);

		Integer count = nameparametertemplate.query(sql, p, rs -> {
			if (rs.next())
				return rs.getInt("cnt");
			return 0;
		});

		try {
			Integer c = nameparametertemplate.queryForObject(sql, p, Integer.class);
			return c != null && c > 0;
		} catch (EmptyResultDataAccessException e) {
			return false;
		}
	}

	// Sign up
	public boolean usernameExists(String username) {
		String sql = "SELECT COUNT(*) FROM public.users_from_up WHERE username = ?";
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);
		return count != null && count > 0;
	}

	public boolean nagarnigamExists(String nagarnigam) {
		String sql = "SELECT COUNT(*) FROM public.users_from_up WHERE nagarnigam = ?";
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, nagarnigam);
		return count != null && count > 0;
	}

	public int saveUser(UserCredentialModal user) {
		String sql = "INSERT INTO public.users_from_up (username, password, nagarnigam) VALUES (?, ?, ?)";
		return jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getNagarnigam());
	}

	// forgot password

	public int updatePassword(String email, String newPassword) {
		String sql = "UPDATE public.users_from_up SET password = ? WHERE email = ?";
		return jdbcTemplate.update(sql, newPassword, email);
	}

	// Zone Name

	public List<?> getZonesUsingModal(String username, String password) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {
			return Collections.emptyList();
		}

		String tableName = getTableNameByNigam(nagarnigam);
		Class<?> modalClass = getModelClassByNigam(nagarnigam);

		if (tableName == null || modalClass == null)
			return Collections.emptyList();

		String sql = "SELECT DISTINCT zone_name FROM " + tableName + " WHERE own_class = ("
				+ "   SELECT nagarnigam FROM public.users_from_up WHERE username = :username AND password = :password"
				+ " ) ORDER BY zone_name";

		Map<String, Object> params = new HashMap<>();
		params.put("username", username);
		params.put("password", password);
		params.put("nagarnigam", nagarnigam);

		ResultSetExtractor<List<?>> extractor = rs -> {
			List<Object> zones = new ArrayList<>();
			while (rs.next()) {
				try {
					Object modal = modalClass.getDeclaredConstructor().newInstance();
					modalClass.getMethod("setZone_name", String.class).invoke(modal, rs.getString("zone_name"));
					zones.add(modal);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return zones;
		};

		return nameparametertemplate.query(sql, params, extractor);
	}

	// Ward No

	public List<?> getWardsUsingModal(String username, String password, String zone_name) {

		String sqlNigam = "SELECT nagarnigam FROM public.users_from_up WHERE username = :username AND password = :password";

		Map<String, Object> userParams = new HashMap<>();
		userParams.put("username", username);
		userParams.put("password", password);

		String nagarnigam = nameparametertemplate.queryForObject(sqlNigam, userParams, String.class);

		String tableName = getTableNameByNigam(nagarnigam);
		Class<?> modalClass = getModelClassByNigam(nagarnigam);

		if (tableName == null || modalClass == null) {
			throw new RuntimeException("Invalid Nagar Nigam selected.");
		}

		String sql = "SELECT DISTINCT ward_no FROM " + tableName + " WHERE zone_name = :zone_name AND own_class = ("
				+ "   SELECT nagarnigam FROM public.users_from_up WHERE username = :username AND password = :password"
				+ " ) ORDER BY ward_no";

		Map<String, Object> params = new HashMap<>();
		params.put("zone_name", zone_name);
		params.put("username", username);
		params.put("password", password);

		ResultSetExtractor<List<?>> extractor = rs -> {
			List<Object> wards = new ArrayList<>();

			while (rs.next()) {
				try {
					Object modal = modalClass.getDeclaredConstructor().newInstance();
					modalClass.getMethod("setWard_no", String.class).invoke(modal, rs.getString("ward_no"));
					wards.add(modal);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return wards;
		};

		return nameparametertemplate.query(sql, params, extractor);
	}

	// Ward + Road mapping 
	public Map<String, Object> getCombinedRoadsAndBoundary(
			String username,
			String password,
			String zone_name,
			String ward_no,
			boolean yoc15,
			boolean yoc5) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {

			throw new RuntimeException("Invalid user or Nagar Nigam not found.");
		}

		String roadTable = roadTableMap.get(nagarnigam);
		String wardTable = wardTableMap.get(nagarnigam);

		if (roadTable == null || wardTable == null) {
			throw new RuntimeException("Tables not found for Nagar Nigam: " + nagarnigam);
		}

		StringBuilder yocFilter = new StringBuilder();
		if (yoc15 && yoc5) {
			yocFilter.append(" AND ((EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5) ")
			.append(" OR (EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5)) ");
		} else if (yoc15) {
			yocFilter.append(" AND (EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5) ");
		} else if (yoc5) {
			yocFilter.append(" AND (EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5) ");
		}

		String sql =
				"SELECT ST_AsGeoJSON(ST_Collect(geom)) AS merged_geometry " +
						"FROM (" +
						"  SELECT ST_SetSRID(r.geom, 4326) AS geom " +
						"  FROM " + roadTable + " r " +
						"  WHERE r.own_class = :nagarnigam " +
						"    AND r.zone_name = :zone_name " +
						"    AND r.ward_no = :ward_no " +
						yocFilter.toString() +     
						"  UNION ALL " +
						"  SELECT ST_SetSRID(w.geom, 4326) AS geom " +
						"  FROM " + wardTable + " w " +
						"  WHERE w.ward_no = :ward_no " +  
						") AS geom_table";

		Map<String, Object> params = new HashMap<>();
		params.put("nagarnigam", nagarnigam);
		params.put("zone_name", zone_name);
		params.put("ward_no", ward_no);

		String mergedGeometry =
				nameparametertemplate.queryForObject(sql, params, String.class);

		return Collections.singletonMap("merged_geometry", mergedGeometry);
	}

	//road details list
	public List<LucknowRoadNetModal> fetchRoads(
			String username,
			String password,
			String zoneName,
			String wardNo,
			boolean yoc15,
			boolean yoc5
			) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {
			throw new RuntimeException("Invalid user or Nagar Nigam not found.");
		}

		String roadTable = roadTableMap.get(nagarnigam);

		if (roadTable == null) {
			throw new RuntimeException("Tables not found for Nagar Nigam: " + nagarnigam);
		}

		StringBuilder sql = new StringBuilder(
				"SELECT  * " +
						/*
						 * "road_id, zone_no, zone_name, ward_no, ward_name, ownership, own_class, " +
						 * "road_name, category, condition, material, material_c, yoc, cus, cus_class, "
						 * + "row_meter, row_apr, rowcls, carriage_w, length_met, length_km, " +
						 * "start_lat, start_long, end_lat, end_long, gis_id, gis_id_1, " +
						 * "major_land, footpath, manhole, median, drain, drain_type, drain_mtrl, " +
						 * "transforme, rmu, electric_p, strt_slr_l, hp_well, gov_office, edu_instit, "
						 * +
						 * "bank_atm, hospital, stadium, park, reli_place, graveyard, transport, water_body, remark, "
						 * + "ST_AsGeoJSON(geom) AS geom "
						 */

            "FROM " + roadTable + " " +
            "WHERE own_class = :nagarnigam " +
            "AND zone_name = :zone_name " +
            "AND ward_no = :ward_no "
				);

		if (yoc15 && yoc5) {
			sql.append("AND ((EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5) " +
					"OR (EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5)) ");
		} else if (yoc15) {
			sql.append("AND (EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5) ");
		} else if (yoc5) {
			sql.append("AND (EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5) ");
		}

		Map<String, Object> params = new HashMap<>();
		params.put("nagarnigam", nagarnigam);
		params.put("zone_name", zoneName);
		params.put("ward_no", wardNo);

		return nameparametertemplate.query(
				sql.toString(),
				params,
				new BeanPropertyRowMapper<>(LucknowRoadNetModal.class)
				);
	}


	// Search by road
	public List<?> getRoadNames(String username, String password, String zone_name, String ward_no,
			boolean yoc15, boolean yoc5) {

		String sqlNigam = "SELECT nagarnigam FROM public.users_from_up " +
				"WHERE username=:username AND password=:password";

		Map<String, Object> userParams = Map.of(
				"username", username,
				"password", password
				);

		String nagarnigam;

		try {
			nagarnigam = nameparametertemplate.queryForObject(sqlNigam, userParams, String.class);
		} catch (EmptyResultDataAccessException e) {
			throw new RuntimeException("Invalid username or password");
		}

		String tableName = getTableNameByNigam(nagarnigam);
		Class<?> modalClass = getModelClassByNigam(nagarnigam);

		if (tableName == null || modalClass == null) {
			throw new RuntimeException("Invalid Nagar Nigam selected");
		}

		StringBuilder yearFilter = new StringBuilder();

		if (yoc15) yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5)");
		if (yoc5) {
			if (yearFilter.length() > 0) yearFilter.append(" OR ");
			yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5)");
		}

		if (yearFilter.length() == 0) {
			throw new RuntimeException("Select at least one YOC filter");
		}

		String sql = "SELECT road.road_name FROM " + tableName + " AS road " +
				"WHERE road.own_class = :nigam " +
				"AND road.zone_name = :zone_name " +
				"AND road.ward_no = :ward_no " +
				"AND (" + yearFilter + ")"
				+ "order by road.road_name";

		Map<String, Object> params = new HashMap<>();
		params.put("nigam", nagarnigam);
		params.put("zone_name", zone_name);
		params.put("ward_no", ward_no);

		return nameparametertemplate.query(sql, params, rs -> {
			List<Object> list = new ArrayList<>();
			while (rs.next()) {
				try {
					Object obj = modalClass.getDeclaredConstructor().newInstance();
					modalClass.getMethod("setRoad_name", String.class)
					.invoke(obj, rs.getString("road_name"));
					list.add(obj);
				} catch (Exception e) {
					throw new RuntimeException("Model mapping error", e);
				}
			}
			return list;
		});
	}

	//Highlight road
	public Map<String, Object> getHighlightedRoad(String username, String password, String zone_name,
			String ward_no, String road_name, boolean yoc15, boolean yoc5) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {
			throw new RuntimeException("Invalid user or Nagar Nigam not found.");
		}

		String roadTable = roadTableMap.get(nagarnigam);
		String wardTable = wardTableMap.get(nagarnigam);

		if (roadTable == null || wardTable == null) {
			throw new RuntimeException("Tables not found for Nagar Nigam: " + nagarnigam);
		}

		StringBuilder yearFilter = new StringBuilder();

		if (yoc15) yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5)");
		if (yoc5) {
			if (yearFilter.length() > 0) yearFilter.append(" OR ");
			yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5)");
		}
		if (yearFilter.length() == 0) {
			throw new RuntimeException("Select at least one YOC filter");
		}

		String sql =
				"SELECT " +
						"  ST_AsGeoJSON(ST_Collect(r.geom)) AS all_roads, " +
						//"  (SELECT ST_AsGeoJSON(h.geom) FROM " + roadTable + " h " +
						"(SELECT json_build_object( " +
						"       'road_id', h.road_id, " +
						"       'road_name', h.road_name, " +
						"       'ward_no', h.ward_no, " +
						"       'ward_name', h.ward_name, " + 
						"       'zone_no', h.zone_no, " +
						"       'zone_name', h.zone_name, " +
						"       'category', h.category, " +
						"       'condition', h.condition, " +
						"       'yoc', h.yoc, " +
						"       'material', h.material, " +
						"       'length_met', h.length_met, " +
						"       'carriage_w', h.carriage_w, " +
						"       'drain_type', h.drain_type, " +
						"       'geom', ST_AsGeoJSON(h.geom) " +
						"     ) " +
						"   FROM " + roadTable + " h " +
						"   JOIN " + wardTable + " w ON h.ward_no = w.ward_no " +
						"   WHERE h.road_name = :road_name LIMIT 1) AS highlight_road " +
						"FROM " + roadTable + " r " +
						"JOIN " + wardTable + " w ON r.ward_no = w.ward_no " +
						"WHERE r.own_class = :nagarnigam " +
						"AND r.zone_name = :zone_name " +
						"AND r.ward_no = :ward_no " +
						"AND (" + yearFilter.toString() + ")";

		Map<String, Object> params = new HashMap<>();
		params.put("nagarnigam", nagarnigam);
		params.put("zone_name", zone_name);
		params.put("ward_no", ward_no);
		params.put("road_name", road_name);

		Map<String, Object> map = nameparametertemplate.queryForMap(sql, params);

		Map<String, Object> result = new HashMap<>();
		result.put("all_roads", map.get("all_roads"));
		result.put("highlight_road", map.get("highlight_road"));

		return result;
	}

	//create roads
	/*
	 * public Map<String, Object> addRoad(Map<String, Object> road) {
	 * 
	 * String sql =
	 * "INSERT INTO public.lucknow_road_net_updated (road_name, zone_name, ward_no, geom) "
	 * + "VALUES (:road_name, :zone_name, :ward_no, ST_AsGeoJSON(:geom, 4326)) " +
	 * "RETURNING id";
	 * 
	 * Map<String,Object> params = new HashMap<>(); params.put("road_name",
	 * road.get("road_name")); params.put("zone_name", road.get("zone_name"));
	 * params.put("ward_no", road.get("ward_no")); params.put("geom",
	 * road.get("geom")); // WKT LineString
	 * 
	 * Integer newId = nameparametertemplate.queryForObject(sql, params,
	 * Integer.class);
	 * 
	 * return Map.of("status", "success", "road_id", newId); }
	 */
	public int insertRoad(LucknowRoadNetUpdatedModal r) {

		String sql = """
				    UPDATE public.lucknow_road_net
				    SET
				        geom = ST_SetSRID(ST_GeomFromText(:geom), 4326),

				        road_name   = :road_name,
				        ownership   = :ownership,
				        own_class   = :own_class,
				        category    = :category,
				        condition   = :condition,
				        material    = :material,
				        material_c  = :material_c,
				        yoc         = :yoc,
				        cus         = :cus,
				        row_meter   = :row_meter,
				        row_apr     = :row_apr,
				        carriage_w  = :carriage_w,
				        drain       = :drain,
				        drain_type  = :drain_type,
				        drain_mtrl  = :drain_mtrl,
				        length_met  = :length_met,
				        length_km   = :length_km,
				        remark      = :remark
				    WHERE road_id = :road_id
				""";

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("road_id", r.getRoad_id())
				.addValue("geom", r.getGeom()) // WKT LINESTRING
				.addValue("road_name", r.getRoad_name())
				.addValue("ownership", r.getOwnership())
				.addValue("own_class", r.getOwn_class())
				.addValue("category", r.getCategory())
				.addValue("condition", r.getCondition())
				.addValue("material", r.getMaterial())
				.addValue("material_c", r.getMaterial_c())
				.addValue("yoc", r.getYoc())
				.addValue("cus", r.getCus())
				.addValue("row_meter", r.getRow_meter())
				.addValue("row_apr", r.getRow_apr())
				.addValue("carriage_w", r.getCarriage_w())
				.addValue("drain", r.getDrain())
				.addValue("drain_type", r.getDrain_type())
				.addValue("drain_mtrl", r.getDrain_mtrl())
				.addValue("length_met", r.getLength_met())
				.addValue("length_km", r.getLength_km())
				.addValue("remark", r.getRemark());

		int updated = nameparametertemplate.update(sql, params);

		if (updated == 0) {
			throw new RuntimeException("Road not found: " + r.getRoad_id());
		}

		return updated;
	}




	// Save Road
	public int saveRoad(LucknowRoadNetUpdatedModal r) {
		String sql = """
				INSERT INTO public.lucknow_road_net_updated(
				          road_id, zone_no, zone_name, ward_no, ward_name, ownership, own_class, road_name, category, condition, 
				          material, material_c, yoc, cus, row_meter, row_apr, rowcls, carriage_w, length_met, length_km, start_lat, 
				          start_long, end_lat, end_long, gis_id, major_land, footpath, manhole, median, drain, drain_type, drain_mtrl, 
				          transforme, rmu, electric_p, strt_slr_l, hp_well, gov_office, edu_instit, bank_atm, hospital, stadium, park, 
				          reli_place, graveyard, transport, water_body, remark, gis_id_1, geom, cus_class)
				          VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
				""";

		return jdbcTemplate.update(
				sql,
				r.getRoad_id(), r.getZone_no(),r.getZone_name(),r.getWard_no(),r.getWard_name(),r.getOwnership(),
				r.getOwn_class(),r.getRoad_name(),r.getCategory(),r.getCondition(),r.getMaterial(),r.getMaterial_c(),
				r.getYoc(),r.getCus(),r.getRow_meter(),r.getRow_apr(),r.getCarriage_w(),r.getLength_met(),r.getMajor_land(),
				r.getFootpath(),r.getManhole(),r.getMedian(),r.getDrain(),r.getDrain_type(),r.getDrain_mtrl(),r.getTransformer(),
				r.getRmu(),r.getElectric_p(),r.getStrt_slr_l(),r.getHp_well(),r.getGov_office(),r.getEdu_instit(),r.getBank_atm(),
				r.getHospital(),r.getStadium(),r.getPark(),r.getReli_place(),r.getGraveyard(),r.getTransport(),r.getWater_body(),r.getGeom(),r.getCus_class()
				);

	}

	// Save Reshape Exist Road
	public int saveExistRoad(LucknowRoadNetUpdatedModal model) {

		String sql = """
				INSERT INTO public.lucknow_road_net_updated (
				    road_id, zone_no, zone_name, ward_no, ward_name,
				    ownership, own_class, road_name, category, condition,
				    material, material_c, yoc, cus,
				    row_meter, row_apr, carriage_w,
				    length_met, length_km,
				    major_land, footpath, manhole, median,
				    drain, drain_type, drain_mtrl,
				    transforme, rmu, electric_p, strt_slr_l,
				    hp_well, gov_office, edu_instit, bank_atm,
				    hospital, stadium, park, reli_place,
				    graveyard, transport, remark,
				    geom
				)
				SELECT
				    ln.road_id,ln.zone_no,ln.zone_name,ln.ward_no,ln.ward_name,:ownership,:own_class,
				    ln.road_name:category,:condition,:material,:material_c,:yoc,:cus,
				    :row_meter,:row_apr,:carriage_w,:length_met,(:length_met / 1000.0),
				    :major_land,:footpath,:manhole,:median,:drain,:drain_type,:drain_mtrl,
				    :transforme,:rmu,:electric_p,:strt_slr_l,:hp_well,:gov_office,:edu_instit,
				    :bank_atm,:hospital,:stadium,:park,:reli_place,:graveyard,:transport,
				    :remark,
				    ST_SetSRID(ST_GeomFromText(:geom), 4326)
				FROM public.lucknow_road_net ln
				WHERE ln.road_id = :road_id
				""";
		BeanPropertySqlParameterSource params =
				new BeanPropertySqlParameterSource(model);
		return nameparametertemplate.update(sql, params);
	}


	// Highlighted Reshape Exist Road

	public Map<String, Object> getHighlightedExistRoad(
			String username, String password, String zone_name,
			String ward_no, String road_name, String road_id,
			boolean yoc15, boolean yoc5) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {
			throw new RuntimeException("Invalid user or Nagar Nigam not found.");
		}

		String roadTable = roadTableMap.get(nagarnigam);
		String wardTable = wardTableMap.get(nagarnigam);

		String updatedRoadTable = "lucknow_road_net";

		if (roadTable == null || wardTable == null) {
			throw new RuntimeException("Tables not found for Nagar Nigam: " + nagarnigam);
		}

		StringBuilder yearFilter = new StringBuilder();
		if (yoc15) yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc BETWEEN 1 AND 5)");
		if (yoc5) {
			if (yearFilter.length() > 0) yearFilter.append(" OR ");
			yearFilter.append("(EXTRACT(YEAR FROM CURRENT_DATE) - yoc > 5)");
		}
		if (yearFilter.length() == 0) {
			throw new RuntimeException("Select at least one YOC filter");
		}

		String sql = 
				/*"SELECT ST_AsGeoJSON(ST_Collect(r.geom)) AS all_roads, " +
						"(SELECT ST_AsGeoJSON(h.geom) FROM " + roadTable + " h " +
						"WHERE h.road_name = :road_name LIMIT 1) AS highlight_road, " +
						"(SELECT ST_AsGeoJSON(e.geom) FROM " + updatedRoadTable + " e " +
						"WHERE e.road_id = :road_id LIMIT 1) AS highlight_existroad " +
						"FROM "+ roadTable + " r " +
						"JOIN " + wardTable + " w ON r.ward_no = w.ward_no " +
						"WHERE r.own_class = :nagarnigam "+
						"AND r.zone_name = :zone_name "+
						"AND r.ward_no = :ward_no "+
						"AND (" + yearFilter.toString() + ")";*/
				"SELECT ST_AsGeoJSON(ST_Collect(r.geom)) AS all_roads, "+
				"(SELECT ST_AsGeoJSON(o.geom) FROM "+roadTable + " o "+
				"WHERE o.road_name = :road_name LIMIT 1) AS highlight_road, "+
				"(SELECT ST_AsGeoJSON(u.geom) FROM lucknow_road_net_updated  u "+
				"WHERE u.road_id = :road_id " +
				"ORDER BY u.gid DESC LIMIT 1) AS highlight_existroad "+
				"FROM " + roadTable + " r " +
				"JOIN " + wardTable + " w ON r.ward_no = w.ward_no "+
				"WHERE r.own_class = :nagarnigam "+
				"AND r.zone_name = :zone_name " +
				"AND r.ward_no = :ward_no "+
				"AND (" + yearFilter.toString() + ")";

		Map<String, Object> params = new HashMap<>();
		params.put("nagarnigam", nagarnigam);
		params.put("zone_name", zone_name);
		params.put("ward_no", ward_no);
		params.put("road_name", road_name);
		params.put("road_id", road_id); 

		Map<String, Object> map = nameparametertemplate.queryForMap(sql, params);

		Map<String, Object> result = new HashMap<>();
		result.put("all_roads", map.get("all_roads"));
		result.put("highlight_road", map.get("highlight_road"));
		result.put("highlight_existroad", map.get("highlight_existroad"));

		return result;
	}


	//  Road Update
	public void copyRoadToUpdatedTable(String roadId, String geomWkt) {
		String sql = """
				INSERT INTO public.lucknow_road_net_updated (
				    road_id, road_name, ward_no,
				    ward_name, zone_no, zone_name, geom, category, condition, yoc, major_land,
				    ownership, own_class, material, material_c, cus, row_meter, row_apr,
				    carriage_w, drain, drain_type, drain_mtrl, park_name, park_ownership,
				    length_met, footpath, manhole, median, transforme, rmu, electric_p,
				    strt_slr_l, hp_well, gov_office, edu_instit, bank_atm, hospital, stadium,
				    park, reli_place, graveyard, transport, water_bodies
				)
				SELECT
				    ln.road_id, ln.road_name, ln.ward_no,
				    ln.ward_name, ln.zone_no, ln.zone_name, ln.category, ln.condition, ln.yoc, ln.major_land,
				    ln.ownership, ln.own_class, ln.material, ln.material_c, ln.cus, ln.row_meter, ln.row_apr,
				    ln.carriage_w, ln.drain, ln,drain_type, ln.drain_mtrl, ln.park_name, ln.park_ownership,
				    ln.length_met, ln.footpath, ln.manhole, ln.median, ln.transforme, ln.rmu, ln.electric_p,
				    ln.strt_slr_l, ln.hp_well, ln.gov_office, ln.edu_instit, ln.bank_atm, ln.hospital, ln.stadium,
				    ln.park, ln.reli_place, ln.graveyard, ln.transport, ln.water_bodies,
				    ST_SetSRID(ST_GeomFromText(:geom), 4326)
				  FROM public.lucknow_road_net ln
				  WHERE ln.road_id = :road_id
				  AND NOT EXISTS (
				      SELECT 1 FROM public.lucknow_road_net_updated u
				      WHERE u.road_id = ln.road_id
				  );
				""";

		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("road_id", roadId);
		params.addValue("geom", geomWkt);

		nameparametertemplate.update(sql, params);
	}

	public int updateRoadWithGeometry(LucknowRoadNetUpdatedModal r) {

		String sql = """
				    UPDATE public.lucknow_road_net_updated
				    SET
				        geom = ST_SetSRID(ST_GeomFromText(:geom), 4326),

				        road_name   = :road_name,
				        ownership   = :ownership,
				        own_class   = :own_class,
				        category    = :category,
				        condition   = :condition,
				        material    = :material,
				        material_c  = :material_c,
				        yoc         = :yoc,
				        cus         = :cus,
				        row_meter   = :row_meter,
				        row_apr     = :row_apr,
				        carriage_w  = :carriage_w,
				        drain_type  = :drain_type,
				        drain_mtrl  = :drain_mtrl,
				        drain_sides = :drain_sides

				    WHERE road_id = :road_id
				""";

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("road_id", r.getRoad_id())
				.addValue("geom", r.getGeom())
				.addValue("road_name", r.getRoad_name())
				.addValue("ownership", r.getOwnership())
				.addValue("own_class", r.getOwn_class())
				.addValue("category", r.getCategory())
				.addValue("condition", r.getCondition())
				.addValue("material", r.getMaterial())
				.addValue("material_c", r.getMaterial_c())
				.addValue("yoc", r.getYoc())
				.addValue("cus", r.getCus())
				.addValue("row_meter", r.getRow_meter())
				.addValue("row_apr", r.getRow_apr())
				.addValue("carriage_w", r.getCarriage_w())
				.addValue("drain_type", r.getDrain_type())
				.addValue("drain_mtrl", r.getDrain_mtrl());
		//.addValue("drain_sides", r.getDrain_sides());

		int updated = nameparametertemplate.update(sql, params);

		if (updated == 0) {
			throw new RuntimeException("Road not found: " + r.getRoad_id());
		}

		return updated;
	}

	//  Road update
	public Map<String, Object> findRoadByPoint(double lat, double lng) {

	    String baseSql = """
	        SELECT
	            '%s' AS source,
	            road_id, road_name, ward_no, ward_name,
	            zone_no, zone_name, category, condition, yoc, major_land,
	            ownership, own_class, material, material_c, cus, row_meter,
	            row_apr, carriage_w, drain, drain_type, drain_mtrl,
	            length_met, footpath, manhole, median, transforme,
	            rmu, electric_p, strt_slr_l, hp_well, gov_office,
	            edu_instit, bank_atm, hospital, stadium, park,
	            reli_place, graveyard, transport,
	            ST_AsGeoJSON(geom) AS geom,
	            ST_Distance(
	                geom::geography,
	                ST_SetSRID(ST_Point(:lng, :lat), 4326)::geography
	            ) AS dist
	        FROM %s
	        WHERE ST_DWithin(
	            geom::geography,
	            ST_SetSRID(ST_Point(:lng, :lat), 4326)::geography,
	            10
	        )
	        ORDER BY dist
	        LIMIT 1
	        """;

	    Map<String, Object> nearestRoad = null;
	    double minDist = Double.MAX_VALUE;

	    MapSqlParameterSource params = new MapSqlParameterSource()
	            .addValue("lat", lat)
	            .addValue("lng", lng);

	    for (RoadNetworkTable table : RoadNetworkTable.values()) {

	        String sql = String.format(baseSql, table.name(), table.fqName());

	        try {
	            Map<String, Object> road =
	                    nameparametertemplate.queryForMap(sql, params);

	            double dist = ((Number) road.get("dist")).doubleValue();

	            if (dist < minDist) {
	                minDist = dist;
	                nearestRoad = road;
	            }

	        } catch (EmptyResultDataAccessException ignored) {
	            // No road in this table near the point
	        }
	    }

	    return nearestRoad == null ? Collections.emptyMap() : nearestRoad;
	}

	/*public Optional<Map<String, Object>> findRoadByRoadId(
	        String roadId,
	        RoadNetworkTable roadTable
	) {
	    String sql = String.format("""
	        SELECT
	            road_id, road_name, ward_no,
	            ward_name, zone_no, zone_name, category, condition, yoc, major_land,
	            ownership, own_class, material, material_c, cus, row_meter, row_apr,
	            carriage_w, drain, drain_type, drain_mtrl,
	            length_met, footpath, manhole, median, transforme, rmu, electric_p,
	            strt_slr_l, hp_well, gov_office, edu_instit, bank_atm, hospital, stadium,
	            park, reli_place, graveyard, transport,
	            ST_AsText(geom) AS geom
	        FROM %s
	        WHERE road_id = :road_id
	        LIMIT 1
	        """, roadTable.fqName());

	    MapSqlParameterSource params = new MapSqlParameterSource()
	            .addValue("road_id", roadId);

	    try {
	        return Optional.of(
	            nameparametertemplate.queryForMap(sql, params)
	        );
	    } catch (EmptyResultDataAccessException ex) {
	        return Optional.empty();
	    }
	}*/


	/*
	 * public Map<String, Object> findRoadByRoadId( String roadId, RoadNetworkTable
	 * roadTable ) {
	 * 
	 * String sql = String.format(""" SELECT road_id, road_name, ward_no, ward_name,
	 * zone_no, zone_name, category, condition, yoc, major_land, ownership,
	 * own_class, material, material_c, cus, row_meter, row_apr, carriage_w, drain,
	 * drain_type, drain_mtrl, length_met, footpath, manhole, median, transforme,
	 * rmu, electric_p, strt_slr_l, hp_well, gov_office, edu_instit, bank_atm,
	 * hospital, stadium, park, reli_place, graveyard, transport, ST_AsText(geom) AS
	 * geom FROM %s WHERE road_id = :road_id LIMIT 1 """, roadTable.fqName());
	 * 
	 * MapSqlParameterSource params = new MapSqlParameterSource()
	 * .addValue("road_id", roadId);
	 * 
	 * return nameparametertemplate.queryForMap(sql, params); }
	 */

	
	 /*public Map<String, Object> findRoadByPoint( double lat, double lng,
	 RoadNetworkTable roadTable ) {
	 String sql = String.format(""" 
	 		SELECT road_id, road_name, ward_no, ward_name,
	             zone_no, zone_name, category, condition, yoc, major_land, ownership,
	            own_class, material, material_c, cus, row_meter, row_apr, carriage_w, drain,
	            drain_type, drain_mtrl, length_met, footpath, manhole, median, transforme,
	            rmu, electric_p, strt_slr_l, hp_well, gov_office, edu_instit, bank_atm,
	            hospital, stadium, park, reli_place, graveyard, transport, ST_AsText(geom) AS
	            geom FROM %s WHERE ST_DWithin( geom, ST_SetSRID(ST_Point(:lng, :lat), 4326),
	            0.00005 ) LIMIT 1 """, roadTable.fqName());
	 MapSqlParameterSource params = new MapSqlParameterSource() .addValue("lat",
	 lat) .addValue("lng", lng);
	 return nameparametertemplate.queryForMap(sql, params); 
	 }*/
	 
	/*public Map<String, Object> findRoadByPoint(
	        double lat,
	        double lng,
	        RoadNetworkTable roadTable
	) {

	    String sql = String.format("""
	        SELECT
	            road_id, road_name, ward_no, ward_name,
	            zone_no, zone_name, category, condition, yoc, major_land, ownership,
	            own_class, material, material_c, cus, row_meter, row_apr, carriage_w,
	            drain, drain_type, drain_mtrl, length_met, footpath, manhole, median,
	            transforme, rmu, electric_p, strt_slr_l, hp_well, gov_office,
	            edu_instit, bank_atm, hospital, stadium, park, reli_place,
	            graveyard, transport,
	            ST_AsGeoJSON(geom) AS geom
	        FROM %s
	        WHERE ST_DWithin(
	            geom::geography,
	            ST_SetSRID(ST_Point(:lng, :lat), 4326)::geography,
	            10   -- radius in METERS
	        )
	        ORDER BY ST_Distance(
	            geom::geography,
	            ST_SetSRID(ST_Point(:lng, :lat), 4326)::geography
	        )
	        LIMIT 1
	        """, roadTable.fqName());

	    MapSqlParameterSource params = new MapSqlParameterSource()
	            .addValue("lat", lat)
	            .addValue("lng", lng);

	    return nameparametertemplate.queryForMap(sql, params);
	}*/

	/*
	 * public Map<String, Object> findRoadByPoint(double lat, double lng) { String
	 * sql = """ SELECT road_id, road_name, ward_no, ward_name, zone_no, zone_name,
	 * category, condition, yoc, major_land, ownership, own_class, material,
	 * material_c, cus, row_meter, row_apr, carriage_w, drain, drain_type,
	 * drain_mtrl, length_met, footpath, manhole, median, transforme, rmu,
	 * electric_p, strt_slr_l, hp_well, gov_office, edu_instit, bank_atm, hospital,
	 * stadium, park, reli_place, graveyard, transport, ST_AsText(geom) AS geom FROM
	 * lucknow_road_net WHERE ST_DWithin( ST_SetSRID(geom, 4326),
	 * ST_SetSRID(ST_Point(:lng, :lat), 4326), 0.00005 ) LIMIT 1 """;
	 * 
	 * Map<String, Object> params = Map.of( "lat", lat, "lng", lng );
	 * 
	 * //return nameparametertemplate.queryForMap(sql, params); List<Map<String,
	 * Object>> results = nameparametertemplate.queryForList(sql, params);
	 * 
	 * if (results.isEmpty()) { return null; // or Optional.empty() }
	 * 
	 * return results.get(0);
	 * 
	 * }
	 */

	// save Update Road
	public int saveUpdatedRoad(RoadUpdateModal model) {
	    Map<String, Object> columnMap = model.getColumnValues();
	    if (columnMap == null || columnMap.isEmpty()) {
	        throw new IllegalArgumentException("No data to insert/update");
	    }
	    columnMap.values().removeIf(Objects::isNull);
	    String columns = String.join(", ", columnMap.keySet()) + ", geom";
	    String values = columnMap.keySet().stream()
	        .map(k -> ":" + k)
	        .collect(Collectors.joining(", "))
	        + ", ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326)";
	    String sql = String.format(
	        "INSERT INTO %s (%s) VALUES (%s)",
	        model.getTableName(),
	        columns,
	        values
	    );
	    MapSqlParameterSource params = new MapSqlParameterSource();
	    columnMap.forEach(params::addValue);
	    params.addValue("geom", model.getGeom());
	    return nameparametertemplate.update(sql, params);
	}

	/*public int saveUpdatedRoad(RoadUpdateModal model) {
	    Map<String, Object> columnMap = model.getColumnValues();
	    if (columnMap == null || columnMap.isEmpty()) {
	        throw new IllegalArgumentException("No data to insert/update");
	    }
	    String columns = String.join(", ", columnMap.keySet()) + ", geom";
	    String values = columnMap.keySet().stream()
	        .map(k -> ":" + k)
	        .collect(Collectors.joining(", "))
	        + ", ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326)";
	    String sql = String.format(
	        "INSERT INTO %s (%s) VALUES (%s)",
	        model.getTableName(),
	        columns,
	        values
	    );
	    MapSqlParameterSource params = new MapSqlParameterSource();
	    columnMap.forEach(params::addValue);
	    params.addValue("geom", model.getGeom());
	    return nameparametertemplate.update(sql, params);
	}*/
	/*public int saveUpdatedRoad(RoadUpdateModal model) {
	    Map<String, Object> columnMap = model.getColumnValues();
	    String columns = String.join(", ", columnMap.keySet()) + ", geom";
	    String values = columnMap.keySet().stream()
	        .map(k -> ":" + k)
	        .collect(Collectors.joining(", "))
	        + ", ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326)";

	    String sql = String.format(
	        "INSERT INTO %s (%s) VALUES (%s)",
	        model.getTableName(),
	        columns,
	        values
	    );
	    MapSqlParameterSource params = new MapSqlParameterSource();
	    columnMap.forEach(params::addValue);
	    params.addValue("geom", model.getGeom());
	    return nameparametertemplate.update(sql, params);
	}*/

	/*
	 * public int saveUpdatedRoad(LucknowRoadNetUpdatedModal model) {
	 * 
	 * String sql = """ INSERT INTO lucknow_road_net_updated ( road_id, road_name,
	 * ward_no, ward_name, zone_no, zone_name, category, condition, yoc, major_land,
	 * ownership, own_class, material, material_c, cus, row_meter, row_apr,
	 * carriage_w, drain, drain_type, drain_mtrl, length_met, geom ) VALUES (
	 * :road_id, :road_name, :ward_no, :ward_name, :zone_no, :zone_name, :category,
	 * :condition, :yoc, :major_land, :ownership, :own_class, :material,
	 * :material_c, :cus, :row_meter, :row_apr, :carriage_w, :drain, :drain_type,
	 * :drain_mtrl, :length_met, ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326) );
	 * 
	 * """;
	 * 
	 * BeanPropertySqlParameterSource params = new
	 * BeanPropertySqlParameterSource(model);
	 * 
	 * return jdbcTemplate.update(sql, params); }
	 */
	/*
	 * public int saveUpdatedRoad(LucknowRoadNetUpdatedModal model) {
	 * 
	 * String sql = """ INSERT INTO public.lucknow_road_net_updated( road_id,
	 * zone_no, zone_name, ward_no, ward_name, ownership, own_class, road_name,
	 * category, condition, material, material_c, yoc, cus, row_meter, row_apr,
	 * rowcls, carriage_w, length_met, length_km, start_lat, start_long, end_lat,
	 * end_long, gis_id, major_land, footpath, manhole, median, drain, drain_type,
	 * drain_mtrl, transforme, rmu, electric_p, strt_slr_l, hp_well, gov_office,
	 * edu_instit, bank_atm, hospital, stadium, park, reli_place, graveyard,
	 * transport, water_body, remark, gis_id_1, geom, cus_class) VALUES ( :road_id,
	 * :zone_no, :zone_name, :ward_no, :ward_name, :ownership, :own_class,
	 * :road_name, :category, :condition, :material, :material_c, :yoc, :cus,
	 * :row_meter, :row_apr, :rowcls, :carriage_w, :length_met, :length_km,
	 * :start_lat, :start_long, :end_lat, :end_long, :gis_id, :major_land,
	 * :footpath, :manhole, :median, :drain, :drain_type, :drain_mtrl, :transforme,
	 * :rmu, :electric_p, :strt_slr_l, :hp_well, :gov_office, :edu_instit,
	 * :bank_atm, :hospital, :stadium, :park, :reli_place, :graveyard, :transport,
	 * :water_body, :remark, :gis_id_1, ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326),
	 * :cus_class ); """; System.out.println("row_meter = " + model.getRow_meter());
	 * System.out.println("type = " + model.getRow_meter().getClass());
	 * System.out.println("GEOM JSON = " + model.getGeom());
	 * 
	 * MapSqlParameterSource params = new MapSqlParameterSource()
	 * .addValue("road_id", model.getRoad_id()) .addValue("zone_no",
	 * model.getZone_no()) .addValue("zone_name", model.getZone_name())
	 * .addValue("ward_no", model.getWard_no()) .addValue("ward_name",
	 * model.getWard_name()) .addValue("ownership", model.getOwnership())
	 * .addValue("own_class", model.getOwn_class()) .addValue("road_name",
	 * model.getRoad_name()) .addValue("category", model.getCategory())
	 * .addValue("condition", model.getCondition()) .addValue("material",
	 * model.getMaterial()) .addValue("material_c", model.getMaterial_c())
	 * .addValue("yoc", model.getYoc()) .addValue("cus", model.getCus())
	 * .addValue("row_meter", model.getRow_meter()) // ✅ Double .addValue("row_apr",
	 * model.getRow_apr()) .addValue("rowcls", model.getRowcls())
	 * .addValue("carriage_w", model.getCarriage_w()) .addValue("length_met",
	 * model.getLength_met()) .addValue("length_km", model.getLength_km())
	 * .addValue("start_lat", model.getStart_lat()) .addValue("start_long",
	 * model.getStart_long()) .addValue("end_lat", model.getEnd_lat())
	 * .addValue("end_long", model.getEnd_long()) .addValue("gis_id",
	 * model.getGis_id()) .addValue("major_land", model.getMajor_land())
	 * .addValue("footpath", model.getFootpath()) .addValue("manhole",
	 * model.getManhole()) .addValue("median", model.getMedian()) .addValue("drain",
	 * model.getDrain()) .addValue("drain_type", model.getDrain_type())
	 * .addValue("drain_mtrl", model.getDrain_mtrl()) .addValue("transforme",
	 * model.getTransforme()) .addValue("rmu", model.getRmu())
	 * .addValue("electric_p", model.getElectric_p()) .addValue("strt_slr_l",
	 * model.getStrt_slr_l()) .addValue("hp_well", model.getHp_well())
	 * .addValue("gov_office", model.getGov_office()) .addValue("edu_instit",
	 * model.getEdu_instit()) .addValue("bank_atm", model.getBank_atm())
	 * .addValue("hospital", model.getHospital()) .addValue("stadium",
	 * model.getStadium()) .addValue("park", model.getPark())
	 * .addValue("reli_place", model.getReli_place()) .addValue("graveyard",
	 * model.getGraveyard()) .addValue("transport", model.getTransport())
	 * .addValue("water_body", model.getWater_body()) .addValue("remark",
	 * model.getRemark()) .addValue("gis_id_1", model.getGis_id_1())
	 * .addValue("geom", model.getGeom()) .addValue("cus_class",
	 * model.getCus_class());
	 * 
	 * return nameparametertemplate.update(sql, params); }
	 */
		/*
		 * MapSqlParameterSource params = new MapSqlParameterSource();
		 * 
		 * params.addValue("road_id", model.getRoad_id()); params.addValue("road_name",
		 * model.getRoad_name()); params.addValue("ward_no", model.getWard_no());
		 * params.addValue("ward_name", model.getWard_name());
		 * params.addValue("zone_no", model.getZone_no()); params.addValue("zone_name",
		 * model.getZone_name()); params.addValue("category", model.getCategory());
		 * params.addValue("condition", model.getCondition()); params.addValue("yoc",
		 * model.getYoc()); params.addValue("major_land", model.getMajor_land());
		 * params.addValue("ownership", model.getOwnership());
		 * params.addValue("own_class", model.getOwn_class());
		 * params.addValue("material", model.getMaterial());
		 * params.addValue("material_c", model.getMaterial_c()); params.addValue("cus",
		 * model.getCus()); params.addValue("row_meter", model.getRow_meter());
		 * params.addValue("row_apr", model.getRow_apr()); params.addValue("carriage_w",
		 * model.getCarriage_w()); params.addValue("drain", model.getDrain());
		 * params.addValue("drain_type", model.getDrain_type());
		 * params.addValue("drain_mtrl", model.getDrain_mtrl());
		 * params.addValue("length_met", model.getLength_met());
		 * 
		 * params.addValue("geom", model.getGeom(), java.sql.Types.VARCHAR);
		 * 
		 * return nameparametertemplate.update(sql, params);
		 
	}*/


	// measured length
	public Map<String, Object> getRoadLengthByGeom(
			String username, String password,
			String zone_name, String ward_no,
			boolean yoc15, boolean yoc5,
			String geomGeoJSON
			) {

		String nagarnigam = getUserNigam(username, password);
		if (nagarnigam == null) {
			throw new RuntimeException("Invalid user or Nagar Nigam not found");
		}

		String roadTable = roadTableMap.get(nagarnigam);
		if (roadTable == null) {
			throw new RuntimeException("No road table mapped for Nagar Nigam: " + nagarnigam);
		}

		String sql = """
				SELECT length_met
				FROM %s
				WHERE ST_DWithin(
				    geom::geography,
				    ST_GeomFromGeoJSON(:geom)::geography,
				    1.0 
				)
				LIMIT 1;
				""".formatted(roadTable);

		Map<String, Object> params = Map.of(
				"geom", geomGeoJSON
				);

		Double length = nameparametertemplate.queryForObject(sql, params, Double.class);

		return Map.of("length_met", length);
	}




}



