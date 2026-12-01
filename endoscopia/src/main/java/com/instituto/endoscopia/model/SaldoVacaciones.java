package com.instituto.endoscopia.model;

import jakarta.persistence.*;

@Entity
public class SaldoVacaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private int anio;
    private int diasTotales;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public int getDiasTotales() { return diasTotales; }
    public void setDiasTotales(int diasTotales) { this.diasTotales = diasTotales; }
}