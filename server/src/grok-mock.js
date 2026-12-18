export function createMockReply(question) {
  const cleanQuestion = String(question ?? "").trim();

  if (!cleanQuestion) {
    throw new Error("Escreva uma pergunta antes de enviar.");
  }

  return {
    provider: "mock",
    simulated: true,
    answer:
      "Esta é uma resposta simulada do Dudu Grok AI. A conexão real com o Grok ainda não foi configurada. " +
      "Sua pergunta foi: " + cleanQuestion
  };
}
