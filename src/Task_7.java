public class Task_7 {
    public static void printCheck(String[] items) {
        // ваш код
        for(String item : items) {
            String[] strMass = item.split(", ");
            System.out.printf("\n%-10s   %-7s   %-8s", strMass[0], strMass[1], strMass[2]);
        }
    }

    public static void main(String[] args) {
        String[] values = {"Пицца, 1 шт., 310.50", "Чай, 2 шт., 113.30", "Печенье, 1 уп., 75.75"};
        printCheck(values);
    }
}
