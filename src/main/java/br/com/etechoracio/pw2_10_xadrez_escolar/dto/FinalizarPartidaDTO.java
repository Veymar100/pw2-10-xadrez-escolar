
package br.com.etechoracio.pw2_10_xadrez_escolar.dto;

import br.com.etechoracio.pw2_10_xadrez_escolar.enums.VencedorEnum;
import jakarta.validation.constraints.NotNull;

public record FinalizarPartidaDTO(@NotNull VencedorEnum vencedor) {
}
