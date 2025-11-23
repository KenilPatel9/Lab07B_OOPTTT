public class TTTGame {
    private final TTTBoard board;
    private char currentPlayer;

    public TTTGame() {
        board = new TTTBoard();
        currentPlayer = 'X';
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public void resetGame() {
        board.reset();
        currentPlayer = 'X';
    }

    public boolean makeMove(int row, int col) {
        boolean placed = board.setMove(row, col, currentPlayer);
        if (placed) {
            return true;
        }
        return false;
    }

    public boolean isWin() {
        return board.checkWin(currentPlayer);
    }

    public boolean isTie() {
        return board.checkTie();
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public char getSymbolAt(int r, int c) {
        return board.getSymbol(r, c);
    }
}
