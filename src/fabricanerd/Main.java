package fabricanerd;

import fabricanerd.impressao.ImpressaoFDM;
import fabricanerd.impressao.ImpressaoResina;
import fabricanerd.impressao.ProcessoImpressao;

/**
 * Classe Main — Demonstração do Padrão Template Method
 *
 * Evidencia que:
 *   1. A SEQUÊNCIA do algoritmo é sempre a mesma (definida em executarProducao).
 *   2. Os COMPORTAMENTOS dos passos variam conforme a tecnologia.
 *   3. O HOOK é opcional: ativo na Resina, silencioso no FDM.
 *
 * FabricaNerdBR — Sistema de Gestão de Produção Aditiva v2.0
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("  FABRICANERD — GESTÃO DE PRODUÇÃO ADITIVA v2.0  ");
        System.out.println("  Padrão de Projeto: Template Method              ");
        System.out.println("=================================================\n");

        // ── CENÁRIO 1: Miniatura de Funko Pop em Resina ───────────────────────
        System.out.println(">>> ORDEM #001 — Funko Pop Naruto (Alta Fidelidade / Resina)");
        System.out.println("    Tecnologia: MSLA | Material: Resina Cinza ABS-Like");
        System.out.println("─".repeat(50));

        ProcessoImpressao ordemResina = new ImpressaoResina(
                "Cinza ABS-Like (Elegoo)",
                true   // requer inspeção óptica — hook ATIVADO
        );
        ordemResina.executarProducao();

        // ── CENÁRIO 2: Case para Raspberry Pi em FDM ─────────────────────────
        System.out.println(">>> ORDEM #002 — Case Raspberry Pi 5 (Funcional / FDM)");
        System.out.println("    Tecnologia: FDM | Material: PETG Preto");
        System.out.println("─".repeat(50));

        ProcessoImpressao ordemFDM = new ImpressaoFDM(
                "PETG Preto (Bambu Lab)",
                240.0, // temperatura do bico para PETG
                true   // possui suportes internos complexos
        );
        ordemFDM.executarProducao();

        // ── CENÁRIO 3: Protótipo simples em FDM sem hook ──────────────────────
        System.out.println(">>> ORDEM #003 — Suporte de Parede Simples (Rápido / FDM)");
        System.out.println("    Tecnologia: FDM | Material: PLA+ Branco — sem suportes");
        System.out.println("─".repeat(50));

        ProcessoImpressao ordemFDMSimples = new ImpressaoFDM(
                "PLA+ Branco (Generic)",
                215.0,
                false  // suportes simples — hook permanece silencioso
        );
        ordemFDMSimples.executarProducao();

        // ── Síntese do padrão ─────────────────────────────────────────────────
        System.out.println("=================================================");
        System.out.println("  ANÁLISE DO PADRÃO TEMPLATE METHOD              ");
        System.out.println("=================================================");
        System.out.println("  ✔ Sequência FIXA em executarProducao() [final]");
        System.out.println("  ✔ Passos VARIÁVEIS: imprimir() e posProcessar()");
        System.out.println("  ✔ Hook OPCIONAL: controleQualidade()");
        System.out.println("     → ImpressaoResina: hook ATIVADO (inspeção óptica)");
        System.out.println("     → ImpressaoFDM:    hook SILENCIOSO (no-op herdado)");
        System.out.println("  ✔ Polimorfismo via referência ProcessoImpressao");
        System.out.println("=================================================");
    }
}
