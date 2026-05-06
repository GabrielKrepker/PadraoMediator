public class ChatServidor {

    private static ChatServidor instancia = new ChatServidor();

    private ChatServidor() {}

    public static ChatServidor getInstancia() {
        return instancia;
    }

    public String receberElogioSuporte(String mensagem) {
        return "O servidor de chat recebeu sua mensagem.\n" +
                "O suporte respondeu:\n" +
                ">>" + SuporteJogo.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoSuporte(String mensagem) {
        return "O servidor de chat recebeu sua mensagem.\n" +
                "O suporte respondeu:\n" +
                ">>" + SuporteJogo.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoSuporte(String mensagem) {
        return "O servidor de chat recebeu sua mensagem.\n" +
                "O suporte respondeu:\n" +
                ">>" + SuporteJogo.getInstancia().receberSugestao(mensagem);
    }
}