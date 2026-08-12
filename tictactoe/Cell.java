package tictactoe;

public class Cell {
    private Symbol symbol;
    private final int row;
    private final int col;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.symbol = Symbol.EMPTY;
    }

    public boolean isEmpty() {
        return symbol == Symbol.EMPTY;
    }
    

    void setSymbol(Symbol symbol) {
        if(symbol == null || symbol == Symbol.EMPTY) {
            throw new IllegalArgumentException("Symbol cannot be null or EMPTY");
        }
        this.symbol = symbol;
    }

    public Symbol getSymbol() { return symbol; }
    public int getRow() { return row; }
    public int getCol() { return col; }
}
