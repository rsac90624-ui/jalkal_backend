package com.example.lucknow_loginpage.model;

import java.util.Map;

public class JalkalFormRequest {

    private String formType;
    private Map<String, Object> data;

    public String getFormType() {
        return formType;
    }

    public void setFormType(String formType) {
        this.formType = formType;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}
