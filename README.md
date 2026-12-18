# Dudu Grok AI 🤖

Projeto experimental para aproximar o ChatGPT e o Grok em um fluxo de trabalho colaborativo chamado **Modo Dupla**.

## Objetivos

- Conversar com o Grok por meio de uma integração segura.
- Pesquisar e explicar assuntos.
- Comparar respostas do ChatGPT e do Grok.
- Produzir uma resposta conjunta, destacando concordâncias e diferenças.

## Estado atual

🚧 Em desenvolvimento. Esta versão é apenas a estrutura inicial do projeto; ainda não existe conexão ativa com a API da xAI/Grok.

## Arquitetura planejada

1. **Cliente MCP**: expõe ferramentas para o ChatGPT.
2. **Servidor de integração**: recebe solicitações e conversa com a API oficial da xAI.
3. **Modo Dupla**: organiza as respostas dos dois modelos e apresenta uma síntese.

## Segurança

- Nunca coloque chaves de API, senhas ou tokens neste repositório.
- A chave da xAI deverá ser configurada como variável de ambiente secreta no serviço de hospedagem.
- A ativação de uma API paga e qualquer configuração de cobrança devem ser feitas com a ajuda de um responsável.

## Próximos passos

- Criar o servidor de integração MCP.
- Implementar chamadas à API da xAI usando variável de ambiente.
- Criar testes locais com respostas simuladas, sem custo de API.
- Hospedar e validar o endpoint MCP antes de empacotar o plugin do ChatGPT.

## Licença

Ainda não definida.
