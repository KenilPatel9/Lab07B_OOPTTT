import javax.swing.*;

public class TicTacToeTileButton extends JButton {
    private final int row;
    private final int col;

    public TicTacToeTileButton(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
