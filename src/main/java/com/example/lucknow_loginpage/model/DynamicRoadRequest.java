package com.example.lucknow_loginpage.model;

import java.util.Map;

public class DynamicRoadRequest {
    private String tableName;
    private Map<String, Object> data;
    private String geom;
    public String getTableName() {
        return tableName;
    }
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }
    //  THIS METHOD MUST EXIST
    public Map<String, Object> getData() {
        return data;
    }
    public void setData(Map<String, Object> data) {
        this.data = data;
    }
    public String getGeom() {
        return geom;
    }
    public void setGeom(String geom) {
        this.geom = geom;
    }
}
