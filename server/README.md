# Servidor local — Dudu Grok AI

Esta primeira versão é um **protótipo simulado**. Ela ainda não se conecta ao Grok nem ao ChatGPT.

## Requisitos
- Node.js 20 ou superior.

## Executar no Windows
1. Abra o terminal dentro da pasta `server`.
2. Execute `npm start`.
3. Abra http://127.0.0.1:3000 para verificar o estado.

## Testar uma pergunta
No PowerShell, execute:

```powershell
Invoke-RestMethod -Uri http://127.0.0.1:3000/api/chat -Method Post -ContentType "application/json" -Body '{"message":"Olá, Dudu Grok AI!"}'
```

A resposta informa `"simulated": true`. Isso deixa claro que é apenas um teste, não uma resposta do Grok real.

## Próxima etapa
Depois de testar o protótipo, preparar a integração oficial com a API xAI e um servidor MCP remoto. A chave da API deve ficar em variável secreta no serviço de hospedagem, nunca no GitHub. Configuração de conta e cobrança deve ser feita com um responsável.
