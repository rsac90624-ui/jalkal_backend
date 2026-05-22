package com.example.lucknow_loginpage.repository;

import java.sql.ResultSet;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;

@Repository
public class UserRepository{
	@Autowired
	private NamedParameterJdbcTemplate nameparametertemplate ;  
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
    public List<NagarNigamModal> findByAll() {
        String sql = "SELECT nigam_id,name FROM nagar_nigam ";
        ResultSetExtractor<List<NagarNigamModal>> extractor = new ResultSetExtractor<List<NagarNigamModal>>() {
            @Override
            public List<NagarNigamModal> extractData(ResultSet rs) throws SQLException {
                List<NagarNigamModal> nagars = new ArrayList<>();
                while (rs.next()) {
                    NagarNigamModal nagar = new NagarNigamModal();
                    nagar.setNigam_id(rs.getString("nigam_id"));
                    nagar.setName(rs.getString("name"));
                    nagars.add(nagar);
                }
                return nagars;
            }
        };

        return nameparametertemplate.query(sql, extractor);
        
    }
    
	/*
	 * private String getTableNameByNigam(String nagarnigam) { switch (nagarnigam) {
	 * case "Lucknow Nagar Nigam": return "public.lucknow_road_net"; case
	 * "Kanpur Nagar Nigam": return "kanpur_nn.kanpur_road_net"; case
	 * "Aligarh Nagar Nigam": return "alg_nn.alg_road_net_updated"; default: return
	 * null; } }
	 */
       
    public String getNigamForUser(String username) {
        String sql = "SELECT nagarnigam FROM public.users_from_up WHERE username = ?";
        return jdbcTemplate.queryForObject(sql, String.class, username);
    }

    public List<UserCredentialModal> findByAllUser() {
        String sql = "SELECT id,username,password,nagarnigam FROM users_from_up";
        ResultSetExtractor<List<UserCredentialModal>> extractor = new ResultSetExtractor<List<UserCredentialModal>>() {
            @Override
            public List<UserCredentialModal> extractData(ResultSet rs) throws SQLException {
                List<UserCredentialModal> userdetails = new ArrayList<>();
                while (rs.next()) {
                	UserCredentialModal userdetail = new UserCredentialModal();
                	userdetail.setId(rs.getString("id"));
                	userdetail.setUsername(rs.getString("username"));
                	userdetail.setPassword(rs.getString("password"));
                	userdetail.setNagarnigam(rs.getString("nagarnigam"));
                	userdetails.add(userdetail);
                }
                return userdetails;
            }
        };

        return nameparametertemplate.query(sql, extractor);
    }
    
    public boolean validateUser(String username, String password) {
        String sql = "SELECT COUNT(*) FROM public.users_from_up WHERE username = ? AND password = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username, password);
        return count != null && count > 0;
    }

