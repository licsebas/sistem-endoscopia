package com.instituto.endoscopia.model;

import jakarta.persistence.*;

@Entity
public class Licencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    // Cambiamos LocalDate por String para evitar bloqueos del servidor
    private String fechaInicio;
    private String fechaFin;

    private int diasDescontados;
    private String estado;
    private int periodoAnio;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public int getDiasDescontados() { return diasDescontados; }
    public void setDiasDescontados(int diasDescontados) { this.diasDescontados = diasDescontados; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getPeriodoAnio() { return periodoAnio; }
    public void setPeriodoAnio(int periodoAnio) { this.periodoAnio = periodoAnio; }

    // Usamos Boolean con mayúscula para evitar errores en registros viejos
    private Boolean coberturaResuelta = false;

    public Boolean getCoberturaResuelta() { return coberturaResuelta; }
    public void setCoberturaResuelta(Boolean coberturaResuelta) { this.coberturaResuelta = coberturaResuelta; }

    private String tipo = "Vacaciones"; // "Vacaciones", "Enfermedad", "Licencia Especial"
    private String motivo;              // Ej: "Gripe", "Turno médico", "Estudio"
    private String certificadoNombre;   // Nombre del archivo (ej: certificado.pdf)

    @Column(columnDefinition = "TEXT")
    private String certificadoData;     // El archivo (imagen o PDF) guardado en Base64

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getCertificadoNombre() { return certificadoNombre; }
    public void setCertificadoNombre(String certificadoNombre) { this.certificadoNombre = certificadoNombre; }

    public String getCertificadoData() { return certificadoData; }
    public void setCertificadoData(String certificadoData) { this.certificadoData = certificadoData; }
}