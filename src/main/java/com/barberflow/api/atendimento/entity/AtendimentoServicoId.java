package com.barberflow.api.atendimento.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class AtendimentoServicoId implements Serializable {

    @Column(name = "atendimento_id")
    private Long atendimentoId;

    @Column(name = "servico_id")
    private Long servicoId;
}