package DiffieHellman;
import java.util.*;
class DiffieHellman
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A's prime number");
        int n = sc.nextInt();

        System.out.println("Enter B's prime number");
        int g = sc.nextInt();

        System.out.println("Enter A's secret key");
        int x = sc.nextInt();
        System.out.println("This key is sent to B");

        System.out.println("Enter B's secret key");
        int y = sc.nextInt();
        System.out.println("This key is sent to A");

        int A = (int)(Math.pow(g, x) % n);
        int B = (int)(Math.pow(g, y) % n);

        int Ka = (int)(Math.pow(B, x) % n);
        int Kb = (int)(Math.pow(A, y) % n);

        System.out.println("A's key is " + Ka);
        System.out.println("B's key is " + Kb);

        sc.close();
    }
}
