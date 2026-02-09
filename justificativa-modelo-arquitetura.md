A escolha de monolito modular em camadas se justifica assim:

Desempenho: tudo no mesmo processo reduz latencia de chamadas entre modulos e evita overhead de rede; para um unico hotel, o volume de transacoes nao exige distribuicao.
Escalabilidade: embora seja um monolito, pode escalar horizontalmente com replicacao da aplicacao e banco; a modularizacao facilita extrair um servico (ex: reservas) se o volume crescer.
Manutencao: camadas claras (apresentacao, aplicacao, dominio, infraestrutura) reduzem acoplamento, facilitam testes e evolucao; um unico deploy simplifica operacao e suporte.
Se quiser, posso registrar essa justificativa em um arquivo (ex: modelo-arquitetura.md) ou detalhar metricas alvo de desempenho.

