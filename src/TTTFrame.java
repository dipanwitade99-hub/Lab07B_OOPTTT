import javax.swing.*;
import java.awt.*;

public class TTTFrame extends JFrame {
    private final TicTacToeGame game;
    private final TTTTileButton[][] buttons;
    private JLabel statusLabel;
    private JButton resetButton;

    public TTTFrame() {
        super("OOP Tic Tac Toe");

        game = new TicTacToeGame();
        buttons = new TTTTileButton[3][3];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(buildBoardPanel(), BorderLayout.CENTER);
        add(buildControlPanel(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        updateStatus();
        setResizable(false);
    }

    private JPanel buildBoardPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 3, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Font buttonFont = new Font(Font.SANS_SERIF, Font.BOLD, 48);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int row = r;
                final int col = c;

                TTTTileButton btn = new TTTTileButton(row, col);
                btn.setFont(buttonFont);
                btn.setPreferredSize(new Dimension(120, 120));
                btn.addActionListener(e -> handleTilePressed(row, col, btn));

                buttons[r][c] = btn;
                panel.add(btn);
            }
        }
        return panel;
    }

    private JPanel buildControlPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetGame());

        panel.add(statusLabel, BorderLayout.CENTER);
        panel.add(resetButton, BorderLayout.EAST);

        return panel;
    }

    private void handleTilePressed(int row, int col, TTTTileButton btn) {
        if (game.isGameOver()) return;

        boolean moved = game.makeMove(row, col);
        if (!moved) return; // cell was occupied

        char mark = game.getBoard().getMark(row, col);
        btn.setMark(mark);
        btn.setEnabled(false);

        if (game.getWinner() != ' ') {
            updateStatus();
            JOptionPane.showMessageDialog(this, game.getWinner() + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            disableAllButtons();
        } else if (game.isDraw()) {
            updateStatus();
            JOptionPane.showMessageDialog(this, "It's a draw.", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            disableAllButtons();
        } else {
            updateStatus();
        }
    }

    private void updateStatus() {
        if (game.isGameOver()) {
            char winner = game.getWinner();
            if (winner != ' ') {
                statusLabel.setText("Winner: " + winner);
            } else {
                statusLabel.setText("Draw");
            }
        } else {
            statusLabel.setText("Current player: " + game.getCurrentPlayer());
        }
    }

    private void disableAllButtons() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                buttons[r][c].setEnabled(false);
    }

    private void resetGame() {
        game.reset();
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                buttons[r][c].reset();
        updateStatus();
    }
}