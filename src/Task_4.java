import java.util.Locale;

public class Task_4 {
    public static boolean isPalindromeWord(String str) {
        // ваш код
        String withoutSpacesStr = str.trim();//В задании указано что без пробелов, хотя сомнительно всё это
        withoutSpacesStr = withoutSpacesStr.toLowerCase();//А если так подумать то и регистр должен быть одним
        StringBuilder reverseStr = new StringBuilder(withoutSpacesStr);
        reverseStr.reverse();
        return withoutSpacesStr.equals(reverseStr.toString());
    }

    public static void main(String[] args) {
        System.out.println(isPalindromeWord("Казак"));
        System.out.println(isPalindromeWord("казак"));
        System.out.println(isPalindromeWord("    казак"));
        System.out.println(isPalindromeWord("Казах"));
    }
}
