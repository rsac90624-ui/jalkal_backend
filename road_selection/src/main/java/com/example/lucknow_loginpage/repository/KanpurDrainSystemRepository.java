package com.example.lucknow_loginpage.repository;

import java.util.ArrayList;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.lucknow_loginpage.model.KanpurDrainModal;
import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.repository.KanpurDrainSystemRepository;

@Repository
public class KanpurDrainSystemRepository {
	
	@Autowired
	private NamedParameterJdbcTemplate nameparametertemplate;
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
		
		// Zone Name

		public List<?> getZonesUsingModal() {

			String sql = "SELECT DISTINCT zone_name FROM kanpur_nn.kanpur_drain " 
					+ "  ORDER BY zone_name";

			ResultSetExtractor<List<KanpurDrainModal>> extractor = rs -> {
				List<KanpurDrainModal> list = new ArrayList<>();
				while (rs.next()) {
					KanpurDrainModal zone = new KanpurDrainModal();
					zone.setZone_name(rs.getString("zone_name"));
					//zone.setName(rs.getString("name"));
					list.add(zone);
				}
				return list;
			};

			return nameparametertemplate.query(sql, extractor);
		}
		
	// Ward No
		public List<KanpurDrainModal> getWardsUsingModal(String zone_name) {

		    String sql = """
		        SELECT DISTINCT ward_no
		        FROM kanpur_nn.kanpur_drain
		        WHERE zone_name = :zone_name
		        ORDER BY ward_no
		    """;

		    Map<String, Object> params = new HashMap<>();
		    params.put("zone_name", zone_name);

		    return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
		    	KanpurDrainModal ward = new KanpurDrainModal();
		        ward.setWard_no(rs.getString("ward_no"));
		        return ward;
		    });
		}
		
		// Drain mapping 
		public List<Map<String, Object>> getDrains(
		        String zone_name,
		        String ward_no) {

		    String sql =
		        "SELECT gid, ST_AsGeoJSON(geom) AS geom " +
		        "FROM kanpur_nn.kanpur_drain " +
		        "WHERE zone_name = :zone_name " +
		        "AND ward_no = :ward_no";

		    Map<String, Object> params = new HashMap<>();
		    params.put("zone_name", zone_name);
		    params.put("ward_no", ward_no);

		    return nameparametertemplate.queryForList(sql, params);
		}

		
         //reshape
	public void reshapeDrain(String gid, String geom) {
			String sql =
		            "UPDATE kanpur_nn.kanpur_drain " +
		            "SET geom = ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326) " +
		            "WHERE gid = :gid";

		        Map<String, Object> params = new HashMap<>();
		        params.put("gid", gid);
		        params.put("geom", geom);

		        nameparametertemplate.update(sql, params);
		    }
	
	// save Drain
	/*
	 * public String saveDrain(KanpurDrainUpdatedModal model) {
	 * 
	 * String sql = """ INSERT INTO kanpur_nn.kanpur_drain_updated ( gid, ward_no,
	 * ward_name, zone_no, zone_name, id, width, depth, material, condition,
	 * const_year, type, ownership, status, length, geom ) VALUES ( :gid, :ward_no,
	 * :ward_name, :zone_no, :zone_name, :id, :width, :depth, :material, :condition,
	 * :const_year, :type, :ownership, :status, :length,
	 * ST_SetSRID(ST_GeomFromGeoJSON(:geom), 4326) ) """;
	 * 
	 * BeanPropertySqlParameterSource params = new
	 * BeanPropertySqlParameterSource(model); System.out.println("GEOM JSON = " +
	 * model.getGeom()); //return nameparametertemplate.update(sql, params);
	 * nameparametertemplate.update(sql, new BeanPropertySqlParameterSource(model));
	 * return "SUCCESS"; }
	 */
	public int saveDrain(KanpurDrainUpdatedModal model) {
	    String sql = """
	        INSERT INTO kanpur_nn.kanpur_drain_updated (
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
	    System.out.println("GEOM JSON = " + model.getGeom());

	    return nameparametertemplate.update(
	        sql,
	        new BeanPropertySqlParameterSource(model)
	    );
	}
}