    // Check if username already exists
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM public.users_from_up WHERE username = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);
        return count != null && count > 0;
    }

    // Check if nagarnigam already exists
    public boolean nagarnigamExists(String nagarnigam) {
        String sql = "SELECT COUNT(*) FROM public.users_from_up WHERE nagarnigam = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, nagarnigam);
        return count != null && count > 0;
    }

    // Insert new user
    public int saveUser(UserCredentialModal user) {
        String sql = "INSERT INTO public.users_from_up (username, password, nagarnigam) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getNagarnigam()
                //,user.getEmail()
                );
    }

	/*
	 * public List<LucknowRoadNetModal> findByAllZoneName() { String sql =
	 * "SELECT gid,road_id,zone_no,zone_name,ward_no,ward_name,ownership,own_class,road_name,category,\r\n"
	 * +
	 * "    condition,material,material_c,yoc,cus,row_meter,row_apr,rowcls,carriage_w,length_met,\r\n"
	 * +
	 * "    length_km,start_lat,start_long,end_lat, end_long,gis_id,major_land,footpath,manhole,median,drain,drain_type,\r\n"
	 * +
	 * "    drain_mtrl,transforme,rmu,electric_p,strt_slr_l,hp_well,gov_office,edu_instit,bank_atm,\r\n"
	 * +
	 * "    hospital,stadium,park,reli_place,graveyard,transport,remark,gis_id_1,geom,cus_class\r\n"
	 * + "    FROM lucknow_road_net"; ResultSetExtractor<List<LucknowRoadNetModal>>
	 * extractor = new ResultSetExtractor<List<LucknowRoadNetModal>>() {
	 * 
	 * @Override public List<LucknowRoadNetModal> extractData(ResultSet rs) throws
	 * SQLException { List<LucknowRoadNetModal> zonenames = new ArrayList<>(); while
	 * (rs.next()) { LucknowRoadNetModal zonename = new LucknowRoadNetModal();
	 * zonename.setGid(rs.getString("gid"));
	 * zonename.setRoad_id(rs.getString("road_id"));
	 * zonename.setZone_no(rs.getString("zone_no"));
	 * zonename.setZone_name(rs.getString("zone_name"));
	 * zonename.setWard_no(rs.getString("ward_no"));
	 * zonename.setWard_name(rs.getString("ward_name"));
	 * zonename.setOwnership(rs.getString("ownership"));
	 * zonename.setOwn_class(rs.getString("own_class"));
	 * zonename.setRoad_name(rs.getString("road_name"));
	 * zonename.setCategory(rs.getString("category"));
	 * zonename.setCondition(rs.getString("condition"));
	 * zonename.setMaterial(rs.getString("material"));
	 * zonename.setMaterial_c(rs.getString("material_c"));
	 * zonename.setYoc(rs.getString("yoc")); zonename.setCus(rs.getString("cus"));
	 * zonename.setRow_meter(rs.getString("row_meter"));
	 * zonename.setRow_apr(rs.getString("row_apr"));
	 * zonename.setRowcls(rs.getString("rowcls"));
	 * zonename.setCarriage_w(rs.getString("carriage_w"));
	 * zonename.setLength_met(rs.getString("length_met"));
	 * zonename.setLength_km(rs.getString("length_km"));
	 * zonename.setStart_lat(rs.getString("start_lat"));
	 * zonename.setStart_long(rs.getString("start_long"));
	 * zonename.setEnd_lat(rs.getString("end_lat"));
	 * zonename.setEnd_long(rs.getString("end_long"));
	 * zonename.setGis_id(rs.getString("gis_id"));
	 * zonename.setMajor_land(rs.getString("major_land"));
	 * zonename.setFootpath(rs.getString("footpath"));
	 * zonename.setManhole(rs.getString("manhole"));
	 * zonename.setMedian(rs.getString("median"));
	 * zonename.setDrain(rs.getString("drain"));
	 * zonename.setDrain_type(rs.getString("drain_type"));
	 * zonename.setDrain_mtrl(rs.getString("drain_mtrl"));
	 * zonename.setTransforme(rs.getString("transforme"));
	 * zonename.setRmu(rs.getString("rmu"));
	 * zonename.setElectric_p(rs.getString("electric_p"));
	 * zonename.setStrt_slr_l(rs.getString("strt_slr_l"));
	 * zonename.setHp_well(rs.getString("hp_well"));
	 * zonename.setGov_office(rs.getString("gov_office"));
	 * zonename.setEdu_instit(rs.getString("edu_instit"));
	 * zonename.setBank_atm(rs.getString("bank_atm"));
	 * zonename.setHospital(rs.getString("hospital"));
	 * zonename.setStadium(rs.getString("stadium"));
	 * zonename.setPark(rs.getString("park"));
	 * zonename.setReli_place(rs.getString("reli_place"));
	 * zonename.setGraveyard(rs.getString("graveyard"));
	 * zonename.setTransport(rs.getString("transport"));
	 * zonename.setRemark(rs.getString("remark"));
	 * zonename.setGis_id_1(rs.getString("gis_id_1"));
	 * zonename.setGeom(rs.getString("geom"));
	 * zonename.setCus_class(rs.getString("cus_class")); zonenames.add(zonename); }
	 * return zonenames; } };
	 * 
	 * return nameparametertemplate.query(sql, extractor); }
	 */
       
       // Static zone values
	  public List<LucknowRoadNetModal> findByAllZoneName() {
	   String sql = "SELECT DISTINCT zone_name FROM public.lucknow_road_net ORDER BY zone_name";
	  ResultSetExtractor<List<LucknowRoadNetModal>> extractor = rs -> {
	  List<LucknowRoadNetModal> zones = new ArrayList<>(); while (rs.next()) {
	  LucknowRoadNetModal z = new LucknowRoadNetModal();
	  z.setZone_name(rs.getString("zone_name")); zones.add(z); } 
	  return zones; 
	  };
	   return nameparametertemplate.query(sql, extractor); 
	   }
	 
    
	/*
	 * public List<LucknowRoadNetModal> findWardByZone(String zone_name) { String
	 * sql =
	 * "SELECT DISTINCT ward_number FROM lucknow_road_net WHERE zone_name = :zone_name ORDER BY ward_number"
	 * ;
	 * 
	 * Map<String, Object> params = new HashMap<>(); params.put("zone_name",
	 * zone_name);
	 * 
	 * return nameparametertemplate.query(sql, params, (rs, rowNum) ->
	 * rs.getString("ward_number")); }
	 */
      // Static ward values

 public List<LucknowRoadNetModal> findWardByZone(String zone_name) { 
	 String sql ="SELECT DISTINCT ward_no FROM public.lucknow_road_net WHERE zone_name = :zone_name ORDER BY ward_no" ;
      Map<String, Object> params = new HashMap<>(); params.put("zone_name",zone_name);
       return nameparametertemplate.query(sql, params, (rs, rowNum) -> {
       LucknowRoadNetModal modal = new LucknowRoadNetModal();
       modal.setWard_no(rs.getString("ward_no"));
        //modal.setWard_name(rs.getString("ward_name")); 
          return modal; }); 
          }
	
     
	/*
	 * // Dynamic Zone Name Table wise public List<String> getZonesByNigam(String
	 * nagarnigam) {
	 * 
	 * String tableName = getTableNameByNigam(nagarnigam);
	 * 
	 * if (tableName == null) { throw new RuntimeException("Invalid Nagar Nigam: " +
	 * nagarnigam); }
	 * 
	 * String sql = "SELECT DISTINCT zone_name FROM " + tableName +
	 * " ORDER BY zone_name";
	 * 
	 * return jdbcTemplate.query(sql, (rs, rowNum) -> rs.getString("zone_name")); }
	 */
     
	/*
	 * // Dynamic Ward Number table wise and zone wise public List<String>
	 * getWardsByNigamAndZone(String nagarnigam, String zoneName) {
	 * 
	 * String tableName = getTableNameByNigam(nagarnigam);
	 * 
	 * if (tableName == null) { throw new RuntimeException("Invalid Nagar Nigam: " +
	 * nagarnigam); }
	 * 
	 * String sql = "SELECT DISTINCT ward_no FROM " + tableName +
	 * " WHERE zone_name = :zone ORDER BY ward_no";
	 * 
	 * Map<String, Object> params = new HashMap<>(); params.put("zone", zoneName);
	 * 
	 * return nameparametertemplate.query(sql, params, (rs, rowNum) ->
	 * rs.getString("ward_no")); }
	 */


}
