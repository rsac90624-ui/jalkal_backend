package com.example.lucknow_loginpage.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.lucknow_loginpage.model.KanpurDrainUpdatedModal;
import com.example.lucknow_loginpage.model.TubeWellLucknowJalkalUpdatedModal;
import com.example.lucknow_loginpage.repository.LucknowJALKALRepository;

@Service
public class LucknowJALKALService {
	@Autowired 
	LucknowJALKALRepository repository;
	// Zone Names
	/*public List<?> getZoneNames() {
		return repository.getZoneNamesUsingModal();
	}*/
	// Zone Nos
	
	  public List<?> getZoneNos() { 
		  return repository.getZoneNosUsingModal(); 
	  }

	// Ward Nos
	public List<?> getWardNos(String zone_no) {
		return repository.getWardNosUsingModal(zone_no);
	}
	// Ward Names
	public List<?> getWardNames(String zone_no,String ward_no) {
		return repository.getWardNamesUsingModal(zone_no,ward_no);
	}
	//save
	/*public String saveJalkal(TubeWellLucknowJalkalUpdatedModal model) {
		int rows = repository.saveJalkal(model);
		return rows > 0
				? "Drain Data Saved Successfully"
						: "Drain Data Failed To Save";
	}*/
	
	public String saveTubewell(Map<String, Object> data) {

	    int rows = repository.saveTubewell(data);

	    return rows > 0
	            ? "Tubewell data saved successfully"
	            : "Tubewell data save failed";
	}

	/*public String savetubewell(String formType, Map<String, Object> data) {

        int rows;

        switch (formType) {

            case "TUBEWELL":
                rows = repository.saveTubewell(data);
                break;

            case "SEWAGE":
                rows = repository.saveSewage(data);
                break;

            case "CWR":
                rows = repository.saveCWR(data);
                break;

            case "OHT":
                rows = repository.saveOHT(data);
                break;

            default:
                throw new IllegalArgumentException("Unsupported form type");
        }

        return rows > 0
                ? formType + " data saved successfully"
                : formType + " data save failed";
    }*/

	public String saveSewage(Map<String, Object> data) {

	    int rows = repository.saveSewage(data);

	    return rows > 0
	            ? "Sewage data saved successfully"
	            : "Sewage data save failed";
	}
	public String saveOHT(Map<String, Object> data) {

	    int rows = repository.saveOHT(data);

	    return rows > 0
	            ? "OHT data saved successfully"
	            : "OHT data save failed";
	}
	public String saveCWR(Map<String, Object> data) {

	    int rows = repository.saveCWR(data);

	    return rows > 0
	            ? "CWR data saved successfully"
	            : "CWR data save failed";
	}
}
