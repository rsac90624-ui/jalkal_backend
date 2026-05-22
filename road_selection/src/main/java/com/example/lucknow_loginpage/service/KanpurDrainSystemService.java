package com.example.lucknow_loginpage.service;

import java.util.List;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.LucknowRoadNetUpdatedModal;
import com.example.lucknow_loginpage.repository.KanpurDrainSystemRepository;

@Service
public class KanpurDrainSystemService {
	@Autowired
	private KanpurDrainSystemRepository repository;
	
	// Zone Name
		public List<?> getZones() {
			return repository.getZonesUsingModal();
		}
		
		// Ward No
		public List<?> getWards(String zone_name) {
			return repository.getWardsUsingModal(zone_name);
		}

		// drain mapping
		public List<Map<String, Object>> getDrains(String zone_name, String ward_no) {
		    return repository.getDrains(zone_name, ward_no);
		}

		public void reshapeDrain(String gid, String geom) {
			 repository.reshapeDrain(gid,geom);
		}
		
		//save
		public String saveDrain(KanpurDrainUpdatedModal model) {
		    int rows = repository.saveDrain(model);
		    return rows > 0
		            ? "Drain Data Saved Successfully"
		            : "Drain Data Failed To Save";
		}
}
