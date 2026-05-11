package fabricanerd.impressao;

/**
 * Classe Abstrata — Template Method Pattern
 *
 * Define o esqueleto do algoritmo de produção de impressão 3D.
 * A ordem dos passos é FIXA e protegida pelo modificador {@code final}.
 * As subclasses customizam apenas os passos abstratos e os hooks opcionais.
 *
 * Cenário: FabricaNerdBR — Produção de Miniaturas e Protótipos
 */
public abstract class ProcessoImpressao {

    // ─────────────────────────────────────────────────────────
    // TEMPLATE METHOD — Esqueleto fixo do algoritmo de produção
    // ─────────────────────────────────────────────────────────

    /**
     * Método Template (final): define e protege a sequência obrigatória
     * do fluxo de produção. Nenhuma subclasse pode reordenar esses passos.
     */
    public final void executarProducao() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  FABRICANERD — INICIANDO ORDEM DE PRODUÇÃO   ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        prepararArquivo();    // Passo fixo — implementado na base
        imprimir();           // Passo abstrato — obrigatório nas subclasses
        posProcessar();       // Passo abstrato — obrigatório nas subclasses
        controleQualidade();  // Hook opcional — vazio por padrão
        finalizarPedido();    // Passo fixo — implementado na base

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         PRODUÇÃO CONCLUÍDA COM SUCESSO       ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
    }

    // ─────────────────────────────────────────────────────────
    // PASSOS FIXOS — Comportamento padrão definido na classe base
    // ─────────────────────────────────────────────────────────

    /**
     * Passo 1 — Fixo: valida e fatiamento o arquivo 3D (slicing).
     * Comportamento idêntico para todos os tipos de impressão.
     */
    private void prepararArquivo() {
        System.out.println("\n[PASSO 1] ► Preparando arquivo STL...");
        System.out.println("          • Validando geometria do modelo");
        System.out.println("          • Executando slicing com suportes automáticos");
        System.out.println("          • Estimando tempo e consumo de material");
        System.out.println("          ✔ Arquivo preparado e enviado para a impressora\n");
    }

    /**
     * Passo 4 — Fixo: registra a conclusão do pedido e notifica o cliente.
     * Comportamento idêntico para todos os tipos de impressão.
     */
    private void finalizarPedido() {
        System.out.println("\n[PASSO 4] ► Finalizando pedido...");
        System.out.println("          • Registrando lote no sistema ERP");
        System.out.println("          • Emitindo nota fiscal e etiqueta de envio");
        System.out.println("          • Notificando cliente via WhatsApp");
        System.out.println("          ✔ Pedido finalizado e pronto para despacho\n");
    }

    // ─────────────────────────────────────────────────────────
    // PASSOS ABSTRATOS — Contrato obrigatório para subclasses
    // ─────────────────────────────────────────────────────────

    /**
     * Passo 2 — Abstrato: executa a impressão física do modelo.
     * Cada tecnologia (Resina/FDM) implementa seu próprio processo.
     */
    protected abstract void imprimir();

    /**
     * Passo 3 — Abstrato: realiza o pós-processamento da peça impressa.
     * Resina → Lavagem + Cura UV | FDM → Remoção de suportes + lixamento.
     */
    protected abstract void posProcessar();

    // ─────────────────────────────────────────────────────────
    // HOOK — Extensão opcional para subclasses especializadas
    // ─────────────────────────────────────────────────────────

    /**
     * Hook — Controle de Qualidade Extra (opcional).
     * Implementação padrão vazia: subclasses que precisam de inspeção
     * adicional podem sobrescrever este método sem obrigatoriedade.
     */
    protected void controleQualidade() {
        // Hook vazio por padrão — subclasses podem sobrescrever
    }

    // ─────────────────────────────────────────────────────────
    // HELPER — Utilitário de formatação de log compartilhado
    // ─────────────────────────────────────────────────────────

    /**
     * Utilitário protegido: formata e imprime mensagens de log
     * de forma padronizada para todas as subclasses.
     *
     * @param passo   número do passo (ex: "PASSO 2")
     * @param titulo  título da ação
     * @param detalhe linha de detalhe adicional
     */
    protected void logSubpasso(String passo, String titulo, String detalhe) {
        System.out.printf("[%s] ► %s%n          • %s%n", passo, titulo, detalhe);
    }
}
