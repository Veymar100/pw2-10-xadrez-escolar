package br.com.etechoracio.pw2_10_xadrez_escolar.controller;

import br.com.etechoracio.pw2_10_xadrez_escolar.entity.Partida;
import br.com.etechoracio.pw2_10_xadrez_escolar.repository.PartidaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {

    private final PartidaRepository repository;
    public PartidaController(PartidaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<Partida>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Partida> buscarPorId(@PathVariable Long id) {
        Optional<Partida> partida = repository.findById(id);

        if (partida.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(partida.get());
    }

    @PostMapping
    public ResponseEntity<Partida> inserir(@RequestBody Partida partida) {
        Partida novaPartida = repository.save(partida);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaPartida);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
