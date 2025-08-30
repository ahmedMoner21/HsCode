package com.HSCODE.HsCode.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "hscode")
public class HsCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "hscode_number", nullable = false, unique = true)
    private Double hsCode;  // renamed for consistency


    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    public HsCode() {}

    public HsCode(Double hsCode, String name, String description){
        this.hsCode = hsCode;
        this.name = name;
        this.description = description;
    }

    public Double getHsCode() {
        return hsCode;
    }

    public void setHsCode(Double hsCode) {
        this.hsCode = hsCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
