Author: Omar Al-Shafe'i
Project: Hexa Game of Life

How to Start

Run the project by pressing Shift + F10 or by executing the main method in the ConwayGame class.
A graphical user interface (GUI) with default grid of 100x100 hexagons will appear with several buttons:

Random – generates a random distribution of cells in the hexagonal grid.

Load – loads a saved game from the text file ConwayGame.txt.

Save – saves the current game state to ConwayGame.txt.

Start – begins the animation. Once clicked, the button changes to Stop, which halts the animation.

Next – advances the simulation by one step.

Clear – resets the game to its initial empty state.

Controls

To the right of the Clear button, there is a Speed slider. Moving the slider to the right makes the animation slower; moving it to the left makes it faster.

A text field with the placeholder “Enter the size!” allows you to set the variable n, which determines the grid size as n × n. The value of n can be chosen from the range [10, 100].

Statistics

Displayed above the textfield are live statistics about the game:

Alive – number of currently living cells.

Died by underpopulation – total number of cells that have died from having fewer than 2 neighbors.

Died by overpopulation – total number of cells that have died from having more than 3 neighbors.

Reproduced – total number of cells that have been born by having exactly 3 neighbors.

Customization

Below the textfield are two color pickers:

Outside color – sets the background color outside the hexagonal grid.

Stroke color – sets the color of the hexagon borders.
