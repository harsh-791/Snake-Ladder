# Snake and Ladder Game

A complete implementation of the classic Snake and Ladder board game in Java, following SOLID principles and design patterns.

## 📊 UML Class Diagram
<img width="1766" height="842" alt="Screenshot from 2025-09-22 11-19-40" src="https://github.com/user-attachments/assets/f4a130c2-a1a3-42c2-85b2-d51d24103d5f" />


_The UML diagram above shows the complete class structure and relationships in the Snake and Ladder game implementation._

## Design Patterns Used

### 1. Strategy Pattern

- **WinningStrategy**: Different ways to determine if a player has won

  - `DefaultWinningStrategy`: Player wins when reaching or exceeding board size
  - `ExactNumberWinningStrategy`: Player wins only when landing exactly on the last square

- **KillingStrategy**: Different ways to handle player penalties
  - `DefaultKillingStrategy`: Standard snake penalty handling
  - `StartAgainKillingStrategy`: Special penalty handling with custom message

### 2. Template Method Pattern

- **Player**: Abstract class defining the template for player behavior
  - `HumanPlayer`: Concrete implementation for human players
  - `BotPlayer`: Concrete implementation for bot players

### 3. Composition Pattern

- **Game** class uses composition to manage:
  - Board (composition relationship)
  - Players (association)
  - Dice (association)
  - Strategies (association)

## Architecture Overview

```
Game
├── Board (composition)
│   └── Map<Integer, Transport> entities
├── List<Player> (association)
│   ├── HumanPlayer
│   └── BotPlayer
├── Dice (association)
│   └── SixSidedDice
├── WinningStrategy (association)
│   ├── DefaultWinningStrategy
│   └── ExactNumberWinningStrategy
└── KillingStrategy (association)
    ├── DefaultKillingStrategy
    └── StartAgainKillingStrategy

Transport (interface)
├── Snake
└── Ladder
```

## SOLID Principles Implementation

### Single Responsibility Principle (SRP)

- Each class has a single, well-defined responsibility
- `Dice` interface and `SixSidedDice` class handle only dice rolling
- `Transport` interface and implementations handle only transport logic
- `Board` class manages only board state and entities

### Open/Closed Principle (OCP)

- Strategy interfaces allow adding new strategies without modifying existing code
- New winning strategies can be added by implementing `WinningStrategy`
- New killing strategies can be added by implementing `KillingStrategy`

### Liskov Substitution Principle (LSP)

- All implementations can be substituted for their interfaces
- `HumanPlayer` and `BotPlayer` can be used interchangeably as `Player`
- All strategy implementations can be substituted for their respective interfaces

### Interface Segregation Principle (ISP)

- Interfaces are focused and specific
- `Dice` interface only contains dice-related methods
- `Transport` interface only contains transport-related methods

### Dependency Inversion Principle (DIP)

- High-level modules depend on abstractions, not concretions
- `Game` class depends on `Dice` interface, not `SixSidedDice` class
- `Game` class depends on strategy interfaces, not concrete implementations


## How to Play

1. **Compile the code**:

   ```bash
   javac *.java
   ```

2. **Run the game**:

   ```bash
   java SnakeAndLadderGame
   ```

3. **Game Setup**:

   - Enter number of players (1-4)
   - Enter player names
   - Choose player types (human/bot)

4. **Gameplay**:
   - Players take turns rolling dice
   - Move forward by dice roll amount
   - Land on snakes: go back to snake's tail
   - Land on ladders: climb up to ladder's top
   - First to reach/exceed position 100 wins!

## File Structure

```
Snake&Ladder/
├── Dice.java                    # Dice interface
├── SixSidedDice.java           # Six-sided dice implementation
├── Transport.java              # Transport interface
├── Snake.java                  # Snake implementation
├── Ladder.java                 # Ladder implementation
├── Player.java                 # Abstract Player class
├── HumanPlayer.java            # Human player implementation
├── BotPlayer.java              # Bot player implementation
├── WinningStrategy.java        # Winning strategy interface
├── DefaultWinningStrategy.java # Default winning strategy
├── ExactNumberWinningStrategy.java # Exact number winning strategy
├── KillingStrategy.java        # Killing strategy interface
├── DefaultKillingStrategy.java # Default killing strategy
├── StartAgainKillingStrategy.java # Start again killing strategy
├── Board.java                  # Game board class
├── Game.java                   # Main game logic
├── SnakeAndLadderGame.java     # Application entry point
└── README.md                   # This documentation
```

## 🔧 Customization

### Adding New Winning Strategies

```java
public class CustomWinningStrategy implements WinningStrategy {
    @Override
    public boolean hasWon(int position, int boardSize) {
        // Custom winning logic
        return position == boardSize && someCustomCondition();
    }
}
```

### Adding New Killing Strategies

```java
public class CustomKillingStrategy implements KillingStrategy {
    @Override
    public void applyStrategy() {
        // Custom penalty logic
        System.out.println("Custom penalty applied!");
    }
}
```

### Adding New Player Types

```java
public class AIPlayer extends Player {
    @Override
    public int takeTurn(Dice dice) {
        // AI logic for taking turns
        return dice.roll();
    }
}
```

## Game Rules

- Players start at position 0
- Roll dice to move forward
- If you land on a snake's head, go back to its tail
- If you land on a ladder's bottom, climb to its top
- First player to reach or exceed position 100 wins
- If you roll more than needed to reach 100, you stay at your current position

## Example Game Flow

```
=== Snake and Ladder Game Started ===
Board size: 100
Players: [Player1, Player2 (Bot)]
Transport entities: 19
=====================================

--- Player1's Turn ---
Current position: 0
Player1, press Enter to roll the dice...
Player1 rolled: 4
Player1 moved to position 4
Player1 landed on a Ladder!
Player1 climbed the ladder to position 14!

--- Player2 (Bot)'s Turn ---
Current position: 0
Player2 (Bot) (Bot) rolled: 6
Player2 (Bot) moved to position 6
...
```

## Design Benefits

1. **Maintainability**: Clear separation of concerns makes code easy to maintain
2. **Extensibility**: Easy to add new features without modifying existing code
3. **Testability**: Each component can be tested independently
4. **Flexibility**: Different strategies can be mixed and matched
5. **Reusability**: Components can be reused in different contexts

