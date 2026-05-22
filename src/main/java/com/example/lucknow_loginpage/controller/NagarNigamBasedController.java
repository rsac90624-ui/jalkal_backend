package com.example.lucknow_loginpage.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.lucknow_loginpage.model.DynamicRoadRequest;
import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.ReshapeRoadRequest;
import com.example.lucknow_loginpage.model.RoadUpdateModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;
import com.example.lucknow_loginpage.service.NagarNigamBasedService;

@RestController
@RequestMapping("/api/road")
@CrossOrigin(origins = "*")
public class NagarNigamBasedController {

	@Autowired
	private NagarNigamBasedService service;

	@GetMapping("/list")
	public List<NagarNigamModal> getAllNigams() {
		return service.getAllNigams();
	}


	@GetMapping("/users")
	public List<UserCredentialModal> getAllUsers() {
		return service.getAllUsers();
	}

	// login

	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body) {

		String username = body.get("username");
		String password = body.get("password");

		boolean result = service.login(username, password);

		if (result)
			return ResponseEntity.ok("LOGIN_SUCCESS");
		else
			return ResponseEntity.status(401).body("INVALID_CREDENTIALS");
	}

	// sing up

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody UserCredentialModal user) {

		if (service.usernameExists(user.getUsername())) {
			return ResponseEntity.status(409).body("Username already exists");
		}

		if (service.nagarnigamExists(user.getNagarnigam())) {
			return ResponseEntity.status(409).body("Nagar Nigam already registered");
		}

		service.saveUser(user);
		return ResponseEntity.ok("REGISTERED_SUCCESSFULLY");
	}

	// forgot password

	/*
	 * @PostMapping("/forgotpassword") public ResponseEntity<String>
	 * resetPassword(@RequestParam String username,
	 * 
	 * @RequestParam String newPassword) { try { int rows =
	 * service.updatePassword(username, newPassword);
	 * 
	 * if (rows > 0) { return ResponseEntity.ok("Password updated successfully."); }
	 * else { return ResponseEntity.status(HttpStatus.NOT_FOUND)
	 * .body("User not found."); }
	 * 
	 * } catch (Exception e) { return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	 * .body("Error: " + e.getMessage()); } }
	 */

	@PostMapping("/forgotpassword")
	public ResponseEntity<String> forgotPassword(@RequestParam String email) {

		try {
			String tempPassword = UUID.randomUUID().toString().substring(0, 8);

			int rows = service.updatePassword(email, tempPassword);

			if (rows > 0) {
				return ResponseEntity.ok("Your temporary password is: " + tempPassword);
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body("Email not found.");
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Error: " + e.getMessage());
		}
	}



	@PostMapping("/users")
	public int saveUser(@RequestBody UserCredentialModal user) {
		return service.saveUser(user);
	}

	// zone name

	@GetMapping("/zonename")
	public List<?> getZones(@RequestParam String username, @RequestParam String password) {
		return service.getZones(username, password);
	}


	//ward no

	@GetMapping("/wardno")
	public List<?> getWards(@RequestParam String username, @RequestParam String password,
			@RequestParam String zone_name) {
		return service.getWards(username,password,zone_name);
	}


	//mapping condition 
	// Ward + Road mapping
	@GetMapping("/wardboundary")
	public Map<String, Object> getCombinedRoadsAndBoundary(
			String username,
			String password,
			String zone_name,
			String ward_no,
			boolean yoc15,
			boolean yoc5) {
		return service.getCombinedRoadsAndBoundary(username,password,zone_name,ward_no,yoc15,yoc5);
	}

	@GetMapping("/searchbyroad")
	public List<?> getRoadNames(
			String username,
			String password,
			String zone_name,
			String ward_no,
			boolean yoc15,
			boolean yoc5) {
		return service.getRoadNames(username,password,zone_name,ward_no,yoc15,yoc5);
	}

	//  Highlight the road
	@GetMapping("/highlightingroad")
	public Map<String, Object> getHighlightedRoad(
			String username,
			String password,
			String zone_name,
			String ward_no,
			String road_name,
			boolean yoc15,
			boolean yoc5) {
		return service.getHighlightedRoad(username,password,zone_name,ward_no,road_name,yoc15,yoc5);
	}

	//lists of road
	@GetMapping("/details")
	public Map<String, Object> getRoadsForMap(
			@RequestParam String username,
			@RequestParam String password,
			@RequestParam String zone_name,
			@RequestParam String ward_no,
			@RequestParam boolean yoc15,
			@RequestParam boolean yoc5) {
		List<LucknowRoadNetModal> roads = service.getRoadsForMap(username, password, zone_name, ward_no, yoc15, yoc5 );

		Map<String, Object> response = new HashMap<>();
		response.put("roads", roads);
		response.put("count", roads.size());

		return response;
	}

	//Create Road
	
	@PostMapping("/createroad")
	public ResponseEntity<?> createRoad(
	        @RequestBody LucknowRoadNetUpdatedModal model) {

	    service.createNewRoad(model);
	    return ResponseEntity.ok(Map.of("status", "success"));
	}



	// save new road
	@PostMapping("/savenewroad")
	public String saveRoad(@RequestBody LucknowRoadNetUpdatedModal model) {
		int result = service.saveRoad(model);
		return result > 0 ? "Saved Successfully!" : "Failed to Save!";
	}

	// highlight selected reshape road
	@GetMapping("/highlightingexistroad")
	public Map<String, Object> getHighlightedExistRoad(
			String username,
			String password,
			String zone_name,
			String ward_no,
			String road_name,
			String road_id,
			boolean yoc15,
			boolean yoc5) {
		return service.getHighlightedExistRoad(username,password,zone_name,ward_no,road_name,road_id,yoc15,yoc5);
	}

	//Reshape Exist Road
	/*
	 * @PostMapping("/reshapeexistroad") public ResponseEntity<?>
	 * reshapeExistRoad(@RequestBody Map<String, Object> body) { return
	 * ResponseEntity.ok(service.addExistRoad(body)); }
	 */
	@PostMapping("/reshapeexistroad")
	public ResponseEntity<?> reshapeExistRoad(
	        @RequestBody LucknowRoadNetUpdatedModal req) {

	    service.reshapeRoad(req);
	    return ResponseEntity.ok(Map.of("status", "success"));
	}




	// save reshape exist road
	@PostMapping("/saveexistroad")
	public String saveExistRoad(@RequestBody LucknowRoadNetUpdatedModal model) {
		int result = service.saveExistRoad(model);
		return result > 0 ? "Saved Successfully!" : "Failed to Save!";
	}

	//  Road Update
   /*@GetMapping("/by_id")
	public ResponseEntity<?> getRoadById(
	    @RequestParam String road_id
	) {
	    return ResponseEntity.ok(
	        service.getRoadById(road_id)
	    );
	}*/
	
	 @GetMapping("/by_point") public ResponseEntity<?> getRoadByPoint(
	  @RequestParam double lat,
	  @RequestParam double lng) { 
	  Map<String, Object> road = service.getRoadByMapClick(lat, lng);
	  if (road == null || road.isEmpty()) { 
		  return ResponseEntity .status(HttpStatus.NOT_FOUND)
	  .body("No road found at this location"); 
		  }
	  return ResponseEntity.ok(road); 
	  }
	 
	/*
	 * @GetMapping("/by_id") public ResponseEntity<?> getRoadById(
	 * 
	 * @RequestParam String nagarnigam,
	 * 
	 * @RequestParam String road_id ) { return ResponseEntity.ok(
	 * service.getRoadById(nagarnigam, road_id) ); }
	 */
	/*
	 * public ResponseEntity<?> findRoadByPoint(
	 * 
	 * @RequestParam double lat,
	 * 
	 * @RequestParam double lng //,@RequestParam String city ) { try { return
	 * ResponseEntity.ok( service.findRoadByPoint(lat, lng) ); } catch
	 * (IllegalArgumentException ex) { return ResponseEntity .badRequest()
	 * .body(Map.of("error", ex.getMessage())); } }
	 */
	/*
	 * public ResponseEntity<?> getRoadByPoint(
	 * 
	 * @RequestParam double lat,
	 * 
	 * @RequestParam double lng) {
	 * 
	 * Map<String, Object> road = service.getRoadByMapClick(lat, lng);
	 * 
	 * if (road.isEmpty()) { return ResponseEntity.noContent().build(); // 204 }
	 * 
	 * return ResponseEntity.ok(road); }
	 */


	// save_update
	 @PostMapping(
			    value = "/saveuploadroad",
			    consumes = MediaType.APPLICATION_JSON_VALUE
			)
			public ResponseEntity<String> saveUpdatedRoad(
			        @RequestBody DynamicRoadRequest request) {

			    return ResponseEntity.ok(service.saveUpdatedRoad(request));
			}

	 /*@PostMapping(value = "/saveuploadroad", consumes = MediaType.APPLICATION_JSON_VALUE)
	 public ResponseEntity<String> saveUpdatedRoad(@RequestBody RoadUpdateModal model) {
	     return ResponseEntity.ok(service.saveUpdatedRoad(model));
	 }*/

	/*
	 * @PostMapping("/saveuploadroad") public ResponseEntity<String>
	 * saveUpdatedRoad(
	 * 
	 * @RequestBody LucknowRoadNetUpdatedModal model) {
	 * 
	 * return ResponseEntity.ok(service.saveUpdatedRoad(model)); }
	 */
	
	 /* @PostMapping( value = "/saveuploadroad", 
			  consumes = MediaType.APPLICATION_JSON_VALUE ) 
	  public ResponseEntity<String>saveUpdatedRoad(
	  @RequestBody RoadUpdateModal model) {
	  return ResponseEntity.ok(service.saveUpdatedRoad(model)); 
	  }*/
	  
	  /*
	  
	  @PostMapping("/saveuploadroad") public ResponseEntity<String>
	  saveUpdatedRoad(
	  
	  @RequestBody LucknowRoadNetUpdatedModal model) {
	  service.saveUpdatedRoad(model); return ResponseEntity.ok("Saved"); }*/
	 

	// measured length
	@GetMapping("/length")
	public Map<String, Object> getRoadLengthByGeom(@RequestParam String username, @RequestParam String password,@RequestParam String zone_name, @RequestParam String ward_no,
			@RequestParam boolean yoc15, @RequestParam boolean yoc5,
			@RequestParam String geomGeoJSON) {
		return service.getRoadLengthByGeom(username, password,
				zone_name, ward_no, yoc15, yoc5, geomGeoJSON);
	}

	@GetMapping("/user-nigam/{username}")
	public String getNigamForUser(@PathVariable String username,@PathVariable String password) {
		return service.getNigamByUsername(username,password);
	}


}
