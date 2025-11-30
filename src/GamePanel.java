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
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.Timer;

public class GamePanel extends JPanel implements KeyListener, ActionListener {

    TroChoi parent;
    Timer timer;

    int paddleX = 250;
    int paddleY = 630;
    int paddleW = 120;
    int paddleH = 12;

    int ballX = 300;
    int ballY = 300;
    int ballSize = 16;
    int ballDX = 2;
    int ballDY = -3;

    boolean leftPressed = false;
    boolean rightPressed = false;

    boolean gameRunning = false;
    boolean paused = false;

    int level = 1;
    int maxLevel = 3;

    int score = 0;

    int[][] bricks;
    int brickWidth = 80;
    int brickHeight = 25;

    ArrayList<Integer> highScores = new ArrayList<>();

    public GamePanel(TroChoi parent) {
        this.parent = parent;

        setFocusable(true);
        requestFocus();
        addKeyListener(this);

        loadHighScores();

        timer = new Timer(8, this);
    }

    public void startNewGame() {
        level = 1;
        score = 0;
        loadLevel();
        resetBall();
        gameRunning = false;
        paused = false;
        timer.start();
    }

    public void loadLevel() {
        BanDo map = new BanDo();
        bricks = map.createLevel(level);
    }

    public void resetBall() {
        ballX = 300;
        ballY = 300;
        ballDX = 2;
        ballDY = -3;
    }

    public void actionPerformed(ActionEvent e) {

        if (!gameRunning || paused) repaint();

        if (leftPressed && paddleX > 0) paddleX -= 5;
        if (rightPressed && paddleX < getWidth() - paddleW) paddleX += 5;

        if (!gameRunning || paused) return;

        ballX += ballDX;
        ballY += ballDY;

        if (ballX <= 0 || ballX >= getWidth() - ballSize) ballDX *= -1;
        if (ballY <= 0) ballDY *= -1;

        if (new Rectangle(ballX, ballY, ballSize, ballSize)
                .intersects(new Rectangle(paddleX, paddleY, paddleW, paddleH))) {
            ballDY = -ballDY;
        }

        CollisionCheck();

        if (ballY > getHeight()) {
            resetBall();
            gameRunning = false;
        }

        repaint();
    }

    public void CollisionCheck() {
        for (int r = 0; r < bricks.length; r++) {
            for (int c = 0; c < bricks[0].length; c++) {

                if (bricks[r][c] > 0) {

                    int bx = c * brickWidth;
                    int by = r * brickHeight;
                    Rectangle brickRect = new Rectangle(bx, by, brickWidth, brickHeight);
                    Rectangle ballRect = new Rectangle(ballX, ballY, ballSize, ballSize);

                    if (ballRect.intersects(brickRect)) {

                        score += 10;
                        bricks[r][c]--;

                        ballDY = -ballDY;

                        if (levelCleared()) {
                            level++;
                            if (level > maxLevel) {
                                saveScore();
                                parent.returnMenu();
                            } else {
                                loadLevel();
                                resetBall();
                                gameRunning = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean levelCleared() {
        for (int[] row : bricks)
            for (int b : row)
                if (b > 0) return false;

        return true;
    }

    public void loadHighScores() {
        try {
            File f = new File("highscores.txt");
            if (!f.exists()) return;

            Scanner sc = new Scanner(f);
            while (sc.hasNextInt()) {
                highScores.add(sc.nextInt());
            }
            sc.close();

        } catch (Exception e) {}
    }

    public void saveScore() {
        highScores.add(score);
        Collections.sort(highScores, Collections.reverseOrder());
        while (highScores.size() > 5) highScores.remove(5);

        try {
            PrintWriter pw = new PrintWriter("highscores.txt");
            for (int s : highScores) pw.println(s);
            pw.close();
        } catch (Exception e) {}
    }

    public void paint(Graphics g) {
        super.paint(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (int r = 0; r < bricks.length; r++) {
            for (int c = 0; c < bricks[0].length; c++) {

                if (bricks[r][c] > 0) {
                    g.setColor(bricks[r][c] == 2 ? Color.ORANGE : Color.YELLOW);
                    g.fillRect(c * brickWidth, r * brickHeight, brickWidth, brickHeight);

                    g.setColor(Color.WHITE);
                    g.drawRect(c * brickWidth, r * brickHeight, brickWidth, brickHeight);
                }
            }
        }

        g.setColor(Color.CYAN);
        g.fillRect(paddleX, paddleY, paddleW, paddleH);

        g.setColor(Color.WHITE);
        g.fillOval(ballX, ballY, ballSize, ballSize);

        g.setColor(Color.GREEN);
        g.drawString("Điểm: " + score, 10, 20);

        if (!gameRunning) {
            g.drawString("Nhấn SPACE để bắt đầu!", 240, 320);
        }

        if (paused) {
            g.drawString("ĐÃ TẠM DỪNG (P)", 250, 340);
        }
    }

    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT) leftPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) rightPressed = true;

        if (e.getKeyCode() == KeyEvent.VK_SPACE) gameRunning = true;

        if (e.getKeyCode() == KeyEvent.VK_P) paused = !paused;
    }

    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) leftPressed = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) rightPressed = false;
    }

    public void keyTyped(KeyEvent e) {}
}
