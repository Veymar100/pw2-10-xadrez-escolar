
package br.com.etechoracio.pw2_10_xadrez_escolar.service;

import br.com.etechoracio.pw2_10_xadrez_escolar.entity.Partida;
import br.com.etechoracio.pw2_10_xadrez_escolar.enums.VencedorEnum;
import br.com.etechoracio.pw2_10_xadrez_escolar.repository.PartidaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PartidaService {

    private final PartidaRepository repository;

    public PartidaService(PartidaRepository repository) {
        this.repository = repository;
    }

    public Partida finalizarPartida(Long id, VencedorEnum vencedor) {

        Partida partida = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Partida não encontrada"
                ));

        if (partida.getVencedor() != VencedorEnum.PENDENTE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Partida já finalizada"
            );
        }

        if (vencedor == null || vencedor == VencedorEnum.PENDENTE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Informe um vencedor válido"
            );
        }

        partida.setVencedor(vencedor);
        partida.setFinalizada(true);

        return repository.save(partida);
    }

    public void validarJogadores(String jogadorBrancas, String jogadorNegras) {

        if (jogadorBrancas.equalsIgnoreCase(jogadorNegras)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Um jogador não pode jogar contra ele mesmo"
            );
        }
    }

    public void validarJogadoresDisp(
            String jogadorBrancas,
            String jogadorNegras) {

        List<Partida> partidas = repository.findAll();

        for (Partida partida : partidas) {

            if (partida.getVencedor() != VencedorEnum.PENDENTE) {
                continue;
            }

            String brancas = partida.getJogadorBrancas();
            String negras = partida.getJogadorNegras();

            if (jogadorBrancas.equalsIgnoreCase(brancas)
                    || jogadorBrancas.equalsIgnoreCase(negras)
                    || jogadorNegras.equalsIgnoreCase(brancas)
                    || jogadorNegras.equalsIgnoreCase(negras)) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Um dos jogadores já está em outra partida em andamento"
                );
            }
        }
    }

    public void validarMesaDisp(Integer mesaNumero) {

        List<Partida> partidas = repository.findAll();

        for (Partida partida : partidas) {

            if (partida.getVencedor() != VencedorEnum.PENDENTE) {
                continue;
            }

            if (partida.getMesaNumero().equals(mesaNumero)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Essa mesa já está ocupada por uma partida em andamento"
                );
            }
        }
    }
}
