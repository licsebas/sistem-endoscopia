package com.instituto.endoscopia.controller;

import com.instituto.endoscopia.model.Proveedor;
import com.instituto.endoscopia.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ProveedorController {

    @Autowired
    private ProveedorRepository proveedorRepository;

    // Obtener la lista de proveedores
    @GetMapping
    public List<Proveedor> obtenerTodos() {
        return proveedorRepository.findAll();
    }

    // Guardar o actualizar un proveedor
    @PostMapping
    public Proveedor guardar(@RequestBody Proveedor proveedor) {
        if (proveedor.getActivo() == null) proveedor.setActivo(true);
        return proveedorRepository.save(proveedor);
    }

    // Suspender o Activar un proveedor
    @PostMapping("/estado/{id}")
    public void cambiarEstado(@PathVariable Long id) {
        proveedorRepository.findById(id).ifPresent(p -> {
            p.setActivo(!p.getActivo());
            proveedorRepository.save(p);
        });
    }
    @PutMapping("/editar/{id}")
    public ResponseEntity<?> editarProveedor(@PathVariable Long id, @RequestBody Proveedor proveedorActualizado) {
        return proveedorRepository.findById(id).map(p -> {
            p.setNombre(proveedorActualizado.getNombre());
            p.setCuit(proveedorActualizado.getCuit());
            p.setContacto(proveedorActualizado.getContacto());
            p.setTelefono(proveedorActualizado.getTelefono());
            p.setEmail(proveedorActualizado.getEmail());
            // Si tu base de datos tiene ciudad y direccion, las incluimos:
            if(proveedorActualizado.getCiudad() != null) p.setCiudad(proveedorActualizado.getCiudad());
            if(proveedorActualizado.getDireccion() != null) p.setDireccion(proveedorActualizado.getDireccion());

            proveedorRepository.save(p);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProveedor(@PathVariable Long id) {
        try {
            proveedorRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            // Capturamos el error si la base de datos rechaza el borrado (ej. si el proveedor ya tiene facturas)
            return ResponseEntity.status(HttpStatus.CONFLICT).body("No se puede eliminar porque tiene historial asociado.");
        }
    }







}