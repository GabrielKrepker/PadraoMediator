public class Pessoa {

    public String elogiarSuporte(String mensagem) {
        return ChatServidor.getInstancia().receberElogioSuporte(mensagem);
    }

    public String reclamarSuporte(String mensagem) {
        return ChatServidor.getInstancia().receberReclamacaoSuporte(mensagem);
    }

    public String sugerirSuporte(String mensagem) {
        return ChatServidor.getInstancia().receberSugestaoSuporte(mensagem);
    }
}