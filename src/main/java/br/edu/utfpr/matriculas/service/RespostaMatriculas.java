package br.edu.utfpr.matriculas.service;

import br.edu.utfpr.matriculas.dto.ResultadoMatriculaDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RespostaMatriculas {
    @RabbitListener(queues = "${matricula.fila-resultados}")
    public void receber(ResultadoMatriculaDTO resultado) {
        // Exibe o resultado final após o consumo da segunda fila.
        System.out.printf("Matrícula do aluno %s (RA: %s) processada com status %s.%n",
                resultado.getNome(), resultado.getRa(), resultado.getStatus());
    }
}
