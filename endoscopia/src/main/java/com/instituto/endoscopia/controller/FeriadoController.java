package com.instituto.endoscopia.controller;

import com.instituto.endoscopia.model.Feriado;
import com.instituto.endoscopia.repository.FeriadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feriados")
public class FeriadoController {
    @Autowired
    private FeriadoRepository feriadoRepository;

    @GetMapping
    public List<Feriado> listarTodos() {
        return feriadoRepository.findAll();
    }

    @PostMapping
    public void guardar(@RequestBody Feriado feriado) {
        feriadoRepository.save(feriado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        feriadoRepository.deleteById(id);
    }

}
