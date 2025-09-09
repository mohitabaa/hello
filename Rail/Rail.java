public class Rail {
    public static void main(String args[]) {
        String pt = "Good afternoon my name is Mohit";
        int l = pt.length();
        if (l % 2 != 0) {
            pt = pt + "x";
        }
        String ct = "";
        for (int i = 0; i < pt.length(); i = i + 2) {
            ct = ct + pt.charAt(i);
        }
        for (int i = 1; i < pt.length(); i = i + 2) {
            ct = ct + pt.charAt(i);
        }
        System.out.println("Input string: " + ct);
        pt = "";
        for (int i = 0; i < ct.length() / 2; i++) {
            pt = pt + ct.charAt(i);
            pt = pt + ct.charAt(i + (ct.length() / 2));
        }
        System.out.println("Cipher text: " +pt);
    }
}
