package com.example.lucknow_loginpage.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class JalkalWebService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Map<String, Integer> getAllCounts() {

        Map<String, Integer> result = new HashMap<>();

        Integer cwr = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM public.lucknow_cwr_jalkal_updated WHERE created_by IS NOT NULL AND created_by NOT IN (" +
            "'jalkal_user1','jalkal_user2','jalkal_user3','jalkal_user4'," +
            "'jalkal_user5','jalkal_user6','jalkal_user7','jalkal_user8'," +
            "'Demo Jalkal','Ayushi','Tushar','Shweta','Khatib'," +
            "'Shikha','Janhvi','Utkarsh','Sudhanshu')",
            Integer.class
        );

        Integer oht = jdbcTemplate.queryForObject(
        	    "SELECT COUNT(*) FROM public.lucknow_oht_jalkal_updated WHERE created_by IS NOT NULL AND created_by NOT IN (" +
        	    "'jalkal_user1','jalkal_user2','jalkal_user3','jalkal_user4'," +
        	    "'jalkal_user5','jalkal_user6','jalkal_user7','jalkal_user8'," +
        	    "'Demo Jalkal','Ayushi','Tushar','Shweta','Khatib'," +
        	    "'Shikha','Janhvi','Utkarsh','Sudhanshu')",
        	    Integer.class
        	);

        Integer tubewell = jdbcTemplate.queryForObject(
        	    "SELECT COUNT(*) FROM public.lucknow_tubewell_jalkal_updated WHERE created_by IS NOT NULL AND created_by NOT IN (" +
        	    "'jalkal_user1','jalkal_user2','jalkal_user3','jalkal_user4'," +
        	    "'jalkal_user5','jalkal_user6','jalkal_user7','jalkal_user8'," +
        	    "'Demo Jalkal','Ayushi','Tushar','Shweta','Khatib'," +
        	    "'Shikha','Janhvi','Utkarsh','Sudhanshu')",
        	    Integer.class
        	);

        result.put("cwr", cwr);
        result.put("oht", oht);
        result.put("tubewell", tubewell);

        return result;
    }
}