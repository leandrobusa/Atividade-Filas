package br.com.ti.chamados;

import br.com.ti.chamados.model.Prioridade;
import br.com.ti.chamados.service.ChamadoService;
import br.com.ti.chamados.ui.Menu;

/**
 * Ponto de entrada do Sistema de Chamados de TI.
 *
 * <p>Demonstra automaticamente o funcionamento da fila com prioridade,
 * seguido da abertura do menu interativo para uso manual.</p>
 */
public class Main {

    public static void main(String[] args) {
        ChamadoService service = new ChamadoService();

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║         DEMONSTRAÇÃO AUTOMÁTICA DO SISTEMA           ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("\nRegistrando chamados em ordem variada de prioridade...");

        // Registra chamados em ordem não prioritária para demonstrar o ordenamento
        service.registrarChamado(
                "Impressora offline",
                "Impressora do 3º andar não responde",
                "Carlos Oliveira",
                Prioridade.BAIXA);

        service.registrarChamado(
                "Servidor fora do ar",
                "Servidor de produção não responde desde às 08h",
                "Maria Silva",
                Prioridade.CRITICA);

        service.registrarChamado(
                "Lentidão no sistema",
                "ERP está lento para todos os usuários",
                "João Santos",
                Prioridade.ALTA);

        service.registrarChamado(
                "Email não envia",
                "Usuário não consegue enviar emails externos",
                "Ana Costa",
                Prioridade.MEDIA);

        service.registrarChamado(
                "Invasão detectada",
                "Alerta de segurança: acesso suspeito ao banco de dados",
                "Rafael Lima",
                Prioridade.CRITICA);

        service.registrarChamado(
                "VPN instável",
                "Colaboradores remotos perdendo conexão",
                "Patrícia Mendes",
                Prioridade.ALTA);

        service.registrarChamado(
                "Sem acesso à internet",
                "Setor financeiro sem acesso à internet",
                "Fernando Souza",
                Prioridade.MEDIA);

        // Exibe a fila ordenada
        service.exibirFila();

        System.out.println("\n\nSimulando atendimento dos 3 primeiros chamados...\n");

        // Atende e conclui 3 chamados
        for (int i = 0; i < 3; i++) {
            service.atenderProximo();
            System.out.println();
            service.concluirAtendimento();
            System.out.println();
        }

        // Exibe estado atual
        service.exibirFila();
        service.exibirHistorico();

        // Menu interativo
        System.out.println("\n\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║              MODO INTERATIVO ATIVO                  ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        Menu menu = new Menu(service);
        menu.iniciar();
    }
}
