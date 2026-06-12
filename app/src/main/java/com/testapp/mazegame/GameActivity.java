package com.testapp.mazegame;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.content.Intent;

public class GameActivity extends AppCompatActivity {

    private TextView coordinatesText;
    private TextView roomValueText;
    private TextView mazeText;

    private Button leftButton;
    private Button rightButton;
    private Button upButton;
    private Button downButton;

    // Current player position
    private int currentRow;
    private int currentColumn;

    private final int[][] maze = MazeData.MAZE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        initializeViews();
        findStartRoom();
        updateRoomDisplay();
        setupButtonListeners();
    }

    private void initializeViews() {
        coordinatesText = findViewById(R.id.coordinatesText);
        roomValueText = findViewById(R.id.roomValueText);
        mazeText = findViewById(R.id.mazeText);

        leftButton = findViewById(R.id.leftButton);
        rightButton = findViewById(R.id.rightButton);
        upButton = findViewById(R.id.upButton);
        downButton = findViewById(R.id.downButton);
    }

    // find room containing start marker (16 bit)
    private void findStartRoom() {

        for (int row = 0; row < maze.length; row++) {
            for (int column = 0; column < maze[row].length; column++) {

                if ((maze[row][column] & 16) != 0) {
                    currentRow = row;
                    currentColumn = column;
                    return;
                }
            }
        }
    }

    // assigning actions to direction buttons
    private void setupButtonListeners() {
        leftButton.setOnClickListener(v -> moveLeft());
        rightButton.setOnClickListener(v -> moveRight());
        upButton.setOnClickListener(v -> moveUp());
        downButton.setOnClickListener(v -> moveDown());
    }

    // displayed room information
    private void updateRoomDisplay() {
        int roomValue = maze[currentRow][currentColumn];
        coordinatesText.setText(
                "Row: " + currentRow + "  Column: " + currentColumn
        );

        roomValueText.setText(
                "Room value: " + roomValue
        );
        updateMazeDisplay();
        updateButtonStates();
    }

    /* text representation of the maze
     * P = player position
     * F = finish room (value 0)
     * O = empty room
     */
    private void updateMazeDisplay() {

        StringBuilder builder = new StringBuilder();

        for (int row = 0; row < maze.length; row++) {

            for (int column = 0; column < maze[row].length; column++) {

                if (row == currentRow && column == currentColumn) {

                    builder.append("[P]");

                } else if (maze[row][column] == 0) {

                    builder.append("[F]");

                } else {

                    builder.append("[O]");
                }
            }

            builder.append("\n");
        }

        mazeText.setText(builder.toString());
    }

    // update button availability based on bitmask
    private void updateButtonStates() {

        int roomValue = maze[currentRow][currentColumn];

        // ignore start marker bit (16)
        int doors = roomValue & 15;

        boolean canLeft =
                (doors & 1) != 0 &&
                        currentColumn > 0;

        boolean canRight =
                (doors & 2) != 0 &&
                        currentColumn < maze[0].length - 1;

        boolean canUp =
                (doors & 4) != 0 &&
                        currentRow > 0;

        boolean canDown =
                (doors & 8) != 0 &&
                        currentRow < maze.length - 1;

        updateButtonAppearance(leftButton, canLeft);
        updateButtonAppearance(rightButton, canRight);
        updateButtonAppearance(upButton, canUp);
        updateButtonAppearance(downButton, canDown);
    }

    // set button color and enabled state
    private void updateButtonAppearance(Button button, boolean available) {

        button.setEnabled(available);

        if (available) {
            button.setBackgroundColor(
                    ContextCompat.getColor(
                            this,
                            R.color.available
                    )
            );
        } else {
            button.setBackgroundColor(
                    ContextCompat.getColor(
                            this,
                            R.color.unavailable
                    )
            );
        }
    }

    /**
     * Check if player reached the finish room.
     * room value 0 means the game is won
     */
    private void checkForWin() {

        if (maze[currentRow][currentColumn] == 0) {
            Intent intent =
                    new Intent(
                            GameActivity.this,
                            ResultActivity.class
                    );

            startActivity(intent);
            finish();
        }
    }

    private void moveLeft() {
        currentColumn--;
        checkForWin();
        updateRoomDisplay();
    }

    private void moveRight() {
        currentColumn++;
        checkForWin();
        updateRoomDisplay();
    }

    private void moveUp() {
        currentRow--;
        checkForWin();
        updateRoomDisplay();
    }

    private void moveDown() {
        currentRow++;
        checkForWin();
        updateRoomDisplay();
    }
}

