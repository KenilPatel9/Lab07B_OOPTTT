public class TTTBoard {
    private final char[][] grid;

    public TTTBoard() {
        grid = new char[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grid[r][c] = ' ';
            }
        }
    }

    public boolean setMove(int row, int col, char playerSymbol) {
        if (grid[row][col] == ' ') {
            grid[row][col] = playerSymbol;
            return true;
        }
        return false;
    }

    public char getSymbol(int row, int col) {
        return grid[row][col];
    }

    public boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (grid[i][0] == symbol && grid[i][1] == symbol && grid[i][2] == symbol)
                return true;
            if (grid[0][i] == symbol && grid[1][i] == symbol && grid[2][i] == symbol)
                return true;
        }

        return (grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol)
                || (grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol);
    }

    public boolean checkTie() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (grid[r][c] == ' ')
                    return false;
        return true;
    }
}
