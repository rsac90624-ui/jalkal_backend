package com.example.lucknow_loginpage.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.lucknow_loginpage.service.JalkalWebService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
//import com.example.LKO_NN.security.RequireAuth;

@RestController
@RequestMapping("/JalKal")

public class lucknowJalKalDashboardController {

	

	@Autowired
	private JdbcTemplate jdbcTemplate;

	
	@Autowired
//	private LocationService locationservice;
	private static final Logger logger = LoggerFactory.getLogger(lucknowJalKalDashboardController.class);

	
	@GetMapping("/checkapi")
	public String checkapi() {
		return "War Working !";
	}
	
	 @Autowired
	    private JalkalWebService service;

 @GetMapping("/counts")
 public ResponseEntity<Map<String, Integer>> getCounts() {
     return ResponseEntity.ok(service.getAllCounts());
 }
	
	


	 @CrossOrigin(origins = "*")
		@GetMapping("/getOht")
		public Map<String, Object> getOht() {

		    Map<String, Object> response = new HashMap<>();
		    List<Map<String, Object>> data;

		    try {

		        String sql = """
		            SELECT 
		                c.id AS oht_id,
		                c.zone_no,
		                c.ward_no,
		                c.ward_name,
		                c.capacity,
		                c.longitude,
		                c.latitude,
		                i.image_path,
		                i.image_order
		            FROM public.lucknow_oht_jalkal_updated c
		            LEFT JOIN public.lucknow_oht_jalkal_updated_images i
		            ON c.id = i.oht_id
		            ORDER BY c.id, i.image_order
		        """;

		        data = jdbcTemplate.queryForList(sql);

		        Map<String, Map<String, Object>> grouped = new HashMap<>();

		        for (Map<String, Object> row : data) {

		            String key = String.valueOf(row.get("oht_id"));

		            if (!grouped.containsKey(key)) {

		                Map<String, Object> obj = new HashMap<>();

		                obj.put("oht_id", row.get("oht_id"));
		                obj.put("zone_no", row.get("zone_no"));
		                obj.put("ward_no", row.get("ward_no"));
		                obj.put("ward_name", row.get("ward_name"));
		                obj.put("capacity", row.get("capacity"));
		                obj.put("longitude", row.get("longitude"));
		                obj.put("latitude", row.get("latitude"));
		                obj.put("image_urls", new ArrayList<String>());

		                grouped.put(key, obj);
		            }

		            String img = (String) row.get("image_path");

		            if (img != null) {
		                ((List<String>) grouped.get(key).get("image_urls")).add("http://103.15.81.74:8089/images/oht/" + img);
		            }
		        }

		        List<Map<String, Object>> finalData = new ArrayList<>(grouped.values());

		        response.put("status", true);
		        response.put("data", finalData);

		    } catch (Exception e) {
		        response.put("status", false);
		        response.put("message", e.getMessage());
		        e.printStackTrace();
		    }

		    return response;
		}

	 
	 
