# Java Battle App

## Overview
The Java Battle App is a text-based battle game where players can engage in combat with various enemies, including bosses. Players can choose different character classes, utilize items, and experience a dynamic battle system.

## Project Structure
```
java-battle-app
├── src
│   ├── Main.java
│   ├── Controller.java
│   ├── Battle.java
│   ├── Enemy.java
│   ├── Item.java
│   ├── Player.java
│   ├── Boss.java
│   ├── Warrior.java
│   ├── Explorer.java
│   └── BattleView.java
└── README.md
```

## Setup Instructions
1. Ensure you have Java Development Kit (JDK) installed on your machine.
2. Clone the repository or download the project files.
3. Navigate to the project directory.
4. Compile the Java files using the command:
   ```
   javac src/*.java
   ```
5. Run the application using the command:
   ```
   java -cp src Main
   ```

## Gameplay Details
- Players can choose between different character classes: Warrior and Explorer.
- Engage in battles against various enemies and bosses.
- Use items to enhance your abilities during battles.
- The game features turn-based combat where players and enemies take turns attacking.

## Classes Overview
- **Main**: Entry point of the application.
- **Controller**: Manages the game flow and interactions between different classes.
- **Battle**: Handles the battle mechanics and turn management.
- **Enemy**: Represents the enemies encountered in the game.
- **Item**: Represents items that can be used during battles.
- **Player**: Represents the player character.
- **Boss**: Represents powerful enemies that serve as bosses.
- **Warrior**: A specific class of player with unique abilities.
- **Explorer**: Another class of player with different skills.
- **BattleView**: Displays the current battle status and information to the player.

## Contributing
Feel free to contribute to the project by submitting issues or pull requests. Your feedback and contributions are welcome!