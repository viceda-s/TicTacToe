# 🎲 TicTacToe  

This is a simple **TicTacToe** game implemented in **Java**, played in the terminal. Two players enter their names and take turns making moves until one wins or the game ends in a draw.  

## 🎮 How to Play  
1. At the start of the game, each player enters their name.  
2. **Player 1** will be `X` and **Player 2** will be `O`.  
3. The board is numbered from **1 to 9**:  
   ```
   1 | 2 | 3
   4 | 5 | 6
   7 | 8 | 9
   ```  
4. On each turn, the player types the number of the position they want to play.  
5. The game ends when:  
   - A player completes a row, column, or diagonal.  
   - All cells are filled (draw).  

⚠️ If an invalid or already occupied number is chosen, the program will display an error message and the player must try again.  

## 🚀 Getting Started  

### Requirements  
- Java Development Kit (**JDK**) 8 or later  

### Compile and Run  
```bash
# Compile
javac TicTacToe.java

# Run
java TicTacToe
```

## 📂 Project Structure  
```
.
├── TicTacToe.java   # Main game source code
└── README.md        # Project documentation
```

## ✨ Example Gameplay  
```
What is your name, Player 1? Alice
What is your name, Player 2? Bob

Alice will be X and Bob will be O

 1 | 2 | 3
 4 | 5 | 6
 7 | 8 | 9

Alice chose your move: 5

 1 | 2 | 3
 4 | X | 6
 7 | 8 | 9

Bob chose your move: 1

 O | 2 | 3
 4 | X | 6
 7 | 8 | 9
```

## 🔮 Future Improvements  
Some possible enhancements for this project include:  
- Add an **AI opponent** so the game can be played in single-player mode.  
- Implement a **scoreboard** to keep track of wins, losses, and draws.  
- Allow players to **restart the game** without restarting the program.  
- Improve the **user interface** for a cleaner board display.  
- Add **input validation** for non-numeric entries.  

## 📜 License  
This project is open source and available under the [MIT License](LICENSE).  
