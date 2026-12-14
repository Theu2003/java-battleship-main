# Batalha Naval

Projeto acadêmico de Batalha Naval desenvolvido em Java, com interface gráfica Swing. A tela `TelaBatalha.form` foi criada para uso com o Swing UI Designer do IntelliJ IDEA.

## Como executar

1. Abra o projeto no IntelliJ IDEA e configure um JDK 25.
2. Na classe `org.example.Main`, execute `main`.
3. Para definir o limite de jogadas de cada jogador, informe um número inteiro de 1 a 100 em **Run > Edit Configurations > Program arguments**. Sem argumento, o limite é 10.

## Como jogar

- Clique em uma célula do tabuleiro do computador para atacar.
- `X` indica um navio atingido; `●` indica um tiro na água.
- O computador responde automaticamente. O tabuleiro dele mantém escondidas as posições ainda não atacadas.
- Ao terminar o limite de jogadas, vence quem tiver mais acertos. Use **Novo jogo** para iniciar outra partida.
