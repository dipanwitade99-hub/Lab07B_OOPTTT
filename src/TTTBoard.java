
public class TTTBoard {
    private final char[][] cells;

    public TTTBoard() {
        cells = new char[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c] = ' ';
            }
        }
    }

    public boolean placeMark(int row, int col, char mark) {
        if (!inRange(row, col)) return false;
        if (cells[row][col] != ' ') return false;
        cells[row][col] = mark;
        return true;
    }

    public char getMark(int row, int col) {
        if (!inRange(row, col)) return ' ';
        return cells[row][col];
    }

    private boolean inRange(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3;
    }

    public char checkWinner() {
        // rows
        for (int r = 0; r < 3; r++) {
            if (cells[r][0] != ' ' && cells[r][0] == cells[r][1] && cells[r][1] == cells[r][2]) {
                return cells[r][0];
            }
        }
        // cols
        for (int c = 0; c < 3; c++) {
            if (cells[0][c] != ' ' && cells[0][c] == cells[1][c] && cells[1][c] == cells[2][c]) {
                return cells[0][c];
            }
        }
        // diagonals
        if (cells[0][0] != ' ' && cells[0][0] == cells[1][1] && cells[1][1] == cells[2][2]) {
            return cells[0][0];
        }
        if (cells[0][2] != ' ' && cells[0][2] == cells[1][1] && cells[1][1] == cells[2][0]) {
            return cells[0][2];
        }
        return ' ';
    }

    public boolean isFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c] == ' ') return false;
            }
        }
        return true;
    }
}
