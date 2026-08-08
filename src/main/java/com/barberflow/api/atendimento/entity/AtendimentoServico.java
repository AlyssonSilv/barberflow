package com.barberflow.api.atendimento.entity;

import com.barberflow.api.servico.entity.Servico;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "atendimento_servicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class AtendimentoServico {

    @EmbeddedId
    private AtendimentoServicoId id = new AtendimentoServicoId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("atendimentoId") // Mapeia o ID embutido
    @JoinColumn(name = "atendimento_id")
    private Atendimento atendimento;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("servicoId") // Mapeia o ID embutido
    @JoinColumn(name = "servico_id")
    private Servico servico;

    @Column(name = "preco_cobrado", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoCobrado;
}