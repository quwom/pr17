public class Task_3 {
    public static void main(String[] args) {
        System.out.println(numberOfRepeats("раз, два, три, раз, раз", "раз"));
    }

    static int numberOfRepeats(String text, String substring) {
        int count = 0;
        // код метода
        StringBuilder string = new StringBuilder(text);
        while (string.indexOf(substring) != -1) {
            count += 1;
            string.delete(string.indexOf(substring), string.indexOf(substring) + substring.length() + 1);
        }
        return count;
    }
}
