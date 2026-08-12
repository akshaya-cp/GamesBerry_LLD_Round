package tictactoe;

public class Player {
    private final String name;
    private final Symbol symbol;

    public Player(String name, Symbol symbol) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if(symbol == null || symbol == Symbol.EMPTY) {
            throw new IllegalArgumentException("Symbol cannot be null or EMPTY");
        }
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() { return name; }
    public Symbol getSymbol() { return symbol; }

    @Override
    public String toString() {
        return name + "(" + symbol.getDisplay() + ")";
    }
}
