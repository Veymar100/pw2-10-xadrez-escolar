package br.com.etechoracio.pw2_10_xadrez_escolar.repository;

import br.com.etechoracio.pw2_10_xadrez_escolar.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaRepository extends JpaRepository<Partida, Long> {

    boolean existsByMesaNumero(Integer mesaNumero);

    boolean existsByJogadorBrancasOrJogadorNegras(
            String jogadorBrancas,
            String jogadorNegras
    );
}
