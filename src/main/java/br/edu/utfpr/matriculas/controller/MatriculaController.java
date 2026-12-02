package br.edu.utfpr.matriculas.controller;

import br.edu.utfpr.matriculas.dto.SolicitacaoMatriculaDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {
    private final RabbitTemplate rabbitTemplate;
    private final String exchange;
    private final String routingKey;

    public MatriculaController(RabbitTemplate rabbitTemplate,
            @Value("${matricula.exchange}") String exchange,
            @Value("${matricula.routing-solicitacoes}") String routingKey) {
        this.rabbitTemplate = rabbitTemplate;
        this.exchange = exchange;
        this.routingKey = routingKey;
    }

    @PostMapping
    public ResponseEntity<Void> solicitar(@RequestBody SolicitacaoMatriculaDTO solicitacao) {
        // Publica sem aguardar a validação da matrícula pelo consumidor.
        rabbitTemplate.convertAndSend(exchange, routingKey, solicitacao);
        return ResponseEntity.accepted().build();
    }
}
