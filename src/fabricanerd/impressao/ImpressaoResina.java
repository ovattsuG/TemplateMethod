package fabricanerd.impressao;

/**
 * Subclasse Concreta — Impressão por Resina (SLA/MSLA)
 *
 * Implementa os passos variáveis do fluxo de produção para
 * tecnologia de fotopolimerização por resina líquida.
 *
 * Tecnologia: MSLA (Masked Stereolithography) — Elegoo Saturn 3 Ultra
 * Aplicação: Miniaturas, Funkos Pop, peças de alta fidelidade
 */
public class ImpressaoResina extends ProcessoImpressao {

    private final String corResina;
    private final boolean necessitaInspecaoOtica;

    /**
     * @param corResina            cor/tipo da resina utilizada (ex: "Cinza ABS-Like")
     * @param necessitaInspecaoOtica ativa o hook de controle de qualidade óptico
     */
    public ImpressaoResina(String corResina, boolean necessitaInspecaoOtica) {
        this.corResina = corResina;
        this.necessitaInspecaoOtica = necessitaInspecaoOtica;
    }

    // ─────────────────────────────────────────────────────────
    // PASSO ABSTRATO 2 — Implementação específica de Resina
    // ─────────────────────────────────────────────────────────

    /**
     * Processo de impressão por fotopolimerização com LCD mascarado.
     * Camadas ultra-finas curadas por luz UV através de uma tela LCD.
     */
    @Override
    protected void imprimir() {
        System.out.println("[PASSO 2] ► Iniciando impressão por RESINA (MSLA)...");
        System.out.printf ("          • Resina carregada: %s%n", corResina);
        System.out.println("          • Aquecendo FEP/nFEP ao ponto de adesão ideal");
        System.out.println("          • Calibrando exposição UV: 2.5s/camada (0.05mm)");
        System.out.println("          • Imprimindo camadas — progresso monitorado");
        System.out.println("          ✔ Impressão concluída — peça na plataforma\n");
    }

    // ─────────────────────────────────────────────────────────
    // PASSO ABSTRATO 3 — Pós-processamento específico de Resina
    // ─────────────────────────────────────────────────────────

    /**
     * Pós-processamento obrigatório: lavagem em álcool isopropílico
     * para remover resina não curada, seguida de cura UV final.
     */
    @Override
    protected void posProcessar() {
        System.out.println("[PASSO 3] ► Pós-processamento de RESINA (Lavagem + Cura)...");
        System.out.println("          • Removendo peça da plataforma com espátula");
        System.out.println("          • Lavagem em IPA 95%: banho ultrassônico 3 min");
        System.out.println("          • Secagem com ar comprimido");
        System.out.println("          • Cura UV final: estação de cura 405nm — 8 min");
        System.out.println("          • Verificando ausência de resina residual");
        System.out.println("          ✔ Peça lavada, curada e estruturalmente estável\n");
    }

    // ─────────────────────────────────────────────────────────
    // HOOK SOBRESCRITO — Inspeção óptica condicional
    // ─────────────────────────────────────────────────────────

    /**
     * Hook de controle de qualidade: ativado apenas quando a peça
     * requer precisão dimensional crítica (ex: encaixes, miniaturas detalhadas).
     */
    @Override
    protected void controleQualidade() {
        if (necessitaInspecaoOtica) {
            System.out.println("[HOOK QA] ► Controle de Qualidade Óptico — Resina...");
            System.out.println("          • Inspecionando detalhes com lupa 10x");
            System.out.println("          • Medindo dimensões críticas com paquímetro digital");
            System.out.println("          • Verificando ausência de delaminação entre camadas");
            System.out.println("          ✔ Peça aprovada no controle dimensional\n");
        }
    }
}
