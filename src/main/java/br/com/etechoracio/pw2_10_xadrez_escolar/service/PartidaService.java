package br.com.etechoracio.pw2_10_xadrez_escolar.service;

import br.com.etechoracio.pw2_10_xadrez_escolar.entity.Partida;
import br.com.etechoracio.pw2_10_xadrez_escolar.enums.VencedorEnum;
import br.com.etechoracio.pw2_10_xadrez_escolar.repository.PartidaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartidaService {

    private final PartidaRepository repository;

    public PartidaService(PartidaRepository repository) {
        this.repository = repository;
    }

    public Partida finalizarPartida(Long id, VencedorEnum vencedor) {

        Partida partida = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partida não encontrada"));

        if (partida.getVencedor() != VencedorEnum.PENDENTE) {
            throw new RuntimeException("Partida já finalizada");
        }

        partida.setVencedor(vencedor);

        return repository.save(partida);
    }

    public void validarJogadores(String jogadorBrancas, String jogadorNegras) {

        if (jogadorBrancas.equalsIgnoreCase(jogadorNegras)) {
            throw new RuntimeException(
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

                throw new RuntimeException(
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
                throw new RuntimeException(
                        "Essa mesa já está ocupada por uma partida em andamento"
                );
            }
        }
    }
}