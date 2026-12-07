public class findsubsets {
    public static void findsubsets(String str, String ans, int index) {
        // base case
        if (index == str.length()) {
            System.out.println(ans);
            return;
        }
        // include the character at the current index
        findsubsets(str, ans + str.charAt(index), index + 1);
        // exclude the character at the current index
        findsubsets(str, ans, index + 1);
    }
    public static void main(String[] args) {
        String str = "abc";
        findsubsets(str, "", 0);
    }
}
