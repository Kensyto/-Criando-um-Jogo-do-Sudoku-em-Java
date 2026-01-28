# Jogo de Sudoku em Java

Este é um jogo de Sudoku completo desenvolvido em Java utilizando a biblioteca Swing para a interface gráfica. O projeto foi estruturado utilizando o Maven para gerenciamento de dependências e automação de compilação.

## Criador
**Kensyto**

## Funcionalidades
- **Grade 9x9**: Dividida em setores de 3x3 com bordas destacadas.
- **Validação em Tempo Real**: Informe números de 1 a 9. O jogo impede a entrada de caracteres inválidos.
- **Verificar Status**: Botão para checar se o tabuleiro possui erros em relação à solução esperada.
- **Finalizar Jogo**: Verifica se o tabuleiro está totalmente preenchido e sem erros.
- **Reiniciar**: Limpa todos os campos que não são fixos para começar de novo.
- **Instruções**: Diálogo com as regras básicas do Sudoku e informações do criador.

## Estrutura do Projeto
- `com.jogo.sudoku.model`: Contém as classes de dados (`Board`, `Space`, `GameStatus`).
- `com.jogo.sudoku.service`: Lógica de inicialização do tabuleiro (`BoardService`).
- `com.jogo.sudoku.ui`: Interface gráfica (`SudokuUI`).
- `com.jogo.sudoku.util`: Configurações de jogo e templates (`GameConfig`).

## Como Compilar e Rodar

### Pré-requisitos
- JDK 17 ou superior
- Apache Maven instalado

### Compilação
No diretório raiz do projeto, execute:
```bash
mvn clean compile
```

### Execução
Para iniciar o jogo:
```bash
mvn exec:java -Dexec.mainClass="com.jogo.sudoku.Main"
```

### Testes
Para rodar os testes unitários:
```bash
mvn test
```

## Desenvolvimento
O código foi escrito seguindo boas práticas de programação, separação de responsabilidades e sem cópia direta de referências externas, garantindo uma implementação original e eficiente.
