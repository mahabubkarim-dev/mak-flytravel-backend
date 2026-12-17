package com.mak__flytravel.model;

public class Transport {
    private Long id;
    private String type;
    private String name;
    private String code;
    private String status;

    public Transport() {
    }

    public Transport(Long id, String type, String name, String code, String status) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.code = code;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
