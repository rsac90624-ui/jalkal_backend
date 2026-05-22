package com.example.lucknow_loginpage.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.lucknow_loginpage.repository.LucknowJALKALRepository;

@Service
public class LucknowJALKALService {
	@Autowired 
	LucknowJALKALRepository repository;
	
	@Autowired
	private JdbcTemplate jdbctemplate;
	
	// login
	public Map<String, Object> login(String username, String password) {

	    String sql = """
	        SELECT id, name, username, zone_no
	        FROM public.jalkal_users_credential
	        WHERE username=? AND password=?
	    """;

	    List<Map<String, Object>> list =
	            jdbctemplate.queryForList(sql, username, password);

	    if (list.isEmpty()) return null;

	    return list.get(0);
	}

	/*public boolean login(String username, String password) {
			String sql = "SELECT COUNT(*) FROM jalkal_users_credential WHERE username=? AND password=?";
			Integer count = jdbctemplate.queryForObject(sql, Integer.class, username, password);
			System.out.println(sql);
			return count != null && count == 1;
		}*/
		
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
	public List<?> getWardNames(String zone_no) {
		return repository.getWardNamesUsingModal(zone_no);
	}
	
	// Mohalla Names
		public List<?> getMohallaNames(String ward_name) {
			return repository.getMohallaNamesUsingModal(ward_name);
		}
		
		// Toggle 
		public Map<String, Object> fetchAssets(String zone_no, String ward_name) {

	        Map<String, Object> result = new HashMap<>();

	        result.put("tubewell", getPointAssets("lucknow_tubewell_jalkal_updated", zone_no, ward_name));
	        result.put("oht", getPointAssets("lucknow_oht_jalkal_updated", zone_no, ward_name));
	        result.put("cwr", getPointAssets("lucknow_cwr_jalkal_updated", zone_no, ward_name));
	        result.put("sewage", getLineAssets(zone_no, ward_name));

	        return result;
	    }

	    private List<Map<String, Object>> getPointAssets(
	            String table,
	            String zone_no,
	            String ward_no) {

	        String sql = """
	            SELECT id,
	                   zone_no,
	                   ward_no,
	                   ST_Y(wkt) AS latitude,
	                   ST_X(wkt) AS longitude
	            FROM public.%s
	            WHERE zone_no = ?
	        """.formatted(table);

	        if (ward_no != null) {
	            sql += " AND ward_no = ?";
	            return jdbctemplate.queryForList(sql, zone_no, ward_no);
	        }

	        return jdbctemplate.queryForList(sql, zone_no);
	    }

