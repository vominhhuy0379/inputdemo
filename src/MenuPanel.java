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

public class MenuPanel extends JPanel {

    JButton btnStart = new JButton("BẮT ĐẦU");
    JButton btnExit = new JButton("THOÁT");

    TroChoi parent;

    public MenuPanel(TroChoi parent) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        btnStart.setPreferredSize(new Dimension(200, 50));
        btnExit.setPreferredSize(new Dimension(200, 50));

        btnStart.addActionListener(e -> parent.startGame());
        btnExit.addActionListener(e -> System.exit(0));

        add(btnStart);
        add(Box.createVerticalStrut(20));
        add(btnExit);
    }
}
