package fabricanerd.impressao;

/**
 * Subclasse Concreta — Impressão FDM (Fused Deposition Modeling)
 *
 * Implementa os passos variáveis do fluxo de produção para
 * tecnologia de deposição de filamento fundido.
 *
 * Tecnologia: FDM — Bambu Lab X1 Carbon
 * Aplicação: Protótipos funcionais, cases, peças mecânicas, cosplay
 */
public class ImpressaoFDM extends ProcessoImpressao {

    private final String tipoFilamento;
    private final double temperaturaBico;
    private final boolean possuiSuportesComplexos;

    /**
     * @param tipoFilamento         material utilizado (ex: "PLA+", "PETG", "ABS")
     * @param temperaturaBico       temperatura de extrusão em graus Celsius
     * @param possuiSuportesComplexos  indica se a peça tem suportes internos difíceis
     */
    public ImpressaoFDM(String tipoFilamento, double temperaturaBico,
                        boolean possuiSuportesComplexos) {
        this.tipoFilamento = tipoFilamento;
        this.temperaturaBico = temperaturaBico;
        this.possuiSuportesComplexos = possuiSuportesComplexos;
    }

    // ─────────────────────────────────────────────────────────
    // PASSO ABSTRATO 2 — Implementação específica de FDM
    // ─────────────────────────────────────────────────────────

    /**
     * Processo de impressão por deposição de filamento fundido.
     * O filamento é derretido e depositado camada por camada sobre a mesa.
     */
    @Override
    protected void imprimir() {
        System.out.println("[PASSO 2] ► Iniciando impressão FDM (Deposição de Filamento)...");
        System.out.printf ("          • Filamento carregado: %s%n", tipoFilamento);
        System.out.printf ("          • Aquecendo bico extrusor: %.0f°C%n", temperaturaBico);
        System.out.println("          • Aquecendo mesa aquecida: 60°C (adesão PEI)");
        System.out.println("          • Calibrando fluxo e velocidade: 200mm/s");
        System.out.println("          • Imprimindo camadas de 0.2mm — modo Quality");
        System.out.println("          ✔ Impressão concluída — peça sobre a mesa PEI\n");
    }

    // ─────────────────────────────────────────────────────────
    // PASSO ABSTRATO 3 — Pós-processamento específico de FDM
    // ─────────────────────────────────────────────────────────

    /**
     * Pós-processamento: remoção mecânica de suportes e lixamento
     * da superfície para eliminar artefatos de camada (layer lines).
     */
    @Override
    protected void posProcessar() {
        System.out.println("[PASSO 3] ► Pós-processamento FDM (Remoção de Suportes + Lixamento)...");
        System.out.println("          • Removendo peça da mesa PEI (flexionando placa)");

        if (possuiSuportesComplexos) {
            System.out.println("          • Suportes complexos detectados — usando alicate de bico fino");
            System.out.println("          • Removendo suportes internos com ferramenta rotativa");
        } else {
            System.out.println("          • Quebrando suportes simples manualmente");
        }

        System.out.println("          • Lixamento progressivo: G120 → G220 → G400");
        System.out.println("          • Aplicando primer de acabamento superficial");
        System.out.println("          ✔ Peça limpa, sem suportes e pronta para pintura\n");
    }

    // ─────────────────────────────────────────────────────────
    // HOOK — Não sobrescrito: FDM não requer QA extra por padrão
    // ─────────────────────────────────────────────────────────
    // O método controleQualidade() herdado permanece vazio (no-op),
    // demonstrando o hook como extensão verdadeiramente opcional.
}
