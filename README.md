# Snakes and Ladders Game - Java GUI Application

## Overview
This is a complete Java GUI implementation of the classic **Snakes and Ladders** board game that demonstrates the use of data structures and algorithms **without using arrays**.

## Author
**Patience Immy**

## Features
- **Visual Game Board**: 10x10 grid with numbered squares (1-100)
-  **Interactive Gameplay**: Roll dice, move tokens, experience snakes and ladders
-  **Multiple Players**: Support for 2-4 players with custom names
- **Game Log**: Real-time log of all game events
- **Data Structure Implementation**: No arrays used in game logic

 ## Data Structures Used (NO ARRAYS)
 1. **HashMap<Integer, Square>** - Board representation for O(1) square lookup
 2. **LinkedList<Snake>** - Collection of all snakes on the board
 3. **LinkedList<Ladder>** - Collection of all ladders on the board
 4. **Queue<Player>** - Turn order management (FIFO)
 5. **List<Player>** - All players in the game6. **LinkedList<String>** - Game log messages
  
 ## Project Structure
 ```
/workspace/
├──
SnakesAndLaddersGame.java
 # Main game class (561 lines)
├──GameRunner.java              #
Simple runner class
└──README.md                    # This
documentation
```
## How to Compile and Run
### Option 1: Using GameRunner
```bash
# Compile
javac GameRunner.java
SnakesAndLaddersGame.java
# Runjava GameRunner
```
### Option 2: Direct Execution
```bash
# Compile
javac SnakesAndLaddersGame.java
# Runjava SnakesAndLaddersGame
```
## Game Rules
1. All players start at square 1
2. Players take turns rolling a 6-sided die
3. Move forward by the number rolled
4. If you land on a snake head, slide down to its tail
5. If you land on a ladder base, climb up to its top
6. First player to reach square 100 wins!
  
## GUI Components
- **Main Board**: Visual representation with snakes, ladders, and player tokens
- **Control Panel**: Current player, dice display, roll button, player info
- **Game Log**: Scrollable text area showing all game events
- **New Game**: Button to start a new game with custom player names

## Snakes and Ladders Positions
### Snakes (Slide Down):
- 98 → 78, 95 → 75, 93 → 73, 87 → 24
- 62 → 19, 49 → 11, 46 → 26, 16 → 6
### Ladders (Climb Up):
- 4 → 14, 9 → 31, 21 → 42, 28 → 84
- 36 → 44, 51 → 67, 71 → 91, 80 → 100

## Technical Implementation
- **Language**: Java
- **GUI Framework**: Swing
- **Layout**: BorderLayout with custom board panel
- **Data Structures**: All collection-based (no primitive arrays)
- **Graphics**: Custom painting for snakes, ladders, and tokens
- **Events**: ActionListener for button interactions

## Educational Value
This application demonstrates:
- Object-oriented programming principles
- Data structure alternatives to arrays
- GUI event handling
- Custom graphics rendering
- Game state management
- Queue-based turn management
- Hash-based data access patterns

## Gameplay Screenshots Description
- **Main Board**: 10x10 grid with alternating color patterns
- **Snakes**: Red wavy lines connecting high to low squares
- **Ladders**: Green straight lines connecting low to high squares
- **Player Tokens**: Colored circles representing each player
- **Control Panel**: Right sidebar with game controls and player info
- **Game Log**: Bottom panel showing real-time game events

## System Requirements
- Java JDK 8 or higher
- Swing/AWT libraries (included in standard JDK)
- Minimum screen resolution: 1200x800 pixels

## Future Enhancements
- Save/load game state
- Different board sizes
- Sound effects
- Animation for token movement
- High score tracking
- AI players
- Network multiplayer support
- ---
- *This implementation showcases modern Java programming practices while maintaining educational focus on alternative data structures.*
