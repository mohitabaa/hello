package RC4;
import javax.crypto.*;

public class RC4 {
    public static void main(String args[]) {
        try {
            String pt = "Mohit";
            SecretKey sk = KeyGenerator.getInstance("RC4").generateKey();
            Cipher ec = Cipher.getInstance("RC4");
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