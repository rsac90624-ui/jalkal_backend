package com.example.lucknow_loginpage.model;
public class NagarNigamModal {
	    private String nigam_id;
	    private String name;
		public String getNigam_id() {
			return nigam_id;
		}
		public void setNigam_id(String nigam_id) {
			this.nigam_id = nigam_id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		@Override
		public String toString() {
			return "NagarNigamModal [nigam_id=" + nigam_id + ", name=" + name + "]";
		}
		
}