	    private List<Map<String, Object>> getLineAssets(
	            String zone_no,
	            String ward_no) {

	        String sql = """
	            SELECT id,
	                   zone_no,
	                   ward_no,
	                   ST_AsText(wkt) 
	            FROM public.lucknow_sewage_jalkal_updated
	            WHERE zone_no = ?
	        """;

	        if (ward_no != null) {
	            sql += " AND ward_no = ?";
	            return jdbctemplate.queryForList(sql, zone_no, ward_no);
	        }

	        return jdbctemplate.queryForList(sql, zone_no);
	    }
		
//save
	public int saveTubewell(
			Map<String, String> data,
	        List<MultipartFile> images,
			MultipartFile strataChart,
			String username) throws IOException {
		String uploadDir = "C:/uploads/tubewell/";
		Path dir = Paths.get(uploadDir);
		if (!Files.exists(dir)) {
			Files.createDirectories(dir);
		}
		List<String> imagePaths = new ArrayList<>();
		if (images != null) {
			for (MultipartFile file : images) {
				String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
				Path filePath = Paths.get(uploadDir + fileName);
				//Files.write(filePath, file.getBytes());
				Files.copy(file.getInputStream(), filePath);
				imagePaths.add(fileName);
				System.out.println("Saved file at: " + uploadDir + fileName);
			}
			System.out.println("Working Dir: " + System.getProperty("user.dir"));
		}
		String strataChartName = null;
		if (strataChart != null && !strataChart.isEmpty()) {
			strataChartName = UUID.randomUUID() + "_" + strataChart.getOriginalFilename();
			Path filePath = Paths.get(uploadDir + strataChartName);
			Files.write(filePath, strataChart.getBytes());
		}
		Map<String, Object> params = new HashMap<>();
		params.put("name", data.get("name"));
		params.put("zone_no", data.get("zone_no"));
		params.put("ward_no", data.get("ward_no"));
		params.put("ward_name", data.get("ward_name"));
		params.put("mohalla_name", data.get("mohalla_name"));
		params.put("latitude", Double.valueOf(data.get("latitude")));
		params.put("longitude", Double.valueOf(data.get("longitude")));
		params.put("tw_type", data.get("tw_type"));
		params.put("construction_year", toInteger(data.get("construction_year")));
		params.put("constructed_by", data.get("constructed_by"));
		params.put("current_status", data.get("current_status"));
		params.put("mode_of_operation", data.get("mode_of_operation"));
		params.put("supply_mode1", data.get("supply_mode1"));
		params.put("start_schedule1", data.get("start_schedule1"));
		params.put("end_schedule1", data.get("end_schedule1"));
		params.put("supply_mode2", data.get("supply_mode2"));
		params.put("start_schedule2", data.get("start_schedule2"));
		params.put("end_schedule2", data.get("end_schedule2"));
		params.put("supply_mode3", data.get("supply_mode3"));
		params.put("start_schedule3", data.get("start_schedule3"));
		params.put("end_schedule3", data.get("end_schedule3"));
		params.put("supply_mode4", data.get("supply_mode4"));
		params.put("start_schedule4", data.get("start_schedule4"));
		params.put("end_schedule4", data.get("end_schedule4"));
		params.put("supply_mode5", data.get("supply_mode5"));
		params.put("start_schedule5", data.get("start_schedule5"));
		params.put("end_schedule5", data.get("end_schedule5"));
		//params.put("total_run_time", data.get("total_run_time"));
		params.put("total_run_time",
				parseRunTime(data.get("total_run_time")));
		params.put("motor_capacity", toDouble(data.get("motor_capacity")));
		params.put("discharge", toDouble(data.get("discharge")));
		params.put("column_pipe_depth", toDouble(data.get("column_pipe_depth")));
		params.put("pumping_head", toDouble(data.get("pumping_head")));
		params.put("chlorination_status", data.get("chlorination_status"));
		params.put("electric_connection_no", data.get("electric_connection_no"));
		// first 4 images
		params.put("img1", imagePaths.size() > 0 ? imagePaths.get(0) : null);
		params.put("img2", imagePaths.size() > 1 ? imagePaths.get(1) : null);
		params.put("img3", imagePaths.size() > 2 ? imagePaths.get(2) : null);
		params.put("img4", imagePaths.size() > 3 ? imagePaths.get(3) : null);
		params.put("strata_chart", strataChartName);
		params.put("wkt", data.get("wkt"));
		params.put("created_by", username);

		// save main tubewell
		int tubewellId = repository.saveTubewell(params);
		// save extra images
		//if (imagePaths.size() > 4) {
		   // for (int i = 4; i < imagePaths.size(); i++) {
		for (int i = 0; i < imagePaths.size(); i++) {
		    	double longitude = toDouble(data.get("longitude"));
				double latitude = toDouble(data.get("latitude"));
				String timeStr = data.get("image_time_" + i);
		        Timestamp createdAt = timeStr != null
		            ? Timestamp.valueOf(timeStr.replace("T", " ").substring(0, 19))
		            : null;
		        repository.saveTubewellImage(
		            tubewellId,
		            imagePaths.get(i),
		            (i + 1),
		            username,
		            longitude,
		            latitude,
		            createdAt
		        );
		    }
		System.out.println("=== BACKEND DATA ===");
	    data.forEach((k,v) -> System.out.println(k + " = " + v));
	    System.out.println("FULL DATA MAP: " + data);
		return tubewellId;
	}
	
	//  update tubewell 
	
	public int updateTubewell(
	        Map<String, String> data,
	        String username) {

	    Map<String, Object> params = new HashMap<>();

	    params.put("id", toInteger(data.get("id")));

	    params.put("name", data.get("name"));
	    params.put("zone_no", data.get("zone_no"));
	    params.put("ward_no", data.get("ward_no"));
	    params.put("ward_name", data.get("ward_name"));
	    params.put("mohalla_name", data.get("mohalla_name"));

	    params.put("latitude", toDouble(data.get("latitude")));
	    params.put("longitude", toDouble(data.get("longitude")));

	    params.put("tw_type", data.get("tw_type"));
	    params.put("construction_year", toInteger(data.get("construction_year")));
	    params.put("constructed_by", data.get("constructed_by"));
	    params.put("current_status", data.get("current_status"));
	    params.put("mode_of_operation", data.get("mode_of_operation"));

	    params.put("supply_mode1", data.get("supply_mode1"));
	    params.put("start_schedule1", data.get("start_schedule1"));
	    params.put("end_schedule1", data.get("end_schedule1"));

	    params.put("supply_mode2", data.get("supply_mode2"));
	    params.put("start_schedule2", data.get("start_schedule2"));
	    params.put("end_schedule2", data.get("end_schedule2"));

	    params.put("supply_mode3", data.get("supply_mode3"));
	    params.put("start_schedule3", data.get("start_schedule3"));
	    params.put("end_schedule3", data.get("end_schedule3"));

	    params.put("supply_mode4", data.get("supply_mode4"));
	    params.put("start_schedule4", data.get("start_schedule4"));
	    params.put("end_schedule4", data.get("end_schedule4"));

	    params.put("supply_mode5", data.get("supply_mode5"));
	    params.put("start_schedule5", data.get("start_schedule5"));
	    params.put("end_schedule5", data.get("end_schedule5"));

	    params.put("total_run_time", parseRunTime(data.get("total_run_time")));

	    params.put("motor_capacity", toDouble(data.get("motor_capacity")));
	    params.put("discharge", toDouble(data.get("discharge")));
	    params.put("column_pipe_depth", toDouble(data.get("column_pipe_depth")));
	    params.put("pumping_head", toDouble(data.get("pumping_head")));

	    params.put("chlorination_status", data.get("chlorination_status"));
	    params.put("electric_connection_no", data.get("electric_connection_no"));

	    params.put("wkt", data.get("wkt"));
	    params.put("updated_by", username);

	    System.out.println("=== TUBEWELL UPDATE DATA ===");
	    data.forEach((k, v) -> System.out.println(k + " = " + v));

	    return repository.updateTubewell(params);
	}
	
