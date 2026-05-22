/*package com.example.lucknow_loginpage.model;

import java.util.Map;

public interface RoadUpdateModal {

    /** fully qualified table name: schema.table */
    /*String getTableName();

    /** column → value mapping (excluding geom) */
    /*Map<String, Object> getColumnValues();

    /** GeoJSON string */
   /* String getGeom();
}*/
package com.example.lucknow_loginpage.model;
import java.util.Map;
public abstract class RoadUpdateModal {
    /** fully qualified table name */
    public abstract String getTableName();
    /** column → value mapping (excluding geom) */
    public abstract Map<String, Object> getColumnValues();
    /** GeoJSON */
    public abstract String getGeom();
}



