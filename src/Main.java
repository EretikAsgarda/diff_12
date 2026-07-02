//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // ---------------------- Задание 1 ----------------------
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";

        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        // ---------------------- Задание 2 ----------------------
        // Можно было бы переиспользовать переменные, но для наглядности оставим отдельные
        String firstName2 = "Ivan";
        String middleName2 = "Ivanovich";
        String lastName2 = "Ivanov";

        String fullName2 = lastName2 + " " + firstName2 + " " + middleName2;
        String fullNameUpper = fullName2.toUpperCase();

        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpper);

        // ---------------------- Задание 3 ----------------------
        String firstName3 = "Семён";
        String middleName3 = "Семёнович";
        String lastName3 = "Иванов";

        // Исправлено: правильное имя переменной — fullName3 (без цифры внутри имени)
        String fullName3 = lastName3 + " " + firstName3 + " " + middleName3;

        // Замена всех «ё» на «е» именно в этой строке
        String fullNameFixed = fullName3.replace('ё', 'е');

        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameFixed);
    }
}