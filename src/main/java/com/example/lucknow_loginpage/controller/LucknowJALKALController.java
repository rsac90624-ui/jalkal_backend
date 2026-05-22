package com.example.lucknow_loginpage.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.lucknow_loginpage.service.LucknowJALKALService;

@RestController
@RequestMapping("/api/jalkal")
@CrossOrigin(origins = "*")
public class LucknowJALKALController {
	@Autowired
	LucknowJALKALService service;
	

	
	@Autowired
	private JdbcTemplate jdbctemplate;
	
	// login credential
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body) {

	    Map<String, Object> user =
	            service.login(body.get("username"), body.get("password"));

	    if (user != null) {
	        return ResponseEntity.ok(user);
	    }

	    return ResponseEntity.status(401).body("INVALID_CREDENTIALS");
	}


			
			//ward no
			@GetMapping("/zoneno")
			public List<?> getZoneNos() {
				return service.getZoneNos();
			}
			
			//ward no
			@GetMapping("/wardno")
			public List<?> getWardNos(@RequestParam String zone_no) {
				return service.getWardNos(zone_no);
			}
			//ward name
			@GetMapping("/wardname")
			public List<?> getWardNames(@RequestParam("zone_no") String zone_no) {
				return service.getWardNames(zone_no);
			}
			
			@GetMapping("/mohallaname")
			public List<?> getMohallaNames(@RequestParam String ward_name) {
				return service.getMohallaNames(ward_name);
			}
			

			
			@GetMapping("/ward-geometry")
			public ResponseEntity<?> getWardGeometry(@RequestParam String zone_no, @RequestParam String ward_no) {
			    try {
			        // Assuming fetchWardGeometry is the service method calling the database
			        Map<String, Object> result = service.getWardGeometry(zone_no, ward_no);
			        
			        // If the result is empty, return a 404 response
			        if (result == null || result.isEmpty()) {
			            return ResponseEntity.status(HttpStatus.NOT_FOUND)
			                .body("No geometry found for the provided zone_no: " + zone_no + " and ward_no: " + ward_no);
			        }
			        return ResponseEntity.ok(result);
			    } catch (EmptyResultDataAccessException e) {
			        // Catch case when no data is found
			        return ResponseEntity.status(HttpStatus.NOT_FOUND)
			                .body("No data found for zone_no: " + zone_no + " and ward_no: " + ward_no);
			    }
			}
			

			
			
			@GetMapping("/assets")
			public List<Map<String, Object>> getAssets(
			@RequestParam String zone_no,@RequestParam String ward_no) {
			String sql =
			        "SELECT *, latitude, longitude " +
			        "FROM public.lucknow_tubewell_jalkal_updated " +
			        "WHERE zone_no = ? " +
			        "AND ward_no = ?";

			return jdbctemplate.queryForList(sql, zone_no, ward_no);
			}
			
			@GetMapping("/assets_cwr")
			public List<Map<String, Object>> getAssetsCwr(@RequestParam String zone_no,@RequestParam String ward_no) {

				String sql =
				        "SELECT *, latitude, longitude " +
				        "FROM public.lucknow_cwr_jalkal_updated " +
				        "WHERE zone_no = ? " +
				        "AND ward_no = ?";

			return jdbctemplate.queryForList(sql, zone_no, ward_no);
			}
			
			@GetMapping("/assets_oht")
			public List<Map<String, Object>> getAssetsOht(
			@RequestParam String zone_no,
			@RequestParam String ward_no) {
			String sql =
			        "SELECT * , latitude, longitude " +
			        "FROM public.lucknow_oht_jalkal_updated " +
			        "WHERE zone_no = ? " +
			        "AND ward_no = ?";

			return jdbctemplate.queryForList(sql, zone_no, ward_no);
			}


			
// save - forms 
			    @PostMapping(
			    	    value = "/save_tubewell",
			    	    consumes = "multipart/form-data"
			    	)
			    	public ResponseEntity<?> saveTubewell(
			    	        @RequestParam MultiValueMap<String, String> data,
			    	        @RequestParam(value = "images", required = false) List<MultipartFile> images,
			    	        @RequestParam(value = "strata_chart", required = false) MultipartFile strataChart,
			    	        @RequestHeader("username") String username) throws Exception {

			    	    // Convert MultiValueMap to Map<String, String>
			    	    Map<String, String> dataMap = new HashMap<>();
			    	    data.forEach((key, value) -> {
			    	        // Assuming you want to use the first value if there are multiple values for the same key
			    	        dataMap.put(key, value.get(0));
			    	    });

			    	    int rows = service.saveTubewell(dataMap, images, strataChart, username);

			    	    if (rows > 0) {
			    	        return ResponseEntity.ok("Tubewell data saved successfully");
			    	    }

			    	    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			    	            .body("Failed to save Tubewell data");
			    	}
			    
			    // update tubewell 
			    
			    @PostMapping(
			            value = "/update_tubewell",
			            consumes = "multipart/form-data"
			    )
			    public ResponseEntity<?> updateTubewell(
			            @RequestParam MultiValueMap<String, String> data,
			            @RequestHeader("username") String username) throws Exception {

			        Map<String, String> dataMap = new HashMap<>();

			        data.forEach((key, value) -> {
			            if (value != null && !value.isEmpty()) {
			                dataMap.put(key, value.get(0));
			            }
			        });

			        if (!dataMap.containsKey("id") || dataMap.get("id") == null || dataMap.get("id").isBlank()) {
			            return ResponseEntity.badRequest().body("Tubewell id is required for update");
			        }

			        int rows = service.updateTubewell(dataMap, username);

			        if (rows > 0) {
			            return ResponseEntity.ok("Tubewell data updated successfully");
			        }

			        return ResponseEntity.status(HttpStatus.NOT_FOUND)
			                .body("Tubewell record not found");
			    }
			   
				@PostMapping(
					    value = "/save_oht",
					    consumes = "multipart/form-data"
					)
					public ResponseEntity<?> saveOHT(
					        @RequestParam MultiValueMap<String, String> data,
					        @RequestParam(value = "images", required = false) List<MultipartFile> images,
					        @RequestHeader("username") String username) throws Exception {

					    // Convert MultiValueMap to Map<String, String>
					    Map<String, String> dataMap = new HashMap<>();
					    data.forEach((key, value) -> {
					        // Assuming you want to use the first value if there are multiple values for the same key
					        dataMap.put(key, value.get(0));
					    });

					    // Now call the service method with the correct parameter type
					    int rows = service.saveOHT(dataMap, images, username);

					    if (rows > 0) {
					        return ResponseEntity.ok("OHT data saved successfully");
					    }

					    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					            .body("Failed to save OHT data");
					}
				
				@PostMapping("/save_cwr")
				public ResponseEntity<?> saveCWR(
				    @RequestParam MultiValueMap<String, String> data,
				    @RequestParam(required = false) List<MultipartFile> images,
				    @RequestHeader("username") String username) throws IOException {

				    int id = service.saveCWR(data.toSingleValueMap(), images, username);
				    return ResponseEntity.ok("CWR saved with id " + id);
				}
}
