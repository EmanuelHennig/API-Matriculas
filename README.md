# Trabalho Prático 3 — Matrículas

API REST com Spring Boot 2.7.18, Java 8 e RabbitMQ. A versão foi escolhida para compatibilidade com Java 8 (linha legada, adequada ao exercício, não recomendada para novos sistemas de produção).

## Executar no Windows (PowerShell)

Instale Java e Maven e confirme com `java -version` e `mvn -version`.
Abra a pasta que contém o pom.xml no VS Code. No terminal:

```powershell
$env:ALUNO_RA = 'SEU_RA'
$env:CLOUDAMQP_URL = 'URI_AMQP_OU_AMQPS_DO_MOODLE'
mvn clean test
mvn spring-boot:run
```

Substitua os valores pelos dados reais. A URI deve incluir usuário, senha, host, porta (se fornecida) e virtual host. Não publique credenciais. O RA da variável identifica suas filas, não necessariamente o estudante do JSON. A exchange e as filas não são declaradas pela aplicação.

## Testar no Postman

POST http://localhost:8080/matriculas — Body > raw > JSON.

Caso válido:
```json
{"ra":"123456","nome":"João da Silva","curso":"Engenharia de Software"}
```
Caso inválido:
```json
{"ra":"123456","nome":"João da Silva","curso":""}
```

Ambos devem retornar HTTP 202 Accepted (corpo vazio). A validação é assíncrona; o resultado esperado aparece no console:

```
Matrícula do aluno João da Silva (RA: 123456) processada com status SUCESSO.
Matrícula do aluno João da Silva (RA: 123456) processada com status FALHA.
```

## Evidências para entrega

Capture o Postman com o JSON válido e HTTP 202, o JSON inválido e HTTP 202, e o terminal com os dois resultados. Não exponha a URI ou senha. As filas podem aparecer vazias no painel porque os consumidores retiram as mensagens rapidamente.

Os testes unitários usam um RabbitTemplate simulado, sem conexão externa. O fluxo real precisa ser testado com o CloudAMQP do professor. Os exemplos de saída acima são esperados, não evidências de execução.
