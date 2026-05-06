import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogadorTest {

    @Test
    void deveElogiarSuporte() {
        Jogador jogador = new Jogador();
        assertEquals(
                "O servidor de chat recebeu sua mensagem.\n" +
                        "O suporte respondeu:\n" +
                        ">>O Suporte do jogo agradece o elogio: ótimo jogo",
                jogador.elogiarSuporte("ótimo jogo")
        );
    }

    @Test
    void deveReclamarSuporte() {
        Jogador jogador = new Jogador();
        assertEquals(
                "O servidor de chat recebeu sua mensagem.\n" +
                        "O suporte respondeu:\n" +
                        ">>O Suporte do jogo vai verificar a reclamação: bug no mapa",
                jogador.reclamarSuporte("bug no mapa")
        );
    }

    @Test
    void deveSugerirSuporte() {
        Jogador jogador = new Jogador();
        assertEquals(
                "O servidor de chat recebeu sua mensagem.\n" +
                        "O suporte respondeu:\n" +
                        ">>O Suporte do jogo vai analisar a sugestão: novo personagem",
                jogador.sugerirSuporte("novo personagem")
        );
    }
}