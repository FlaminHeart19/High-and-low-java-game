import java.util.Random;
import java.util.Scanner;

public class HighLowGame {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //title
        String title;
        title = "*   High & Low   *";
        System.out.println("****************");
        System.out.println(title);
        System.out.println("****************");

        int currentCard = random.nextInt(9)+1;
        boolean playing = true;

        while (playing) {
            //Printing first card
            printCards(currentCard, "?");


            System.out.print("High or low (h/l)>>");
            char choice = scanner.next().charAt(0);
            
            //Print next card
            int nextCard = random.nextInt(9)+1;

            //Displaying Second Card
            printCards(currentCard, String.valueOf(nextCard));

            if ((choice== 'h' && nextCard > currentCard) || (choice == 'l' && nextCard < currentCard)) {
                System.out.println("You win! Next round.\n");
            currentCard = nextCard;

            }else if (nextCard ==currentCard) {
                System.out.println("You win! Next round.\n");
            } else {
                System.out.println("You Lose! Game over.");
                playing = false;
            }
            
        }
        scanner.close();
        System.out.println("Game over! Thank you for playing!");
    }
    private static void printCards(int card1, String card2) {
        System.out.println();
        System.out.println("************       ************");
        System.out.println("*          *       *          *");
        System.out.println("*     "+card1+"    *       *    "+card2+"     *");
        System.out.println("*          *       *          *");
        System.out.println("************       ************");

    }
}