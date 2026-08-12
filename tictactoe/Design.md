# Problem : TicTacToe

# Extracting Nouns and Verbs
- Nouns : Board, Player, Cell, Symbol ---> Game
- Verbs : Win, Place, fill, take turn

# What varies?
- Winning Strategy ---> Interface
- Board Size   ---> Parameterized
- Number of Players  ---> Parameterized
- How a move is choosen? --> (Human vs Bot)

# Assign Ownership flow
- The grid of cells --> board
- Cell's Symbols --> Cell
- Turn of Players --> Game
- GameStatus --> Game
- A Player's name and Symbol --> Player