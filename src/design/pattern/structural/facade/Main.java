package design.pattern.structural.facade;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    private static int choice;
    public static void main(String args[]) throws IOException {
        do{
            System.out.println("====================== Mobile shop ==================");
            System.out.println("  1. IPHONE     \n");
            System.out.println("  2. SAMSUNG    \n");
            System.out.println("  3. BLACKBERRY \n");
            System.out.println("  4. EXIT       \n");
            System.out.println("Enter your choice");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            choice = Integer.parseInt(br.readLine());
            ShopKeeper sk = new ShopKeeper();

            switch(choice) {
                case 1:
                {
                    sk.iphoneSale();
                }
                break;
                case 2:
                {
                    sk.samsungSale();
                }
                break;
                case 3:
                {
                    sk.blackberrySale();
                }
                break;
                default:
                {
                    System.out.println("Nothing to purchase");
                }
            }
        }while(choice != 4);
    }

}
