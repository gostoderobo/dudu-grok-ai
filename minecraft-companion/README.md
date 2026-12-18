# Dudu AI Companion 🤖🐺

Primeira versão do companheiro para servidores Minecraft Java que usam Paper.

## O que esta versão já faz
- Cria um lobo domesticado e vinculado ao jogador que o chamou.
- O lobo acompanha seu dono usando o comportamento nativo do Minecraft.
- Pode esperar no lugar, voltar a seguir, mostrar o estado e ser dispensado.
- O companheiro é leal ao dono: o plugin só permite que o próprio dono controle o seu lobo.

## Comandos
- `/dudu summon` — chamar Dudu.
- `/dudu come` — voltar a acompanhar.
- `/dudu stay` — esperar no lugar.
- `/dudu status` — consultar o estado.
- `/dudu dismiss` — dispensar o companheiro.

## Compilação sem instalar ferramentas no seu computador
O GitHub Actions compila o projeto automaticamente. Abra a aba **Actions**, selecione **Build Dudu AI Companion** e baixe o arquivo `.jar` na seção **Artifacts** quando a execução terminar com sucesso.

Depois, envie o JAR para a pasta `plugins` do servidor Paper e reinicie o servidor. Faça isso com a ajuda de um responsável e mantenha uma cópia de segurança do mundo.

## Compatibilidade
O projeto está preparado para compilar com Java 25 e Paper API 26.4.1. O servidor precisa ser Paper compatível com essa API. Se o painel MineKeep mostrar outra versão ou outro fork, precisamos ajustar a versão antes de instalar.

## O que ainda não existe
Esta é a base jogável, não uma IA autônoma completa. Aprendizado persistente, coleta de itens, decisões próprias e defesa personalizada serão etapas futuras, depois de testar esta base no servidor.