	 @CrossOrigin(origins = "*")
		@GetMapping("/getcwr")
		public Map<String, Object> getcwr() {

		    Map<String, Object> response = new HashMap<>();
		    List<Map<String, Object>> data;

		    try {

		        String sql = """
		            SELECT 
		                c.id AS cwr_id,
		                c.zone_no,
		                c.ward_no,
		                c.ward_name,
		                c.capacity,
		                c.longitude,
		                c.latitude,
		                i.image_path,
		                i.image_order
		            FROM public.lucknow_cwr_jalkal_updated c
		            LEFT JOIN public.lucknow_cwr_jalkal_updated_images i
		            ON c.id = i.cwr_id
		            ORDER BY c.id, i.image_order
		        """;

		        data = jdbcTemplate.queryForList(sql);

		        Map<String, Map<String, Object>> grouped = new HashMap<>();

		        for (Map<String, Object> row : data) {

		            String key = String.valueOf(row.get("cwr_id"));

		            if (!grouped.containsKey(key)) {

		                Map<String, Object> obj = new HashMap<>();

		                obj.put("cwr_id", row.get("cwr_id"));
		                obj.put("zone_no", row.get("zone_no"));
		                obj.put("ward_no", row.get("ward_no"));
		                obj.put("ward_name", row.get("ward_name"));
		                obj.put("capacity", row.get("capacity"));
		                obj.put("longitude", row.get("longitude"));
		                obj.put("latitude", row.get("latitude"));
		                obj.put("image_urls", new ArrayList<String>());

		                grouped.put(key, obj);
		            }

		            String img = (String) row.get("image_path");

		            if (img != null) {
		                ((List<String>) grouped.get(key).get("image_urls")).add("http://103.15.81.74:8089/images/cwr/" + img);
		            }
		        }

		        List<Map<String, Object>> finalData = new ArrayList<>(grouped.values());

		        response.put("status", true);
		        response.put("data", finalData);

		    } catch (Exception e) {
		        response.put("status", false);
		        response.put("message", e.getMessage());
		        e.printStackTrace();
		    }

		    return response;
		}
		
	 
	 @CrossOrigin(origins = "*")
	    @GetMapping("/gettubewell")
	    public Map<String, Object> gettubewell() {

		  Map<String, Object> response = new HashMap<>();
		    List<Map<String, Object>> data;

		    try {

		        String sql = """
		            SELECT 
		                c.id AS tubewell_id,
		                c.zone_no,
		                c.ward_no,
		                c.ward_name,
		               
		                c.longitude,
		                c.latitude,
		                i.image_path,
		                i.image_order
		            FROM public.lucknow_tubewell_jalkal_updated c
		            LEFT JOIN public.lucknow_tubewell_jalkal_updated_images i
		            ON c.id = i.tubewell_id
		            ORDER BY c.id, i.image_order
		        """;

		        data = jdbcTemplate.queryForList(sql);

		        Map<String, Map<String, Object>> grouped = new HashMap<>();

		        for (Map<String, Object> row : data) {

		            String key = String.valueOf(row.get("tubewell_id"));

		            if (!grouped.containsKey(key)) {

		                Map<String, Object> obj = new HashMap<>();

		                obj.put("tubewell_id", row.get("tubewell_id"));
		                obj.put("zone_no", row.get("zone_no"));
		                obj.put("ward_no", row.get("ward_no"));
		                obj.put("ward_name", row.get("ward_name"));
		              
		                obj.put("longitude", row.get("longitude"));
		                obj.put("latitude", row.get("latitude"));
		                obj.put("image_urls", new ArrayList<String>());

		                grouped.put(key, obj);
		            }

		            String img = (String) row.get("image_path");

		            if (img != null) {
		                ((List<String>) grouped.get(key).get("image_urls"))
		                        .add("http://103.15.81.74:8089/images/tubewell/" + img);
		            }
		        }

		        List<Map<String, Object>> finalData = new ArrayList<>(grouped.values());

		        response.put("status", true);
		        response.put("data", finalData);

		    } catch (Exception e) {
		        response.put("status", false);
		        response.put("message", e.getMessage());
		        e.printStackTrace();
		    }

		    return response;
	 }
	 
	 
	

	 public String compressBase64(String base64, float quality) {

	     try {
	         byte[] imageBytes = Base64.getDecoder().decode(base64);
	         BufferedImage image = ImageIO.read(new ByteArrayInputStream(imageBytes));

	         ByteArrayOutputStream baos = new ByteArrayOutputStream();

	         // compress to JPEG
	         ImageIO.write(image, "jpg", baos);

	         byte[] compressedBytes = baos.toByteArray();

	         return Base64.getEncoder().encodeToString(compressedBytes);

	     } catch (Exception e) {
	         return base64; // fallback
	     }
	 }
	 
	 
	 @CrossOrigin(origins = "*")
	 @GetMapping("/getcwr-base64/{id}")
	 public Map<String, Object> getCwrBase64(@PathVariable int id) {

	     Map<String, Object> response = new HashMap<>();

	     try {

	         String sql = """
	             SELECT img1, img2, img3, img4
	             FROM public.lucknow_cwr_jalkal_updated
	             WHERE id = ?
	         """;

	         Map<String, Object> row = jdbcTemplate.queryForMap(sql, id);

	         List<String> images = new ArrayList<>();

	         for (int i = 1; i <= 4; i++) {

	             Object imgObj = row.get("img" + i);

	             if (imgObj != null) {

	            	 String base64 = imgObj.toString().trim();

	            	// 🔴 REMOVE prefix if already present
	            	if (base64.startsWith("data:image")) {
	            	    base64 = base64.substring(base64.indexOf(",") + 1);
	            	}

	                 // ✅ strict validation (avoid broken images)
	                 if (!base64.isEmpty()
	                         && !base64.equalsIgnoreCase("null")
	                         && !base64.equals("[]")
	                         && base64.length() > 100
	                         && base64.matches("^[A-Za-z0-9+/=\\r\\n]+$")) {

	                	 String compressed = compressBase64(base64, 0.5f); // ~50% compression
	                	 images.add("data:image/jpeg;base64," + compressed);
	                 }
	             }
	         }

	         response.put("status", true);
	         response.put("cwr_id", id);
	         response.put("images", images);

	     } catch (Exception e) {
	         response.put("status", false);
	         response.put("message", e.getMessage());
	     }

	     return response;
	 }
	 
	
	 
}
