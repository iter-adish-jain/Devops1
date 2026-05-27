package com.snakegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class App extends JPanel implements ActionListener, KeyListener {

    int boardWidth = 600;
    int boardHeight = 600;
    int tileSize = 25;

    int snakeX[] = new int[200];
    int snakeY[] = new int[200];

    int snakeLength = 5;

    int foodX;
    int foodY;

    char direction = 'R';

    Timer timer;
    Random random;

    boolean gameOver = false;

    int score = 0;

    App() {

        JFrame frame = new JFrame("Snake Game");

        frame.setSize(boardWidth, boardHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);

        random = new Random();

        // Initial Snake Position
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 100 - (i * tileSize);
            snakeY[i] = 100;
        }

        generateFood();

        timer = new Timer(100, this);
        timer.start();
    }

    public void generateFood() {

        while (true) {

            foodX = random.nextInt(boardWidth / tileSize) * tileSize;
            foodY = random.nextInt(boardHeight / tileSize) * tileSize;

            boolean onSnake = false;

            for (int i = 0; i < snakeLength; i++) {
                if (snakeX[i] == foodX && snakeY[i] == foodY) {
                    onSnake = true;
                    break;
                }
            }

            if (!onSnake) {
                break;
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Grid
        g.setColor(new Color(40, 40, 40));

        for (int i = 0; i < boardWidth / tileSize; i++) {
            g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
            g.drawLine(0, i * tileSize, boardWidth, i * tileSize);
        }

        // Food
        g.setColor(Color.RED);
        g.fillOval(foodX, foodY, tileSize, tileSize);

        // Snake Head
        g.setColor(Color.GREEN);
        g.fillRoundRect(snakeX[0], snakeY[0], tileSize, tileSize, 10, 10);

        // Snake Body
        g.setColor(new Color(0, 180, 0));

        for (int i = 1; i < snakeLength; i++) {
            g.fillRoundRect(snakeX[i], snakeY[i], tileSize, tileSize, 8, 8);
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        // Game Over
        if (gameOver) {

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 150, 280);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.drawString("Final Score: " + score, 210, 330);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameOver) {
            return;
        }

        // Move Body
        for (int i = snakeLength - 1; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        // Move Head
        switch (direction) {

            case 'U':
                snakeY[0] -= tileSize;
                break;

            case 'D':
                snakeY[0] += tileSize;
                break;

            case 'L':
                snakeX[0] -= tileSize;
                break;

            case 'R':
                snakeX[0] += tileSize;
                break;
        }

        // Food Collision
        if (snakeX[0] == foodX && snakeY[0] == foodY) {

            snakeLength++;
            score += 10;

            generateFood();
        }

        // Wall Collision
        if (snakeX[0] < 0 ||
                snakeX[0] >= boardWidth ||
                snakeY[0] < 0 ||
                snakeY[0] >= boardHeight) {

            gameOver = true;
            timer.stop();
        }

        // Self Collision
        for (int i = 1; i < snakeLength; i++) {

            if (snakeX[0] == snakeX[i] &&
                    snakeY[0] == snakeY[i]) {

                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_UP && direction != 'D') {
            direction = 'U';
        }

        if (e.getKeyCode() == KeyEvent.VK_DOWN && direction != 'U') {
            direction = 'D';
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT && direction != 'R') {
            direction = 'L';
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT && direction != 'L') {
            direction = 'R';
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new App();
    }
}