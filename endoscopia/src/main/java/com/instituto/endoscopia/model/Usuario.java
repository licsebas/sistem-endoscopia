package com.instituto.endoscopia.model;

import jakarta.persistence.*;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "dias_vacaciones_totales", columnDefinition = "integer default 14")
    private int diasVacacionesTotales = 14;

    public int getDiasVacacionesTotales() { return diasVacacionesTotales; }
    public void setDiasVacacionesTotales(int diasVacacionesTotales) { this.diasVacacionesTotales = diasVacacionesTotales; }


    // Datos de la cuenta
    private String username;
    private String password;
    private String rol;
    private Boolean activo = true;

    // Datos Personales (Legajo Digital)
    private String nombreReal;
    private String apellido;
    private String dni;
    private String sexo;
    private String fechaNacimiento;


    // Contacto y Ubicación
    private String telefono;
    private String email;
    private String pais;
    private String provincia;
    private String ciudad;
    private String direccion;

    public Usuario() {}

    // GETTERS Y SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public String getNombreReal() { return nombreReal; }
    public void setNombreReal(String nombreReal) { this.nombreReal = nombreReal; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Column(name = "turno_horario")
    private String turnoHorario = "Sin definir";

    public String getTurnoHorario() { return turnoHorario; }
    public void setTurnoHorario(String turnoHorario) { this.turnoHorario = turnoHorario; }
    private String accesos = "control,tareas,inventario,oxigeno,licencias";

    public String getAccesos() { return accesos; }
    public void setAccesos(String accesos) { this.accesos = accesos; }

}