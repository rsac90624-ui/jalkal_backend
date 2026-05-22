package com.example.lucknow_loginpage.service;

import java.util.Collections;
import java.util.List;


import java.util.Map;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.lucknow_loginpage.model.DynamicRoadRequest;
import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.ReshapeRoadRequest;
import com.example.lucknow_loginpage.model.RoadNetworkTable;
import com.example.lucknow_loginpage.model.RoadUpdateModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;
import com.example.lucknow_loginpage.repository.NagarNigamBasedRepository;

@Service
public class NagarNigamBasedService {
	@Autowired
	private NagarNigamBasedRepository repository;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<NagarNigamModal> getAllNigams() {
		return repository.findByAll();
	}

	public List<UserCredentialModal> getAllUsers() {
		return repository.findByAllUser();
	}

	public boolean validateUser(String username, String password) {
		return repository.isValidUser(username, password);
	}

	// Sign up

	public boolean usernameExists(String username) {
		return repository.usernameExists(username);
	}

	public boolean nagarnigamExists(String nagarnigam) {
		return repository.nagarnigamExists(nagarnigam);
	}

	public int saveUser(UserCredentialModal user) {
		return repository.saveUser(user);
	}

	// forgot password

	public int updatePassword(String email, String newPassword) {
		return repository.updatePassword(email, newPassword);
	}

	// Zone Name

	public List<?> getZones(String username, String password) {
		return repository.getZonesUsingModal(username, password);
	}

	// Ward No

	public List<?> getWards(String username, String password, String zone_name) {
		return repository.getWardsUsingModal(username,password,zone_name);
	}

	public String getNigamByUsername(String username, String password) {
		return repository.getUserNigam(username,password);
	}



	// login

