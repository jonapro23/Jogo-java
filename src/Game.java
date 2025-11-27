
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class Game { public static void main(String[] args) { SwingUtilities.invokeLater(() -> { JFrame frame = new JFrame("RPG 2D - OO Example"); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); frame.setResizable(false);

    GamePanel panel = new GamePanel(20, 15, 32);
    frame.setContentPane(panel);
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    panel.startGame();
});
}

}
