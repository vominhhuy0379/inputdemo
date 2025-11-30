/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
import javax.swing.*;
import java.awt.*;

public class TroChoi extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel mainPanel = new JPanel(layout);

    MenuPanel menu = new MenuPanel(this);
    GamePanel game = new GamePanel(this);

    public TroChoi() {
        setTitle("Game Đập Gạch");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel.add(menu, "menu");
        mainPanel.add(game, "game");

        add(mainPanel);
        setVisible(true);
    }

    public void startGame() {
        game.requestFocus();
        game.startNewGame();
        layout.show(mainPanel, "game");
    }

    public void returnMenu() {
        layout.show(mainPanel, "menu");
    }
}
