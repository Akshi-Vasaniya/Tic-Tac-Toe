import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe game!!!");
        System.out.println();

        System.out.print("Player-1 select X or O: ");
        Scanner sc = new Scanner(System.in);
        String player1_sign = sc.nextLine();
        String player2_sign;

        if (player1_sign.equalsIgnoreCase("X")) {
            System.out.println("Player-2 you use: O");
            player2_sign = "O";
        } else {
            System.out.println("Player-2 you use: X");
            player2_sign = "X";
        }

        String[][] board = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        printBoard(board);

        System.out.println("Game start =>");

        boolean isContinue = true;
        int counter = 1;
        System.out.println("Select the index b/w 1-9");
        while (isContinue) {
            // Player-1 select the index every round
            System.out.print("Player-1 select the index: ");
            int p1Input = sc.nextInt();
            board = fillBoard(board, p1Input, player1_sign);
            printBoard(board);
            counter++;

            // Start checking for the board for match after 3 rounds
            if (counter > 3) {
                int result = checkBoard(board, player1_sign, player2_sign);
                if (result != 0) {
                    if (result == 1) {
                        System.out.println("Player 1 wins!!!!");
                    } else {
                        System.out.println("Player 2 wins !!!!");
                    }
                    return;
                }
            }

            // After 9 rounds game will over
            if (counter > 9) {
                System.out.println("Game over!! Well played both of you!");
                return;
            }

            // Player-2 will select the index after every round
            System.out.print("Player-2 select the index: ");
            int p2Input = sc.nextInt();
            board = fillBoard(board, p2Input, player2_sign);
            printBoard(board);

            counter++;

            // Start checking for the board for match after 3 rounds
            if (counter > 3) {
                int result = checkBoard(board, player1_sign, player2_sign);

                if (result != 0) {
                    if (result == 1) {
                        System.out.println("Player 1 wins!!!!");
                    } else {
                        System.out.println("Player 2 wins !!!!");
                    }
                    return;
                }
            }
        }
    }

    private static int checkBoard(String[][] board, String play1_sign, String play2_sign) {
        int play1Count;
        int play2Count;
        for (int i = 0; i < board.length; i++) {
            // Checking left to right
            play1Count = 0;
            play2Count = 0;
            for (int j = 0; j < board[i].length; j++) {
                // Checking left to right
                if (play1_sign.equalsIgnoreCase(board[i][j])) {
                    play1Count++;
                } else if (play2_sign.equalsIgnoreCase(board[i][j])) {
                    play2Count++;
                }
            }

            if (play1Count == 3) {
                return 1;
            } else if (play2Count == 3) {
                return 2;
            }

            play1Count = 0;
            play2Count = 0;

            // Checking top to down
            for (int j = 0; j < board[i].length; j++) {
                if (play1_sign.equalsIgnoreCase(board[j][i])) {
                    play1Count++;
                } else if (play2_sign.equalsIgnoreCase(board[j][i])) {
                    play2Count++;
                }
            }

            if (play1Count == 3) {
                return 1;
            } else if (play2Count == 3) {
                return 2;
            }

        }

        // Checking left to right diagonal
        play1Count = 0;
        play2Count = 0;
        for (int i = 0; i < board.length; i++) {
            if (play1_sign.equalsIgnoreCase(board[i][i])) {
                play1Count++;
            } else if (play2_sign.equalsIgnoreCase(board[i][i])) {
                play2Count++;
            }
        }

        if (play1Count == 3) {
            return 1;
        } else if (play2Count == 3) {
            return 2;
        }


        // Checking right to left diagonal
        play1Count = 0;
        play2Count = 0;
        int x = 0;
        for (int j = board.length-1; j > -1; j--) {
            if (play1_sign.equalsIgnoreCase(board[x][j])) {
                play1Count++;
            } else if (play2_sign.equalsIgnoreCase(board[x][j])) {
                play2Count++;
            }
            x++;
        }

        if (play1Count == 3) {
            return 1;
        } else if (play2Count == 3) {
            return 2;
        }
        return 0;
    }

    private static String[][] fillBoard(String[][] board, int index, String sign) {
        if (index >= 1 && index <= 3) {
            board[0][index-1] = sign;
        } else if (index >= 4 && index <=6) {
            board[1][index-3-1] = sign;
        } else if (index >= 7 && index <= 9) {
            board[2][index-7] = sign;
        } else {
            System.out.println("Please select the right index");
        }
        return board;
    }

    private static void printBoard(String[][] board) {
        System.out.println("------------------------");
        for(String[] arr: board) {
            for (String str: arr) {
                System.out.print("|");
                System.out.print("   "+str+"   ");
            }
            System.out.print("|");
            System.out.println();
            System.out.println("------------------------");
        }
    }
}