package AES;
import javax.crypto.*;

public class AES {
    public static void main(String args[]) {
        try {
            String pt = "Mohit";
            SecretKey sk = KeyGenerator.getInstance("AES").generateKey();
            Cipher ec = Cipher.getInstance("AES");
            ec.init(Cipher.ENCRYPT_MODE, sk);
            byte[] b1 = ec.doFinal(pt.getBytes());
            System.out.println(new String(b1));
            ec.init(Cipher.DECRYPT_MODE, sk);
            byte[] b2 = ec.doFinal(b1);
            System.out.println(new String(b2));
        } catch (Exception ex) {
        }
    }
}