	private Double parseRunTime(String input) {
	    if (input == null || input.isBlank()) {
	        return null;
	    }
	    int hours = 0;
	    int minutes = 0;
	    input = input.toLowerCase();
	    if (input.contains("hr")) {
	        String hourPart = input.split("hr")[0].trim();
	        hours = Integer.parseInt(hourPart);
	    }
	    if (input.contains("min")) {
	        String minPart = input.substring(input.indexOf("hr") + 2)
	                .replace("min", "")
	                .trim();

	        if (!minPart.isEmpty()) {
	            minutes = Integer.parseInt(minPart);
	        }
	    }

	    return hours + (minutes / 60.0);
	}
	
	private Integer toInteger(String value) {
	    if (value == null || value.isBlank()) {
	        return null;
	    }
	    return Integer.valueOf(value);
	}
	public int saveOHT(
			Map<String, String> data,
	        List<MultipartFile> images,
	        String username) throws IOException{
	    //String uploadDir = "/opt/uploads/oht/";
		String uploadDir = "C:/uploads/oht/";
	    Files.createDirectories(Paths.get(uploadDir));
	    List<String> imagePaths = new ArrayList<>();
	    if (images != null) {
	        for (MultipartFile file : images) {
	            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
	            Files.copy(file.getInputStream(), Paths.get(uploadDir + fileName));
	            imagePaths.add(fileName);
	            System.out.println("Saved file at: " + uploadDir + fileName);
	        }
	        System.out.println("Working Dir: " + System.getProperty("user.dir"));
	    }
	    Map<String, Object> params = new HashMap<>();
	    params.put("name", data.get("name"));
	    params.put("zone_no", data.get("zone_no"));
	    params.put("ward_no", data.get("ward_no"));
	    params.put("ward_name", data.get("ward_name"));
	    params.put("mohalla_name", data.get("mohalla_name"));
	    params.put("latitude", toDouble(data.get("latitude")));
	    params.put("longitude", toDouble(data.get("longitude")));
	    params.put("construction_year", toInteger(data.get("construction_year")));
	    params.put("constructed_by", data.get("constructed_by"));
	    params.put("electrical_connection_no", data.get("electrical_connection_no"));
	    params.put("feeded_by", data.get("feeded_by"));
	    params.put("capacity", toDouble(data.get("capacity")));
	    params.put("staging_height", toDouble(data.get("staging_height")));
	    params.put("level_indicator", data.get("level_indicator"));
	    params.put("img1", imagePaths.size() > 0 ? imagePaths.get(0) : null);
	    params.put("img2", imagePaths.size() > 1 ? imagePaths.get(1) : null);
	    params.put("img3", imagePaths.size() > 2 ? imagePaths.get(2) : null);
	    params.put("img4", imagePaths.size() > 3 ? imagePaths.get(3) : null);
	    params.put("wkt", data.get("wkt"));
	    params.put("created_by", username);
	    int ohtId = repository.saveOHT(params);
		// save extra images
	   
	   // if (imagePaths.size() > 4) {
	        //for (int i = 4; i < imagePaths.size(); i++) {
	    for (int i = 0; i < imagePaths.size(); i++) {
	        	double longitude = toDouble(data.get("longitude"));
	    	    double latitude = toDouble(data.get("latitude"));
	    	    String timeStr = data.get("image_time_" + i);
	            Timestamp createdAt = timeStr != null
	                ? Timestamp.valueOf(timeStr.replace("T", " ").substring(0, 19))
	                : null;
	            repository.saveOHTImage(
	                ohtId,
	                imagePaths.get(i),
	                (i + 1),
	                username,
	                longitude,
	                latitude,
	                createdAt
	            );
	        }
	    System.out.println("=== BACKEND DATA ===");
	    data.forEach((k,v) -> System.out.println(k + " = " + v));
	    System.out.println("FULL DATA MAP: " + data);
		return ohtId;
	    //return repository.saveOHT(params);
	}
	
