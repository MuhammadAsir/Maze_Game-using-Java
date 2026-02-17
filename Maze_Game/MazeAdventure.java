import java.awt.*;
import javax.swing.*;

public class MazeAdventure {

    private static final int GRID_ROWS = 5;
    private static final int GRID_COLS = 6;
    private static final int TILE_SIZE = 100;

    private int[][] grid = {
        {0, 1, 0, 0, 0, 0},
        {0, 1, 0, 1, 1, 0},
        {0, 1, 0, 1, 0, 0},
        {0, 1, 0, 1, 0, 1},
        {0, 0, 0, 1, 0, 3}
    };

    private int explorerRow = 0;
    private int explorerCol = 0;

    private JFrame adventureFrame;
    private JPanel gridPanel;

    public MazeAdventure() {
        adventureFrame = new JFrame("MAZE GAME");
        adventureFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adventureFrame.setSize(GRID_COLS * TILE_SIZE, GRID_ROWS * TILE_SIZE + 80);

        gridPanel = new JPanel() {
            
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGrid(g);
            }
        };
        gridPanel.setPreferredSize(new Dimension(GRID_COLS * TILE_SIZE, GRID_ROWS * TILE_SIZE));
        adventureFrame.add(gridPanel, BorderLayout.CENTER);

        JPanel controlsPanel = new JPanel();
        JButton btnUp = new JButton("Up");
        JButton btnDown = new JButton("Down");
        JButton btnLeft = new JButton("Left");
        JButton btnRight = new JButton("Right");

        btnUp.addActionListener(e -> navigateExplorer(explorerRow - 1, explorerCol));
        btnDown.addActionListener(e -> navigateExplorer(explorerRow + 1, explorerCol));
        btnLeft.addActionListener(e -> navigateExplorer(explorerRow, explorerCol - 1));
        btnRight.addActionListener(e -> navigateExplorer(explorerRow, explorerCol + 1));

        controlsPanel.add(btnUp);
        controlsPanel.add(btnDown);
        controlsPanel.add(btnLeft);
        controlsPanel.add(btnRight);

        adventureFrame.add(controlsPanel, BorderLayout.SOUTH);

        adventureFrame.setVisible(true);
    }

    private void renderGrid(Graphics g) {
        for (int r = 0; r < GRID_ROWS; r++) {
            for (int c = 0; c < GRID_COLS; c++) {
                int x = c * TILE_SIZE;
                int y = r * TILE_SIZE;

                if (grid[r][c] == 1) {
                    g.setColor(Color.RED);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                } else if (grid[r][c] == 3) {
                    g.setColor(Color.GREEN);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                } else {
                    g.setColor(Color.WHITE);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                g.setColor(Color.BLACK);
                g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
            }
        }

        // Render the explorer
        g.setColor(Color.BLUE);
        int explorerX = explorerCol * TILE_SIZE + 10;
        int explorerY = explorerRow * TILE_SIZE + 10;
        g.fillOval(explorerX, explorerY, TILE_SIZE - 20, TILE_SIZE - 20);
    }

    private void navigateExplorer(int targetRow, int targetCol) {
        if (targetRow >= 0 && targetRow < GRID_ROWS && targetCol >= 0 && targetCol < GRID_COLS) {
            if (grid[targetRow][targetCol] != 1) { // Avoid walls
                explorerRow = targetRow;
                explorerCol = targetCol;

                if (grid[explorerRow][explorerCol] == 3) { // Reached goal
                    JOptionPane.showMessageDialog(adventureFrame, "HURRAAAHHHHH! You've completed the game!");
                }

                gridPanel.repaint();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MazeAdventure::new);
    }
}
