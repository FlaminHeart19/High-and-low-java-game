
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        //カードは1から9まで作成
        int currentCard = 1;
        int nextCard = 1;
        
        //ランダムに1枚目のカード作成
        currentCard = (int) (Math.random()*9) +1;

        //ランダムに2枚目のカード作成
        do {
            nextCard = (int) (Math.random()*9)+1;
        } while (nextCard == currentCard);

          //title
        String title;
          title = "*   High & Low   *";
        System.out.println("****************");
        System.out.println(title);
        System.out.println("****************");
        while (true) {
            System.out.println();
        System.out.println("************       ************");
        System.out.println("*          *       *     *    *");
        System.out.println("*     "+currentCard+"    *       *     *    *");
        System.out.println("*          *       *     *    *");
        System.out.println("*          *       *     *    *");
        System.out.println("************       ************");

        System.out.println(" High  or Low  ?(h/l)>");
        char choice = sc.next().charAt(0);

        //結果の表示
        System.out.println("[結果表示]");
        System.out.println();
        System.out.println("************       ************");
        System.out.println("*          *       *          *");
        System.out.println("*     "+currentCard+"    *       *    "+nextCard+"     *");
        System.out.println("*          *       *          *");
        System.out.println("*          *       *          *");
        System.out.println("************       ************");
        //答えがあっていたかどうか確認する
        if((choice == 'h' && nextCard > currentCard) || (choice == 'l' && nextCard < currentCard)) {
            System.out.println("You win !\n");

            //次のラウンドに進む
            currentCard = nextCard;

            do {
                nextCard = (int) (Math.random()*9)+1;
            } while (nextCard == currentCard);
            
        }else{
            System.out.println("You Lose...");
            break;
            }
            
        }
        System.out.println("--ゲーム終了--");
        sc.close();
        

    }
}

