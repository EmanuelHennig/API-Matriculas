# Trabalho Prático 3 - Matrículas

API REST desenvolvida com Spring Boot 2.7.18, Java 8 e RabbitMQ.

## Integrantes

- Emanuel de Souza Hennig
- Guilherme Lago

## Objetivo

Desenvolver uma aplicação que utilize comunicação assíncrona
por meio do RabbitMQ para processar solicitações de matrícula
de estudantes.

## Tecnologias utilizadas

- Java 8
- Spring Boot
- Spring Web
- Spring AMQP
- RabbitMQ (CloudAMQP)
- Maven

## Como executar

É necessário possuir o Java e o Maven instalados.

Configure as variáveis de ambiente no terminal PowerShell:

```powershell
$env:ALUNO_RA = "SEU_RA"
$env:CLOUDAMQP_PASSWORD = "SENHA_FORNECIDA_PELO_PROFESSOR"
```

Execute a aplicação:

```powershell
mvn spring-boot:run
```

## Endpoint

**POST** `http://localhost:8080/matriculas`

### Exemplo de requisição

```json
{
    "ra": "123456",
    "nome": "João da Silva",
    "curso": "Engenharia de Software"
}
```

A requisição retorna HTTP `202 Accepted` e é processada
de forma assíncrona pelo RabbitMQ.

## Regras de validação

- SUCESSO: todos os campos estão preenchidos.
- FALHA: pelo menos um campo está nulo, vazio ou contém
  apenas espaços.

## Resultado

O resultado do processamento é exibido no console da aplicação.

Exemplo:

```text
Matrícula do aluno João da Silva (RA: 123456) processada com status SUCESSO.
```
