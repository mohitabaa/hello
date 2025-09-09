package vernam;
import java.util.*;

public class vernam {
    public static void main(String args[]) {
        try {
            String pt = "Mohit";
            String key = "XYZHG";
            char ct;
            String ct1 = "";
            for (int i = 0; i < pt.length(); i++) {
                ct = (char) (pt.charAt(i) ^ key.charAt(i));
                ct1 = ct1 + ct;
            }
            System.out.println(ct1);
            String ct2 = "";
            for (int i = 0; i < pt.length(); i++) {
                ct = (char) (ct1.charAt(i) ^ key.charAt(i));
                ct2 = ct2 + ct;
            }
            System.out.println(ct2);
        } catch (Exception ex) {
        }
    }
}
