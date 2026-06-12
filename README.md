# Maze Game (Android, Java)

## Simple Maze Game

  ### Features:
- Start screen with Start button
- Maze stored as a 2D integer array
- Bitmask-based room navigation
- One-way movement support
- Direction buttons show available moves
- Boundary validation
- Start room marked using bit 16
- Finish room marked with value 0
- Result screen with Restart and Back to Menu options

  
  ### Maze Rules:
1 = Left

2 = Right

4 = Up

8 = Down

16 = Start Room

The game ends when the player reaches a room with value 0.



## Project Structure

### MainActivity
Main entry screen of the application. Contains a start button that launches the game.

### GameActivity
Core gameplay screen where the maze navigation happens. It handles the player's position, movement logic, and interaction with the maze grid.

### ResultActivity
Displayed when the player reaches the finish room (value 0). It shows the game result and provides options to restart the game or return to the main menu.

### MazeData
Contains the maze layout used in the game. The maze is represented as a 2D integer array where each value uses a bitmask system to define allowed movement directions.

------

### activity_main.xml
Start screen with a title and a button to begin the game.

### activity_game.xml
Main gameplay screen. Shows current position, room value, maze view and four directional buttons for navigation.

### activity_result.xml
Result screen shown when the player reaches the finish. Contains a win message and buttons to restart or return to menu.

### Colors
Button states (available/unavailable) are defined in `res/values/colors.xml` and are used to indicate allowed directions.

