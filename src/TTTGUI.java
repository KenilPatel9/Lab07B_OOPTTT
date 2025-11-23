import javax.swing.*;
import java.awt.*;

public class TTTGUI extends JFrame {
    private final TTTGame game;
    private final TicTacToeTileButton[][] buttons;
    private final JLabel statusLabel;

    public TTTGUI() {
        game = new TTTGame();
        buttons = new TicTacToeTileButton[3][3];

        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 350);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TicTacToeTileButton btn = new TicTacToeTileButton(r, c);
                btn.setFont(new Font("Arial", Font.BOLD, 40));

                btn.addActionListener(e -> handleMove(btn));

                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        statusLabel = new JLabel("Player X's turn");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(boardPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void handleMove(TicTacToeTileButton btn) {
        int r = btn.getRow();
        int c = btn.getCol();

        if (!game.makeMove(r, c)) {
            return;
        }

        btn.setText(String.valueOf(game.getCurrentPlayer()));

        if (game.isWin()) {
            statusLabel.setText("Player " + game.getCurrentPlayer() + " wins!");
            disableButtons();
            return;
        }

        if (game.isTie()) {
            statusLabel.setText("It's a tie!");
            disableButtons();
            return;
        }

        game.switchPlayer();
        statusLabel.setText("Player " + game.getCurrentPlayer() + "'s turn");
    }

    private void disableButtons() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                buttons[r][c].setEnabled(false);
    }
}
