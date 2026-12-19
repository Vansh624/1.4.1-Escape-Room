/*
* Problem 1: Escape Room
*
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/

// DESCRIPTION:
// Escape room game where the player moves across a board
// Reads commands and moves the player with if / else if
// Keeps a score and prints it after every move


import java.util.Scanner;

public class EscapeRoom {

    public static void main(String[] args) {

        // welcome message
        System.out.println("Welcome to EscapeRoom!");
        System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
        System.out.println("pick up all the prizes.\n");

        // make the board
        GameGUI game = new GameGUI();
        game.createBoard();

        // one move
        int m = 60;
        // score
        int score = 0;

        // valid commands
        Scanner in = new Scanner(System.in);
        String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
        "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
        "pickup", "p", "quit", "q", "replay", "help", "?"};


        // Command loop
        boolean play = true;
        while (play) {

            // get command
            System.out.print("Enter command: ");
            String input = UserInput.getValidInput(validCommands);

            // check command
            if (input.equals("right") || input.equals("r")) {
                // trap
                if (game.isTrap(m, 0)) {
                    score += game.springTrap(m, 0);
                }
                // move
                score += game.movePlayer(m, 0);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("left") || input.equals("l")) {
                // trap
                if (game.isTrap(-m, 0)) {
                    score += game.springTrap(-m, 0);
                }
                // move
                score += game.movePlayer(-m, 0);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("up") || input.equals("u")) {
                // trap
                if (game.isTrap(0, -m)) {
                    score += game.springTrap(0, -m);
                }
                // move
                score += game.movePlayer(0, -m);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("down") || input.equals("d")) {
                // trap
                if (game.isTrap(0, m)) {
                    score += game.springTrap(0, m);
                }
                // move
                score += game.movePlayer(0, m);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);


            // Jump
            // jump is 2 moves
            } else if (input.equals("jump") || input.equals("jr")) {
                // trap
                if (game.isTrap(2 * m, 0)) {
                    score += game.springTrap(2 * m, 0);
                }
                // move
                score += game.movePlayer(2 * m, 0);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("jumpleft") || input.equals("jl")) {
                // trap
                if (game.isTrap(-2 * m, 0)) {
                    score += game.springTrap(-2 * m, 0);
                }
                // move
                score += game.movePlayer(-2 * m, 0);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("jumpup") || input.equals("ju")) {
                // trap
                if (game.isTrap(0, -2 * m)) {
                    score += game.springTrap(0, -2 * m);
                }
                // move
                score += game.movePlayer(0, -2 * m);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);
            } else if (input.equals("jumpdown") || input.equals("jd")) {
                // trap
                if (game.isTrap(0, 2 * m)) {
                    score += game.springTrap(0, 2 * m);
                }
                // move
                score += game.movePlayer(0, 2 * m);
                // +1 point
                score++;
                // show score
                System.out.print("Score: ");
                System.out.println(score);


            // Pickup
            // prize
            } else if (input.equals("pickup") || input.equals("p")) {
                score += game.pickupPrize();


            // Help
            // list commands
            } else if (input.equals("help") || input.equals("?")) {
                System.out.println("Commands: right(r) left(l) up(u) down(d)");
                System.out.println("jump(jr) jumpleft(jl) jumpup(ju) jumpdown(jd)");
                System.out.println("pickup(p) replay quit(q) help(?)");


            // Replay
            // show steps, reset board
            } else if (input.equals("replay")) {
                System.out.print("Steps: ");
                System.out.println(game.getSteps());
                score += game.replay();
                System.out.print("Score: ");
                System.out.println(score);


            // Quit
            // stop loop
            } else if (input.equals("quit") || input.equals("q")) {
                play = false;


            // Invalid input
            // bad command
            } else {
                score -= 1;
            }
        }


        // end game
        score += game.endGame();

        // final print
        System.out.print("\nFinal score: ");
        System.out.println(score);
        System.out.print("Steps: ");
        System.out.println(game.getSteps());
    }
}
