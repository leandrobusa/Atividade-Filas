package br.com.ti.chamados.ui;

import br.com.ti.chamados.model.Prioridade;
import br.com.ti.chamados.service.ChamadoService;

import java.util.Scanner;

/**
 * Interface de linha de comando para interação com o sistema de chamados.
 */
public class Menu {

    private final ChamadoService service;
    private final Scanner scanner;

    public Menu(ChamadoService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║      SISTEMA DE CHAMADOS - DEPARTAMENTO DE TI        ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        boolean rodando = true;
        while (rodando) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> registrarChamado();
                case 2 -> service.atenderProximo();
                case 3 -> service.concluirAtendimento();
                case 4 -> service.cancelarAtendimento();
                case 5 -> service.exibirFila();
                case 6 -> service.exibirEmAtendimento();
                case 7 -> service.exibirHistorico();
                case 0 -> {
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    rodando = false;
                }
                default -> System.out.println("\n⚠️  Opção inválida. Tente novamente.");
            }
        }
    }

    private void exibirMenu() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│                   MENU                  │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. Registrar novo chamado               │");
        System.out.println("│  2. Atender próximo chamado              │");
        System.out.println("│  3. Concluir chamado em atendimento      │");
        System.out.println("│  4. Cancelar chamado em atendimento      │");
        System.out.println("│  5. Exibir fila de espera                │");
        System.out.println("│  6. Exibir chamado em atendimento        │");
        System.out.println("│  7. Exibir histórico de chamados         │");
        System.out.println("│  0. Sair                                 │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    private void registrarChamado() {
        System.out.println("\n── NOVO CHAMADO ──────────────────────────");

        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();
        if (titulo.isEmpty()) titulo = "Sem título";

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine().trim();
        if (descricao.isEmpty()) descricao = "Sem descrição";

        System.out.print("Solicitante: ");
        String solicitante = scanner.nextLine().trim();
        if (solicitante.isEmpty()) solicitante = "Anônimo";

        Prioridade prioridade = selecionarPrioridade();
        service.registrarChamado(titulo, descricao, solicitante, prioridade);
    }

    private Prioridade selecionarPrioridade() {
        System.out.println("\nPrioridade:");
        Prioridade[] valores = Prioridade.values();
        for (int i = 0; i < valores.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, valores[i].getDescricao());
        }
        int escolha = lerInteiro("Escolha (1-" + valores.length + "): ");
        if (escolha < 1 || escolha > valores.length) {
            System.out.println("Opção inválida. Usando prioridade Média.");
            return Prioridade.MEDIA;
        }
        return valores[escolha - 1];
    }

    private int lerInteiro(String prompt) {
        System.out.print(prompt);
        try {
            String linha = scanner.nextLine();
            return Integer.parseInt(linha.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
