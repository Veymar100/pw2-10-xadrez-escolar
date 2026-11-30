
package br.com.etechoracio.pw2_10_xadrez_escolar.controller;

import br.com.etechoracio.pw2_10_xadrez_escolar.dto.FinalizarPartidaDTO;
import br.com.etechoracio.pw2_10_xadrez_escolar.service.PartidaService;
import br.com.etechoracio.pw2_10_xadrez_escolar.entity.Partida;
import br.com.etechoracio.pw2_10_xadrez_escolar.repository.PartidaRepository;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {

    private final PartidaRepository repository;
    private final PartidaService service;

    public PartidaController(PartidaRepository repository, PartidaService service) {
        this.repository = repository;
        this.service = service;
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
    public ResponseEntity<Partida> inserir(
            @Valid @RequestBody Partida partida) {

        service.validarJogadores(
                partida.getJogadorBrancas(),
                partida.getJogadorNegras()
        );

        service.validarJogadoresDisp(
                partida.getJogadorBrancas(),
                partida.getJogadorNegras()
        );

        service.validarMesaDisp(partida.getMesaNumero());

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

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<Partida> finalizarPartida(
            @PathVariable Long id,
            @Valid @RequestBody FinalizarPartidaDTO dto) {

        Partida partida = service.finalizarPartida(id, dto.vencedor());

        return ResponseEntity.ok(partida);
    }
}
