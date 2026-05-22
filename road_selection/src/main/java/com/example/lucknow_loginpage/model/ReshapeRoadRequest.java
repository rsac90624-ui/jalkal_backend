package com.example.lucknow_loginpage.model;

import java.util.List;

public class ReshapeRoadRequest {

    private String road_id;
    private List<List<Double>> new_geom;

    public String getRoad_id() {
        return road_id;
    }

    public void setRoad_id(String road_id) {
        this.road_id = road_id;
    }

    public List<List<Double>> getNew_geom() {
        return new_geom;
    }

    public void setNew_geom(List<List<Double>> new_geom) {
        this.new_geom = new_geom;
    }
}
