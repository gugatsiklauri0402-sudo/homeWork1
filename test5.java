public class test5 {
    public static void main(String[] args) {
        String text = "automationTesting";
        int i = 0;
        int count = 0;

        while (i < text.length()) {
            char j = text.charAt(i);

            if (Character.isLetter(j) && !(j == 'a' || j == 'e' || j == 'i' || j == 'o' || j == 'u')){

                count++;
            }
            i++;
        }

        System.out.println( "თანხმოვნების რაოდენობა " + count);
    }

}
