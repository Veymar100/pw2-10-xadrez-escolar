package br.com.etechoracio.pw2_10_xadrez_escolar.entity;

import br.com.etechoracio.pw2_10_xadrez_escolar.enums.VencedorEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Partida")
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(value = 1)
    @Column(name = "mesaNumero", nullable = false)
    private Integer mesaNumero;

    @NotBlank
    @Column(name = "jogadorBrancas", nullable = false)
    private String jogadorBrancas;

    @NotBlank
    @Column(name = "jogadorNegras", nullable = false)
    private String jogadorNegras;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "vencedor", nullable = false)
    private VencedorEnum vencedor;

    @NotNull
    @Min(value = 1)
    @Column(name = "tempoGastoMinutos", nullable = false)
    private Integer tempoGastoMinutos;

    @NotNull
    @Column(name = "finalizada", nullable = false)
    private Boolean finalizada;
}
