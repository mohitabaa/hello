package RSA;
import java.util.*;

class RSA {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 Prime nos");
        int p = sc.nextInt();
        int q = sc.nextInt();

        int n = p * q;
        int fi = (p - 1) * (q - 1);

        System.out.println("Public key is (" + n + "," + fi + ")");
        System.out.println("Private key is (" + n + "," + fi + ")");

        System.out.println("\nMessage is:");
        int m = sc.nextInt();

        int c = (int) (Math.pow(m, fi)) % n;
        System.out.println("\nEncrypted Message is: " + c);

        int x = (int) (Math.pow(c, fi)) % n;
        System.out.println("\nDecrypted Message is: " + x);
    }

    static int findD(int e, int fi) {
        int x;
        for (int i = 1; i <= fi; i++) {
            x = (i * e) % fi;
            if (x == 1)
                return i;
        }
        return 0;
    }

    static int findGCD(int number1, int number2) {
        if (number2 == 0) {  
            return number1;
        }
        return findGCD(number2, number1 % number2);
    }
}
