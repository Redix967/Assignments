
import java.util.*;

public class main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int x = scan.nextInt();

        while (x != 1) {
            if (x % 2 == 0) {
                x /= 2;
            } else {
                x = (x * 3) + 1;
            }
        }
        System.out.print("Now it's 1");
    }
}
