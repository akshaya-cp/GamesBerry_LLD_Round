# Problem : Snakes and Ladder

# Nouns and Verbs
- Nouns : Board, BoardEntity(Snakes/Ladders), Player, Dice, GameStatus ---> Game(Orchestrator class)
- Verbs : rolling, win, move, take turn, resolving snake/ladder

# What varies?
- Dice Type
- Number of Players
- Board size
- Snakes/Ladder positions

# Ownership
- Player Position --> Player, Game can change it
- Snake/Ladder --> Board, Nobody can change this 
- Whose Turn --> Game, Game can change this
- Game Status/Winner --> Game, Game can change this

# Dependency flow
- Main -> Game -> Board -> BoardEntity
               -> Dice -> NormalDice
                       -> CrookedDice
                       -> LoadedDice
               -> Player
