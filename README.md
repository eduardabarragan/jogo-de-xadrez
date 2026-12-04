# Jogo de Xadrez ♟️

Projeto acadêmico desenvolvido em Java para a implementação de um jogo de xadrez com interface gráfica, aplicando conceitos de Programação Orientada a Objetos.

A aplicação permite realizar partidas entre dois jogadores, com representação visual do tabuleiro e das peças, organização da lógica do jogo e validação dos movimentos.

## Tecnologias utilizadas

- **Java 17**
- **Java Swing:** desenvolvimento da interface gráfica.
- **Java AWT:** recursos gráficos e elementos da interface.

## Funcionalidades e implementação

- Representação gráfica do tabuleiro de xadrez.
- Implementação das peças: Rei, Dama, Torre, Bispo, Cavalo e Peão.
- Organização das regras de movimentação em classes específicas para cada peça.
- Validação dos movimentos realizados no tabuleiro.
- Tratamento de movimentos não permitidos por meio de exceções personalizadas.
- Separação entre a lógica do jogo, a interface gráfica e o controle das interações.

## Interface do jogo

Algumas capturas de tela da aplicação em execução:

\<table>   \<tr>     \<td align="center">       \<img src="images/tela_inicial.png" width="220" alt="Tela inicial do jogo"/>       \<br/>       Tela inicial     \</td>     \<td align="center">       \<img src="images/partida.png" width="220" alt="Partida de xadrez"/>       \<br/>       Partida em andamento     \</td>   \</tr>   \<tr>     \<td align="center">       \<img src="images/msg_erro.png" width="220" alt="Mensagem de erro"/>       \<br/>       Mensagem de erro     \</td>     \<td align="center">       \<img src="images/msg_reiniciar_jogo.png" width="220" alt="Mensagem para reiniciar o jogo"/>       \<br/>       Reiniciar jogo     \</td>   \</tr>   \<tr>     \<td colspan="2" align="center">       \<img src="images/msg_vencedor.png" width="220" alt="Mensagem de vencedor"/>       \<br/>       Mensagem de vencedor     \</td>   \</tr> \</table>

## Como executar o projeto

### Pré-requisitos

- JDK 17 ou superior.
- Terminal ou ambiente de desenvolvimento Java.

### 1. Clonar o repositório

```bash
git clone https://github.com/eduardabarragan/jogo-de-xadrez.git
cd jogo-de-xadrez
```

### 2. Compilar o projeto

No Linux ou macOS, execute:

```bash
mkdir -p bin

javac --release 17 -encoding UTF-8 -d bin $(find controller main tabuleiro view -name "*.java")
```

### 3. Copiar as imagens das peças

As imagens utilizadas pela interface precisam estar disponíveis no classpath da aplicação.

```bash
mkdir -p bin/view
cp -r view/images bin/view/
```

### 4. Executar o jogo

```bash
java -cp bin main.Main
```

Após a execução, a interface gráfica do jogo será inicializada.

## Desenvolvimento

Projeto acadêmico desenvolvido durante a graduação em Ciência da Computação, com foco na aplicação prática de conceitos de Programação Orientada a Objetos, estruturação de classes, lógica de programação e desenvolvimento de interfaces gráficas em Java.
