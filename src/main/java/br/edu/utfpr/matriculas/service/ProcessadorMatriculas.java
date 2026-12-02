package br.edu.utfpr.matriculas.service;

import br.edu.utfpr.matriculas.dto.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProcessadorMatriculas {
    private final RabbitTemplate rabbitTemplate;
    private final String exchange;
    private final String routingKey;

    public ProcessadorMatriculas(RabbitTemplate rabbitTemplate,
            @Value("${matricula.exchange}") String exchange,
            @Value("${matricula.routing-resultados}") String routingKey) {
        this.rabbitTemplate = rabbitTemplate;
        this.exchange = exchange;
        this.routingKey = routingKey;
    }

    @RabbitListener(queues = "${matricula.fila-solicitacoes}")
    public void processar(SolicitacaoMatriculaDTO solicitacao) {
        // Rejeita campos nulos, vazios ou compostos apenas por espaços.
        boolean valida = StringUtils.hasText(solicitacao.getRa())
                && StringUtils.hasText(solicitacao.getNome())
                && StringUtils.hasText(solicitacao.getCurso());
        ResultadoMatriculaDTO resultado = new ResultadoMatriculaDTO(
                solicitacao.getRa(), solicitacao.getNome(), solicitacao.getCurso(),
                valida ? "SUCESSO" : "FALHA");
        // Encaminha o resultado à segunda fila usando a exchange existente.
        rabbitTemplate.convertAndSend(exchange, routingKey, resultado);
    }
}
