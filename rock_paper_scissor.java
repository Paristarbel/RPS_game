import java.util.Random;
import java.util.Scanner;

public class rock_paper_scissor {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        String play_again="";

        do {
            System.out.println("***********************************");
            System.out.println("WELCOME TO THE BROSKI ROCK,PAPER,SCISSORS✊✋✌️");
            System.out.println("***********************************");

            // Ask FIRST, then input
            System.out.println("1. Rock, 2. Paper or 3. Scissors? (choose 1-3): ");
            int player = scanner.nextInt();

            String answer = "";

            switch(player){
                case 1 -> answer = "Rock";
                case 2 -> answer = "Paper";
                case 3 -> answer = "Scissors";
                default -> {
                    System.out.println("Incorrect input!!!");
                    continue;
                }
            }

            // Computer choice
            String[] choices = {"Rock","Paper","Scissors"};
            Random rand = new Random();
            String randomChoices = choices[rand.nextInt(choices.length)];

            System.out.println("Computer thinking...\n");
            System.out.println("Computer chose: " + randomChoices);

            // Compare (FIXED: using .equals())
            if(answer.equals(randomChoices)){
                System.out.println("Draw");
            }
            else if(answer.equals("Rock")){
                if(randomChoices.equals("Paper")){
                    System.out.println("You Lose!!");
                }
                else {
                    System.out.println("You Win!");
                }
            }
            else if(answer.equals("Paper")){
                if(randomChoices.equals("Rock")){
                    System.out.println("You Win!");
                }
                else {
                    System.out.println("You Lose!");
                }
            }
            else if(answer.equals("Scissors")){
                if(randomChoices.equals("Rock")){
                    System.out.println("You Lose!");
                }
                else {
                    System.out.println("You Win!");
                }
            }

            // FIX: clear buffer before nextLine()
            scanner.nextLine();

            System.out.println("Want to play again? (y/n)");
            play_again = scanner.nextLine().toLowerCase();

        } while(play_again.equals("y"));

        scanner.close();
    }
}