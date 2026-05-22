package com.example.lucknow_loginpage.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.lucknow_loginpage.model.JalkalFormRequest;
import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.TubeWellLucknowJalkalUpdatedModal;
import com.example.lucknow_loginpage.service.LucknowJALKALService;

@RestController
@RequestMapping("/api/jalkal")
@CrossOrigin(origins = "*")
public class LucknowJALKALController {
	@Autowired
	LucknowJALKALService service;
	
	@Autowired
	private JdbcTemplate jdbctemplate;
	// zone name
			/*@GetMapping("/zonename")
			public List<?> getZoneNames() {
				return service.getZoneNames();
			}*/
			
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
			//ward no
			@GetMapping("/wardname")
			public List<?> getWardNames(@RequestParam String zone_no,String ward_no) {
				return service.getWardNames(zone_no,ward_no);
			}
			
			// Ward Boundary 
		    @GetMapping("/ward-geometry")
		    public Map<String, Object> getWardGeometry(
		            @RequestParam("zone_no") String zoneNo,
		            @RequestParam("ward_no") String wardNo) {
		        String sql = """
		            SELECT ST_AsGeoJSON(geom) AS geojson
		            FROM lucknow_ward_boundary
		            WHERE zone_no = ? AND ward_no = ?
		            LIMIT 1
		        """;
		        return jdbctemplate.queryForMap(sql, zoneNo, wardNo);
		    }
			
	/*@PostMapping("/save")
	public ResponseEntity<String> saveJalkal(
			@RequestBody TubeWellLucknowJalkalUpdatedModal model) {
		return ResponseEntity.ok(service.saveJalkal(model));
	}*/
			@PostMapping("/save_tubewell")
			public ResponseEntity<?> saveTubewell(
			        @RequestBody Map<String, Object> data) {

			    String result = service.saveTubewell(data);
			    return ResponseEntity.ok(result);
			}
			
			@PostMapping("/save_sewage")
			public ResponseEntity<?> saveSewage(
			        @RequestBody Map<String, Object> data) {

			    String result = service.saveSewage(data);
			    return ResponseEntity.ok(result);
			}
			
			@PostMapping("/save_oht")
			public ResponseEntity<?> saveOHT(
			        @RequestBody Map<String, Object> data) {

			    String result = service.saveOHT(data);
			    return ResponseEntity.ok(result);
			}
			@PostMapping("/save_cwr")
			public ResponseEntity<?> saveCWR(
			        @RequestBody Map<String, Object> data) {

			    String result = service.saveCWR(data);
			    return ResponseEntity.ok(result);
			}
}
