public class SuporteJogo implements ISetor {

    private static SuporteJogo instancia = new SuporteJogo();

    private SuporteJogo() {}

    public static SuporteJogo getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "O Suporte do jogo vai verificar a reclamação: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "O Suporte do jogo agradece o elogio: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "O Suporte do jogo vai analisar a sugestão: " + mensagem;
    }
}