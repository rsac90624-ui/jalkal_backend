package com.example.lucknow_loginpage.model;

/*
 * public enum RoadNetworkTable {
 * 
 * LUCKNOW("public", "lucknow_road_net"), KANPUR("kanpur_nn",
 * "kanpur_road_net"), ALIGARH("alg_nn", "aligard_road_net_updated");
 * 
 * private final String schema; private final String table;
 * 
 * RoadNetworkTable(String schema, String table) { this.schema = schema;
 * this.table = table; }
 * 
 * public String fqName() { return schema + "." + table; } }
 */

public enum RoadNetworkTable {

    LUCKNOW("public.lucknow_road_net"),
    KANPUR("kanpur_nn.kanpur_road_net"),
    ALIGARH("alg_nn.aligarh_road_net_updated");

    private final String fqName;

    RoadNetworkTable(String fqName) {
        this.fqName = fqName;
    }

    public String fqName() {
        return fqName;
    }
}



	/*
	 * LUCKNOW("public.lucknow_road_net"), KANPUR("kanpur_nn.kanpur_road_net"),
	 * ALIGARH("alg_nn.aligarh_road_net_updated");
	 * 
	 * private final String fqName;
	 * 
	 * RoadNetworkTable(String fqName) { this.fqName = fqName; }
	 * 
	 * public String fqName() { return fqName; }
	 * 
	 * public static RoadNetworkTable fromNagarNigam(String nagarnigam) {
	 * 
	 * if (nagarnigam == null || nagarnigam.isBlank()) { throw new
	 * IllegalArgumentException("Nagar Nigam is required"); }
	 * 
	 * switch (nagarnigam.trim().toLowerCase()) { case "lucknow nagar nigam": return
	 * LUCKNOW;
	 * 
	 * case "kanpur nagar nigam": return KANPUR;
	 * 
	 * case "aligarh nagar nigam": return ALIGARH;
	 * 
	 * default: throw new IllegalArgumentException( "Unsupported Nagar Nigam: " +
	 * nagarnigam ); } }
	 */

