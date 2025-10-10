
import java.util.*;

public class modulus {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        while (x > y) {
            x -= y;
        }

        System.out.print(x);
    }
}
