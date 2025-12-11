import javax.swing.JButton;

public class TTTTileButton extends JButton {
    private final int row;
    private final int col;
    private char mark; // ' ' (empty), 'X' or 'O'

    public TTTTileButton(int row, int col) {
        super("");
        this.row = row;
        this.col = col;
        this.mark = ' ';
        setFocusPainted(false);
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    public char getMark() { return mark; }

    public void setMark(char mark) {
        if (mark != 'X' && mark != 'O' && mark != ' ') {
            throw new IllegalArgumentException("Mark must be 'X', 'O' or ' '");
        }
        this.mark = mark;
        setText(mark == ' ' ? "" : String.valueOf(mark));
    }

    public void reset() {
        setMark(' ');
        setEnabled(true);
    }
}
