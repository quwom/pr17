public class Task_6 {
    public static void main(String[] args) {
        GradesReversed gradesReversed = new GradesReversed();
        String[] strMass = {"Вероника Чехова физика — Безупречно",
                "Анна Строкова математика — Потрясающе", "Иван Петров геометрия — Безупречно"};
        System.out.println(gradesReversed.serializeGrades(strMass));
    }
}

class GradesReversed {

    private String gradeStringToInt(String grade) {
        switch (grade) {
            case "Безупречно": {
                return "5";
            }
            case "Потрясающе": {
                return "4";
            }
            case "Восхитительно": {
                return "3";
            }
            case "Прекрасно": {
                return "2";
            }
            default:
                return "1";
        }
    }

    public String serializeGrades(String[] grades) {
       // реализуйте метод здесь
        StringBuilder resultString = new StringBuilder();
        for(String item : grades) {
            item = item.replace(" — ", " ");
            item = item.replace(" ", ",");
            item = item.toLowerCase();
            resultString.append(item + ";");
        }
        return resultString.toString();
    }

}
