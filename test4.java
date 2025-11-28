public class test4 {
    public static void main(String[] args) {


        String text = "arkhiloskalo";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char j = text.charAt(i);

            if (j == 'a' || j == 'e' || j == 'i' || j == 'o' || j == 'u')
            {
                count++;
            }
        }
        System.out.println("ხმოვნების რაოდენობა: " + count);
    }

}