	// CWR - Save
	public int saveCWR(
	        Map<String, String> data,
	        List<MultipartFile> images,
	        String username) throws IOException {
	    //String uploadDir = "/opt/uploads/cwr/";
		String uploadDir = "C:/uploads/cwr/";
	    Files.createDirectories(Paths.get(uploadDir));
	    List<String> imagePaths = new ArrayList<>();
	    if (images != null) {
	        for (MultipartFile file : images) {
	            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
	            Files.copy(file.getInputStream(), Paths.get(uploadDir + fileName));
	            imagePaths.add(fileName);
	            System.out.println("Saved file at: " + uploadDir + fileName);
	        }
	        System.out.println("Working Dir: " + System.getProperty("user.dir"));
	    }
	    Map<String, Object> params = new HashMap<>();
	    params.put("name", data.get("name"));
	    params.put("zone_no", data.get("zone_no"));
	    params.put("ward_no", data.get("ward_no"));
	    params.put("ward_name", data.get("ward_name"));
	    params.put("mohalla_name", data.get("mohalla_name"));
	    params.put("latitude", toDouble(data.get("latitude")));
	    params.put("longitude", toDouble(data.get("longitude")));
	    params.put("construction_year", toInteger(data.get("construction_year")));
	    params.put("constructed_by", data.get("constructed_by"));
	    params.put("electrical_connection_no", data.get("electrical_connection_no"));
	    params.put("supply_mode", data.get("supply_mode"));
	    params.put("capacity", toDouble(data.get("capacity")));
	    params.put("level_indicator", data.get("level_indicator"));
	    params.put("img1", imagePaths.size() > 0 ? imagePaths.get(0) : null);
	    params.put("img2", imagePaths.size() > 1 ? imagePaths.get(1) : null);
	    params.put("img3", imagePaths.size() > 2 ? imagePaths.get(2) : null);
	    params.put("img4", imagePaths.size() > 3 ? imagePaths.get(3) : null);
	    params.put("wkt", data.get("wkt"));
	    params.put("created_by", username);
	    int MAX_PUMPS = 10;
	    for (int i = 1; i <= MAX_PUMPS; i++) {
	        params.put("pump" + i + "_install_year",
	            toInteger(data.get("pump" + i + "_install_year")));
	        params.put("pump" + i + "_capacity",
	            toDouble(data.get("pump" + i + "_capacity")));
	        params.put("pump" + i + "_head",
	            toDouble(data.get("pump" + i + "_head")));
	        params.put("pump" + i + "_discharge",
	            toDouble(data.get("pump" + i + "_discharge")));
	    }

	    // pumps logic can stay as-is (already correct)
	    int cwrId = repository.saveCWR(params);
		// save extra images
	    for (int i = 0; i < imagePaths.size(); i++) {
	        Double lat = toDouble(data.get("image_lat_" + i));
	        Double lng = toDouble(data.get("image_lng_" + i));
	        
	        String timeStr = data.get("image_time_" + i);
	        Timestamp createdAt = timeStr != null
	            ? Timestamp.valueOf(timeStr.replace("T", " ").substring(0, 19))
	            : null;
	        
	        repository.saveCWRImage(
	            cwrId,
	            imagePaths.get(i),
	            (i + 1),
	            username,
	            lng,
	            lat,
	            createdAt
	        );
	    }
	    System.out.println("=== BACKEND DATA ===");
	    data.forEach((k,v) -> System.out.println(k + " = " + v));
	    System.out.println("FULL DATA MAP: " + data);
		return cwrId;
	    //return repository.saveCWR(params);
	}

	private Double toDouble(String value) {
	    try {
	        if (value == null || value.trim().isEmpty()) {
	            return null;
	        }
	        return Double.parseDouble(value);
	    } catch (Exception e) {
	        return null;
	    }
	}

	
	public Map<String, Object> getWardGeometry(String zone_no, String ward_no) {
	    String sql = "SELECT id, zone_no, ward_no, ST_AsGeoJSON(geom) as geojson FROM lucknow_ward_boundary WHERE zone_no = ? AND ward_no = ?";
	    Map<String, Object> result = new HashMap<>();
	    
	    try {
	        result = jdbctemplate.queryForMap(sql, zone_no, ward_no);
	    } catch (EmptyResultDataAccessException e) {
	        // Handle when no result is returned
	        return result; // Returning an empty map if no result is found
	    }
	    
	    return result;
	}

}
