package main;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String [] args) {
    	 Scanner sc = new Scanner(System.in);
         Random rand = new Random();

         System.out.println("Welcome to Rock Paper Scissors!");
         System.out.println("Type rock, paper, or scissors. Type exit to quit.");

         while (true) {
             System.out.print("Your move: ");
             String userMove = sc.nextLine();

             if (userMove.equalsIgnoreCase("exit")) {
                 System.out.println("Thanks for playing!");
                 break; // exit loop cleanly
             }

             if (!userMove.equalsIgnoreCase("rock") &&
                 !userMove.equalsIgnoreCase("paper") &&
                 !userMove.equalsIgnoreCase("scissors")) {
                 System.out.println("Invalid move. Try again.");
                 continue;
             }

             int compChoice = rand.nextInt(3);
             String compMove = (compChoice == 0) ? "rock" :
                               (compChoice == 1) ? "paper" : "scissors";

             System.out.println("Computer chose: " + compMove);

             if (userMove.equalsIgnoreCase(compMove)) {
                 System.out.println("It's a tie!");
             } else if ((userMove.equalsIgnoreCase("rock") && compMove.equals("scissors")) ||
                        (userMove.equalsIgnoreCase("paper") && compMove.equals("rock")) ||
                        (userMove.equalsIgnoreCase("scissors") && compMove.equals("paper"))) {
                 System.out.println("You win!");
             } else {
                 System.out.println("You lose!");
             }
         }

         sc.close(); // close only after loop ends
    }
}
