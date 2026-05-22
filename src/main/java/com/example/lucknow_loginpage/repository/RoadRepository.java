package com.example.lucknow_loginpage.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class RoadRepository {

    private final JdbcTemplate jdbcTemplate;

    public RoadRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Map<String, Object>> findByRoadId(String roadId) {
        String sql = "SELECT * FROM kanpur_nn.kanpur_road_net WHERE road_id = ?";
        List<Map<String, Object>> result = jdbcTemplate.queryForList(sql, roadId);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    public List<Map<String, Object>> findRoadsByYearWithinBounds(
            double minLon, double minLat, double maxLon, double maxLat,
            int year, String zoneName, String wardNo
    ) {
        String sql =
                "SELECT id, road_id, name, yoc, condition, zone_name, ward_no, " +
                "ST_AsGeoJSON(ST_Multi(ST_SimplifyPreserveTopology(geom, 0.0002))) AS geojson " +
                "FROM kanpur_nn.kanpur_road_net " +
                "WHERE CAST(yoc AS INTEGER) = ? " +
                "AND ST_Intersects(geom, ST_MakeEnvelope(?, ?, ?, ?, 4326)) " +
                "AND (? IS NULL OR zone_name = ?) " +
                "AND (? IS NULL OR ward_no = ?)";

        return jdbcTemplate.queryForList(
                sql,
                year, minLon, minLat, maxLon, maxLat,
                zoneName, zoneName,
                wardNo, wardNo
        );
    }

    public List<Integer> findYearsBetween(int startYear, int endYear) {
        String sql =
                "SELECT DISTINCT CAST(yoc AS INTEGER) " +
                "FROM kanpur_nn.kanpur_road_net " +
                "WHERE CAST(yoc AS INTEGER) BETWEEN ? AND ? " +
                "ORDER BY yoc";

        return jdbcTemplate.queryForList(sql, Integer.class, startYear, endYear);
    }

    public List<Integer> findYearsLessThan(int year) {
        String sql =
                "SELECT DISTINCT CAST(yoc AS INTEGER) " +
                "FROM kanpur_nn.kanpur_road_net " +
                "WHERE CAST(yoc AS INTEGER) < ? " +
                "ORDER BY yoc";

        return jdbcTemplate.queryForList(sql, Integer.class, year);
    }

    public Optional<Map<String, Object>> findRoadAttributesById(Long id) {
        String sql =
                "SELECT id, gid, road_id, gis_id, zone_no, zone_name, ward_no, ward_name, ownership, " +
                "road_name, row_meter, material, length_km, type, category, condition, yoc, cus " +
                "FROM kanpur_nn.kanpur_road_net WHERE id = ?";

        List<Map<String, Object>> result = jdbcTemplate.queryForList(sql, id);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    public List<String> findAllDistinctZones() {
        String sql = "SELECT DISTINCT zone_name FROM kanpur_nn.kanpur_road_net ORDER BY zone_name ASC";
        return jdbcTemplate.queryForList(sql, String.class);
    }

    public List<String> findWardsByZoneName(String zoneName) {
        String sql = "SELECT DISTINCT ward_no FROM kanpur_nn.kanpur_road_net WHERE zone_name = ? ORDER BY ward_no ASC";
        return jdbcTemplate.queryForList(sql, String.class, zoneName);
    }

    public List<Map<String, Object>> getZoneWardBoundaries() {
        String sql = "SELECT gid, ST_AsGeoJSON(geom) AS geojson FROM kanpur_ward_boundary";
        return jdbcTemplate.queryForList(sql);
    }
}
