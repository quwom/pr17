public class Task_2 {
    public static String[] readPoem() {
        return new String[]{
                "   Это кто там ложку «ложит»?",
                "",
                "   ",
                "Знай, такого быть не может!",
                "  Ложку мы на стол кладём,  ",
                "",
                "А тебя – к обеду ждём."
        };
    }

    public static String fixPoem(String[] poem) {
        // код метода

        String resultString = "";
        for(int i = 0; i < poem.length; i += 1) {
            if(!poem[i].isBlank())
                resultString += poem[i].trim() + "\n";
        }

        return resultString;
    }

    public static void main(String[] args) {
        String[] poem = readPoem();
        String poemAsString = fixPoem(poem);
        System.out.println(poemAsString);
    }
}
