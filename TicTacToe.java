import java.util.*;

public class TicTacToe {

    static String[] board;
    static String turn;

    // Checking winner as much possible

    static String checkWinner() {
        for (int i = 0; i < 8; i++) {
            String line = null;

            switch (i) {
                case 0:
                    line = board[0] + board[1] + board[2];
                    break;
                case 1:
                    line = board[3] + board[4] + board[5];
                    break;
                case 2:
                    line = board[6] + board[7] + board[8];
                    break;
                case 3:
                    line = board[0] + board[3] + board[6];
                    break;
                case 4:
                    line = board[1] + board[4] + board[7];
                    break;
                case 5:
                    line = board[2] + board[5] + board[8];
                    break;
                case 6:
                    line = board[0] + board[4] + board[8];
                    break;
                case 7:
                    line = board[2] + board[4] + board[6];
            }

            // For X winner
            if (line.equals("XXX")) {
                return "X";
            }
            // For O winner
            else if (line.equals("OOO")) {
                return "O";
            }
        }

        for (int i = 0; i < 9; i++) {
            if (Arrays.asList(board).contains(String.valueOf(i + 1))) {
                break;
            } else if (i == 8) {
                return "draw";
            }
        }

        return null;

    }

    // To print the Game board
    static void printBoard() {
        IO.println("|---|---|---|");
        IO.println("| " + board[0] + " | " + board[1] + " | " + board[2] + " |");
        IO.println("|-----------|");
        IO.println("| " + board[3] + " | " + board[4] + " | " + board[5] + " |");
        IO.println("|-----------|");
        IO.println("| " + board[6] + " | " + board[7] + " | " + board[8] + " |");
        IO.println("|---|---|---|");
    }

        // Computer Move method for single player
    static void computerMove() {
        // 1. Check if Computer ("O") can win on this move
        for (int i = 0; i <= 8; i++) {
            if (board[i].equals(String.valueOf(i + 1))) {
                board[i] = "O";
                if ("O".equals(checkWinner())) {
                    return;
                }
                board[i] = String.valueOf(i + 1); // Undo test move
            }
        }

        // 2. Check if Player ("X") can win next move and block them
        for (int i = 0; i <= 8; i++) {
            if (board[i].equals(String.valueOf(i + 1))) {
                board[i] = "X";
                if ("X".equals(checkWinner())) {
                    board[i] = "O"; // Block the winning slot
                    return;
                }
                board[i] = String.valueOf(i + 1); // Undo test move
            }
        }

        // 3. Take the center (slot 5 / index 4) if available
        if (board[4].equals("5")) {
            board[4] = "O";
            return;
        }

        // 4. Take an available corner (slots 1, 3, 7, 9)
        int[] corners = {0, 2, 6, 8};
        for (int corner : corners) {
            if (board[corner].equals(String.valueOf(corner + 1))) {
                board[corner] = "O";
                return;
            }
        }

        // 5. Fallback: Pick any remaining random empty slot
        Random rand = new Random();
        while (true) {
            int index = rand.nextInt(9);
            if (board[index].equals(String.valueOf(index + 1))) {
                board[index] = "O";
                return;
            }
        }
    }


    void main() {
        Scanner in = new Scanner(System.in);
        String playAgain;
        boolean vsComputer;

        board = new String[9];
        do {

            turn = "X";
            String winner = null;

            for (int i = 0; i < 9; i++) {
                board[i] = String.valueOf(i + 1);
            }

            IO.println("Welcome to  3x3 Tic Tac Toe.");
            printBoard();
            
            IO.println("Please Choose Any of one Game Mode Below Down.");
            IO.println("----------------------------------------------");
            IO.println("1. Play with Friend.");
            IO.println("2. Play with Computer.");
            int choice=in.nextInt();
            vsComputer=(choice==2);

            IO.println("X will play first. Enter a slot number to place X in:");

            while (winner == null) {
                if (vsComputer && turn.equals("O"))
                {
                    IO.println();
                    IO.println("Computer 🖥️ is making a move...");
                    
                    computerMove();
                    turn ="X";
                    printBoard();
                    winner=checkWinner();
                }
                else{
                int numInput;

                try {
                    numInput = in.nextInt();

                    // Check range
                    if (!(numInput > 0 && numInput <= 9)) {
                        IO.println("Invalid input; re-Enter slot number:");
                        continue;
                    }

                    // Check if slot is available

                    if (board[numInput - 1].equals(String.valueOf(numInput))) {
                        board[numInput - 1] = turn;

                        // Toggle turn
                        turn = turn.equals("X") ? "O" : "X";

                        printBoard();

                        winner = checkWinner();
                    } else {
                        IO.println("Slot already taken; Re-enter slot number:");
                    }
                } catch (InputMismatchException e) {
                    IO.println("Invalid input; Re-enter slot number:");

                    // Consume invalid input to prevent infinite loop
                    in.nextLine();
                }
                }

                if (winner == null) {
                    IO.println(turn + "'s turn; enter a slot number to place " + turn + " in:");
                }
            }
            // Final result

            if (winner.equalsIgnoreCase("draw")) {
                IO.println("It's a draw! Thanks for playing.");
            } else {
                IO.println("Congratulations ! 🎉 Player " + winner + "'s have won! Thanks for playing");
            }

            IO.println("Do you want to play again ? (Yes/No): ");
            playAgain = in.next();
        } while (playAgain.equalsIgnoreCase("yes") || playAgain.equalsIgnoreCase("y"));

        in.close();
    }
}
