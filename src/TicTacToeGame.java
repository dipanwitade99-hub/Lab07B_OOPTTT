public class TicTacToeGame {
    private final TTTBoard board;
    private char currentPlayer; // 'X' or 'O'
    private boolean gameOver;

    public TicTacToeGame() {
        board = new TTTBoard();
        reset();
    }

    public void reset() {
        board.reset();
        currentPlayer = 'X';
        gameOver = false;
    }

    public char getCurrentPlayer() { return currentPlayer; }


    public boolean makeMove(int row, int col) {
        if (gameOver) return false;
        boolean placed = board.placeMark(row, col, currentPlayer);
        if (!placed) return false;

        char winner = board.checkWinner();
        if (winner != ' ') {
            gameOver = true;
            return true;
        }
        if (board.isFull()) {
            gameOver = true;
            return true;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }

    public char getWinner() {
        return board.checkWinner();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isDraw() {
        return gameOver && getWinner() == ' ' && board.isFull();
    }

    public TTTBoard getBoard() {
        return board;
    }
}