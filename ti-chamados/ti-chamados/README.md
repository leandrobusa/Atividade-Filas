# Sistema de Fila de Chamados - Departamento de TI

Sistema de gerenciamento de chamados com suporte a prioridades, implementado em Java puro com estrutura de dados de fila encadeada.

## Requisitos

- Java 17+ (recomendado Java 21)
- Maven 3.6+
- IntelliJ IDEA (recomendado)

## Como Executar

### Via IntelliJ IDEA
1. Clone o repositório: `git clone <url>`
2. Abra o projeto no IntelliJ IDEA (`File > Open`)
3. Aguarde a indexação do Maven
4. Abra `src/main/java/br/com/ti/chamados/Main.java`
5. Clique em Run ▶️

### Via Terminal
```bash
git clone <url>
cd ti-chamados
mvn compile
mvn exec:java -Dexec.mainClass="br.com.ti.chamados.Main"
```

## Estrutura do Projeto

```
src/main/java/br/com/ti/chamados/
├── Main.java                        # Ponto de entrada
├── model/
│   ├── Chamado.java                 # Entidade chamado
│   ├── Prioridade.java              # Enum de prioridades
│   └── StatusChamado.java           # Enum de status
├── queue/
│   ├── Queue.java                   # Interface genérica da fila
│   ├── Node.java                    # Nó da lista encadeada
│   ├── LinkedQueue.java             # Fila FIFO encadeada
│   └── PriorityLinkedQueue.java     # Fila com prioridade (sem PriorityQueue do Java)
├── service/
│   └── ChamadoService.java          # Lógica de negócio
└── ui/
    └── Menu.java                    # Interface de linha de comando
```

## Funcionamento

A `PriorityLinkedQueue` mantém **4 filas internas** — uma por nível de prioridade (Crítica, Alta, Média, Baixa). Ao desenfileirar, verifica-se da maior para a menor prioridade até encontrar uma fila não vazia. Dentro de cada prioridade, a ordem de criação é preservada (FIFO).

**Prioridades:** Crítica > Alta > Média > Baixa
