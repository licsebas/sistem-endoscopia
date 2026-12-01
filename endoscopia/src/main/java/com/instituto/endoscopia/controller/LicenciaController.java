package com.instituto.endoscopia.controller;

import com.instituto.endoscopia.model.Licencia;
import com.instituto.endoscopia.model.SaldoVacaciones;
import com.instituto.endoscopia.repository.LicenciaRepository;
import com.instituto.endoscopia.repository.SaldoVacacionesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/licencias")
public class LicenciaController {

    @Autowired
    private LicenciaRepository licenciaRepository;

    @Autowired
    private SaldoVacacionesRepository saldoVacacionesRepository;

    @GetMapping
    public List<Licencia> todasLasLicencias() {
        return licenciaRepository.findAll();
    }

    @GetMapping("/mis-licencias/{username}")
    public List<Licencia> misLicencias(@PathVariable String username) {
        return licenciaRepository.findByUsername(username);
    }

    @GetMapping("/pendientes")
    public List<Licencia> pendientes() {
        return licenciaRepository.findByEstado("Pendiente");
    }

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitar(@RequestBody Licencia lic) {
        lic.setEstado("Pendiente");
        licenciaRepository.save(lic);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/estado/{id}")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        return licenciaRepository.findById(id).map(lic -> {
            lic.setEstado(estado);
            licenciaRepository.save(lic);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // --- NUEVOS ENDPOINTS PARA SALDOS POR AÑO ---
    @GetMapping("/saldos")
    public List<SaldoVacaciones> obtenerTodosLosSaldos() {
        return saldoVacacionesRepository.findAll();
    }

    @PostMapping("/saldos")
    public ResponseEntity<?> guardarSaldoAnual(@RequestParam String username, @RequestParam int anio, @RequestParam int dias) {
        SaldoVacaciones saldo = saldoVacacionesRepository.findByUsernameAndAnio(username, anio)
                .orElse(new SaldoVacaciones());
        saldo.setUsername(username);
        saldo.setAnio(anio);
        saldo.setDiasTotales(dias);
        saldoVacacionesRepository.save(saldo);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/cobertura/{id}")
    public ResponseEntity<?> resolverCobertura(@PathVariable Long id) {
        return licenciaRepository.findById(id).map(lic -> {
            lic.setCoberturaResuelta(true);
            licenciaRepository.save(lic);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
    // 1. Permite a Gerencia cargar una licencia a nombre de un empleado (ya aprobada y sin certificado obligatorio)
    @PostMapping("/cargar-gerencia")
    public ResponseEntity<?> cargarDesdeGerencia(@RequestBody Licencia lic) {
        lic.setEstado("Aprobada");
        if (lic.getTipo() == null || lic.getTipo().isEmpty()) {
            lic.setTipo("Enfermedad");
        }
        licenciaRepository.save(lic);
        return ResponseEntity.ok().build();
    }

    // 2. Permite subir o actualizar el certificado médico al día siguiente
    @PutMapping("/certificado/{id}")
    public ResponseEntity<?> subirCertificado(@PathVariable Long id, @RequestBody Licencia datosCert) {
        return licenciaRepository.findById(id).map(lic -> {
            lic.setCertificadoNombre(datosCert.getCertificadoNombre());
            lic.setCertificadoData(datosCert.getCertificadoData());
            licenciaRepository.save(lic);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLicencia(@PathVariable Long id) {
        if (!licenciaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        licenciaRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }






}