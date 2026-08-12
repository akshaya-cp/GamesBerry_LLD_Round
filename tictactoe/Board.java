package tictactoe;

public class Board {
    private final Cell[][] grid;
    private final int size;
    private int filledCells;

    public Board(int size) {
        if(size < 3){
            throw new IllegalArgumentException("Size cannot be negative or less than 3");
        }
        this.size = size;
        this.grid = new Cell[size][size];
        for(int r = 0 ; r < size; r++){
            for(int c = 0; c < size; c++){
                grid[r][c] = new Cell(r,c);
            }
        }
        this.filledCells = 0;
    }

    public void placeMove(int row, int col, Symbol symbol) {
        if(row < 0 || col < 0 || row >= size || col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        Cell cell = grid[row][col];
        if(!cell.isEmpty()){
            throw new IllegalStateException(
                "Cell (" + row + "," + col + ") already has " + cell.getSymbol());
        }
        cell.setSymbol(symbol);
        filledCells++;
    }

    public Symbol getSymbolAt(int row, int col) {
        if(row < 0 || col < 0 || row >= size || col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        return grid[row][col].getSymbol();
    }

    public boolean isFull() {
        return filledCells == size * size;
    }

    public int getSize() {
        return size;
    }

    public void display() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                System.out.print(grid[r][c].getSymbol().getDisplay());
            }
            System.out.println();
        }
    }
}
