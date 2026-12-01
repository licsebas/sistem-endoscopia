package com.instituto.endoscopia.controller;

import com.instituto.endoscopia.model.*;
import com.instituto.endoscopia.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/gases")
@CrossOrigin(origins = "*")
public class GasController {

    @Autowired
    private ConteoGasRepository conteoGasRepository;

    @Autowired
    private CompraGasRepository compraGasRepository;

    @Autowired
    private StockGasInicialRepository stockGasInicialRepository;

    @Autowired
    private ConsumoGasRepository consumoGasRepository;

    // --- 1. CONTEO VISUAL DE SALA ---
    @GetMapping("/conteo")
    public List<ConteoGas> obtenerConteos() {
        return conteoGasRepository.findAll();
    }

    @PostMapping("/conteo")
    public ConteoGas guardarConteo(@RequestBody ConteoGas conteo) {
        return conteoGasRepository.save(conteo);
    }

    // --- 2. COMPRAS Y REMITOS ---
    @GetMapping("/compras")
    public List<CompraGas> obtenerCompras() {
        return compraGasRepository.findAll();
    }

    @PostMapping("/compras")
    public CompraGas guardarCompra(@RequestBody CompraGas compra) {
        return compraGasRepository.save(compra);
    }

    @DeleteMapping("/compras/{id}")
    public ResponseEntity<?> eliminarCompra(@PathVariable Long id) {
        if (!compraGasRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        compraGasRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // --- 3. STOCK INICIAL ---
    @GetMapping("/stock-inicial")
    public List<StockGasInicial> obtenerStocksIniciales() {
        return stockGasInicialRepository.findAll();
    }

    @PostMapping("/stock-inicial")
    public ResponseEntity<?> guardarStockInicial(@RequestBody StockGasInicial stock) {
        if (stock.getMes() == null || stock.getGas() == null) {
            return ResponseEntity.badRequest().body("Faltan el período o el tipo de gas.");
        }
        boolean yaExiste = stockGasInicialRepository.findAll().stream()
                .anyMatch(s -> s.getMes() != null && s.getGas() != null
                        && s.getMes().equals(stock.getMes())
                        && s.getGas().equalsIgnoreCase(stock.getGas()));

        if (yaExiste) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un Stock Inicial para " + stock.getGas() + " en el período " + stock.getMes() + ". Elimínalo primero si deseas corregirlo.");
        }
        return ResponseEntity.ok(stockGasInicialRepository.save(stock));
    }

    @DeleteMapping("/stock-inicial/{id}")
    public ResponseEntity<?> eliminarStockInicial(@PathVariable Long id) {
        if (!stockGasInicialRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        stockGasInicialRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // --- 4. HISTORIAL DE CONSUMOS ---
    @GetMapping("/consumo-historial")
    public List<ConsumoGas> obtenerConsumos() {
        return consumoGasRepository.findAll().stream()
                .filter(c -> c.getGas() != null && !c.getGas().isBlank())
                .toList();
    }

    @PostMapping("/consumo-historial")
    public ResponseEntity<?> guardarConsumo(@RequestBody ConsumoGas consumo) {
        if (consumo.getMes() == null || consumo.getGas() == null) {
            return ResponseEntity.badRequest().body("Faltan el período o el tipo de gas.");
        }
        boolean yaExiste = consumoGasRepository.findAll().stream()
                .anyMatch(c -> c.getMes() != null && c.getGas() != null
                        && c.getMes().equals(consumo.getMes())
                        && c.getGas().equalsIgnoreCase(consumo.getGas()));

        if (yaExiste) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un consumo mensual guardado para " + consumo.getGas() + " en el período " + consumo.getMes() + ". Elimínalo primero si deseas recalcularlo.");
        }
        return ResponseEntity.ok(consumoGasRepository.save(consumo));
    }

    @DeleteMapping("/consumo-historial/{id}")
    public ResponseEntity<?> eliminarConsumo(@PathVariable Long id) {
        if (!consumoGasRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        consumoGasRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}