	public boolean login(String username, String password) {
		String sql = "SELECT COUNT(*) FROM users_from_up WHERE username=? AND password=?";
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username, password);
		System.out.println(sql);
		return count != null && count == 1;
	}

	public String register(String username, String password, String nagarnigam) {

		String sql1 = "SELECT COUNT(*) FROM users_from_up WHERE username=?";
		Integer count1 = jdbcTemplate.queryForObject(sql1, Integer.class, username);
		if (count1 != null && count1 > 0) return "USERNAME_ALREADY_EXISTS";

		String sql2 = "SELECT COUNT(*) FROM users_from_up WHERE nagarnigam=?";
		Integer count2 = jdbcTemplate.queryForObject(sql2, Integer.class, nagarnigam);
		if (count2 != null && count2 > 0) return "NAGARNIGAM_ALREADY_EXISTS";

		String sql3 = "INSERT INTO users_from_up(username,password,nagarnigam) VALUES(?,?,?)";
		jdbcTemplate.update(sql3, username, password, nagarnigam);

		return "SUCCESS";
	}

	// ward + road mapping
	public Map<String, Object> getCombinedRoadsAndBoundary(
			String username,
			String password,
			String zone_name,
			String ward_no,
			boolean yoc15,
			boolean yoc5){ 
		return repository.getCombinedRoadsAndBoundary(username,password,zone_name,ward_no,yoc15,yoc5); 
	}

	// Search by road
	public List<?> getRoadNames(String username, String password, String zone_name, String ward_no,
			boolean yoc15, boolean yoc5) {
		return repository.getRoadNames(username,password,zone_name,ward_no,yoc15,yoc5); 
	}

	// Highlighted Road 
	public Map<String, Object> getHighlightedRoad(String username, String password, String zone_name, String ward_no,
			String road_name, boolean yoc15, boolean yoc5) {
		return repository.getHighlightedRoad(username,password,zone_name,ward_no,road_name,yoc15,yoc5);
	}

	
	@Transactional
	public void createNewRoad(LucknowRoadNetUpdatedModal m) {
	    repository.insertRoad(m);
	}


	public int saveRoad(LucknowRoadNetUpdatedModal r) {
		return repository.saveRoad(r);
	}

	// Reshape Exist Road

	@Transactional
	public void reshapeRoad(LucknowRoadNetUpdatedModal r) {

	    repository.updateRoadWithGeometry(r);
	}


	private String buildWkt(List<List<Double>> coords) {
		StringBuilder sb = new StringBuilder("LINESTRING(");

		for (int i = 0; i < coords.size(); i++) {
			List<Double> c = coords.get(i);
			sb.append(c.get(0)).append(" ").append(c.get(1));
			if (i < coords.size() - 1) sb.append(", ");
		}

		sb.append(")");
		return sb.toString();
	}


	// save reshape exist road
	public int saveExistRoad(LucknowRoadNetUpdatedModal model) {
		return repository.saveExistRoad(model);
	}

	//highlighted exist reshape road
	public Map<String, Object> getHighlightedExistRoad(String username, String password, String zone_name,
			String ward_no, String road_name,String road_id, boolean yoc15, boolean yoc5) {
		return repository.getHighlightedExistRoad(username,password,zone_name,ward_no,road_name,road_id,yoc15,yoc5);
	}

	// Road Update
	/*public Map<String, Object> getRoadById(String roadId) {

	    for (RoadNetworkTable table : RoadNetworkTable.values()) {

	        Optional<Map<String, Object>> road =
	                repository.findRoadByRoadId(roadId, table);

	        if (road.isPresent()) {
	            return road.get();
	        }
	    }

	    throw new ResponseStatusException(
	        HttpStatus.NOT_FOUND,
	        "Road not found for road_id: " + roadId
	    );
	}*/

	/*
	 * public Map<String, Object> getRoadById( String nagarnigam, String roadId ) {
	 * RoadNetworkTable table = RoadNetworkTable.fromNagarNigam(nagarnigam); return
	 * repository.findRoadByRoadId(roadId, table); }
	 */
	/*
	 * public Map<String, Object> findRoadByPoint( double lat, double lng //,String
	 * city ) {
	 * 
	 * RoadNetworkTable roadTable = resolveRoadTable(city); return
	 * repository.findRoadByPoint(lat, lng, roadTable); }
	 * 
	 * private RoadNetworkTable resolveRoadTable(String city) {
	 * 
	 * return switch (city.toLowerCase()) { case "lucknow" ->
	 * RoadNetworkTable.LUCKNOW; case "kanpur" -> RoadNetworkTable.KANPUR; case
	 * "aligarh" -> RoadNetworkTable.ALIGARH; default -> throw new
	 * IllegalArgumentException( "Unsupported city: " + city ); }; }
	 */
	
	  public Map<String, Object> getRoadByMapClick(double lat, double lng) { 
		  return repository.findRoadByPoint(lat, lng); 
		  }
	 
	/*
	 * public Map<String, Object> getRoadByMapClick(double lat, double lng) {
	 * Map<String, Object> road = repository.findRoadByPoint(lat, lng);
	 * 
	 * if (road == null) { return Collections.emptyMap(); // or throw custom
	 * exception }
	 * 
	 * return road; }
	 */

	// save updated road
	  public String saveUpdatedRoad(DynamicRoadRequest request) {
		  if (request.getData() == null || request.getData().isEmpty()) {
			    throw new IllegalArgumentException("Request 'data' is missing or empty");
			}
		    RoadUpdateModal model = new RoadUpdateModal() {
		        @Override
		        public String getTableName() {
		            return request.getTableName();
		        }
		        @Override
		        public Map<String, Object> getColumnValues() {
		            return request.getData();   //  now valid
		        }
		        @Override
		        public String getGeom() {
		            return request.getGeom();
		        }
		    };
		    System.out.println("TABLE = " + request.getTableName());
		    System.out.println("DATA  = " + request.getData());
		    System.out.println("GEOM  = " + request.getGeom());
		    int rows = repository.saveUpdatedRoad(model);
		    return rows > 0
		            ? "Road Data Updated Successfully"
		            : "Road Data Failed To Update";
		}


	/*
	 * public String saveUpdatedRoad(LucknowRoadNetUpdatedModal model) { int rows =
	 * repository.saveUpdatedRoad(model); return rows > 0 ?
	 * "Road Updated Successfully" : "Update Failed"; }
	 */
	/*public String saveUpdatedRoad(RoadUpdateModal model) {
	    int rows = repository.saveUpdatedRoad(model);
	    return rows > 0
	            ? "Road Data Updated Successfully"
	            : "Road Data Failed To Update";
	}*/

	public Map<String, Object> getRoadLengthByGeom(String username, String password,
			String zone_name, String ward_no,
			boolean yoc15, boolean yoc5,
			String geomGeoJSON) {
		return repository.getRoadLengthByGeom(username,password,
				zone_name, ward_no,
				yoc15,  yoc5,
				geomGeoJSON);
	}

	public List<LucknowRoadNetModal> getRoadsForMap(String username, String password, String zone_name, String ward_no,
			boolean yoc15, boolean yoc5) {
		return repository.fetchRoads(username, password,zone_name,ward_no,yoc15,yoc5);
	}
}
