
import javax.swing.*;

public class Jogo { public static void main(String[] args) { SwingUtilities.invokeLater(() ->{ JFrame frame = new JFrame("Jogo de andar"); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); frame.setResizable(false);
 //SwingUtilities.invokeLater(() -> { = garante que a interfa~e grafica sera criada na thread correta do Swing e é uma boa pratica pois evita bugs visuais
 //JFrame = frame = new JFrame ("RPG 20 - 00 exemplo") = cria janela do jogo virtual com o titulo "Jogo de andar"
 //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); = quando ojogador clicar no X o progama fecha totalmente
 //frame.setResizable(false) = impede a janela de ser redimensionada
    PainelDoJogo panel = new PainelDoJogo(20, 15, 32); // cria o painel pnde o jogo realmente acontece, 20 = largura 15 = altura e 32 = tamanho de cada tile em pixel

    frame.setContentPane(panel); //coloca o painel dentro da janela
    frame.pack(); //Ajusta o tamanho da janela automaticamente para caber o painel
    frame.setLocationRelativeTo(null); //Centraliza a janela na tela
    frame.setVisible(true); // exibe a janela

    panel.startGame(); //inicia o jogo
});
}

}
