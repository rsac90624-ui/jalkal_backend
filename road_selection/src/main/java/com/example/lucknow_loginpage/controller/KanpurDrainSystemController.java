package com.example.lucknow_loginpage.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.lucknow_loginpage.model.KanpurDrainModal;
import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.service.KanpurDrainSystemService;

@RestController
@RequestMapping("/api/drain")
@CrossOrigin(origins = "*")
public class KanpurDrainSystemController {
	
	@Autowired
	private KanpurDrainSystemService service;
	
	// zone name
		@GetMapping("/zonename")
		public List<?> getZones() {
			return service.getZones();
		}
		
		//ward no
		@GetMapping("/wardno")
		public List<?> getWards(@RequestParam String zone_name) {
			return service.getWards(zone_name);
		}
		
		//mapping condition 
		//drain lines
		@GetMapping("/drainlines")
		public List<Map<String, Object>> getDrains(
				String zone_name,
				String ward_no) {
			return service.getDrains(zone_name,ward_no);
		}

		//reshape
		 @PostMapping("/reshape")
		    public ResponseEntity<?> reshapeDrain(
		            @RequestBody KanpurDrainModal modal) {

			 service.reshapeDrain(
		        		modal.getGid(),
		        		modal.getGeom()
		        );

		        return ResponseEntity.ok("Drain reshaped successfully");
		    }
		 
		// save_update
			@PostMapping("/savedrain")
			public ResponseEntity<String> saveDrain(
					@RequestBody KanpurDrainUpdatedModal model) {
				return ResponseEntity.ok(service.saveDrain(model));
			}

}
