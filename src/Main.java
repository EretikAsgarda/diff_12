//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//----------------------Задание 1
    // Хранение отдельных частей Ф. И. О.
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";


        // Формирование полного Ф. И. О. в формате «Фамилия Имя Отчество»
        String fullName = lastName + " " + firstName + " " + middleName;

        // Вывод результата в консоль
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        //----------------------Задание 2
        // Исходные части Ф. И. О.
        String firstName2 = "Ivan";
        String middleName2 = "Ivanovich";
        String lastName2 = "Ivanov";

        // Формирование полного Ф. И. О. в формате «Фамилия Имя Отчество»
        String fullName2 = lastName2 + " " + firstName2 + " " + middleName2;

        // Преобразование Ф. И. О. в верхний регистр
        String fullNameUpper = fullName.toUpperCase();

        // Вывод результата для отчёта
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpper);

        //----------------------Задание 3
        // Исходные части Ф. И. О.
        String firstName3 = "Семён";
        String middleName3 = "Семёнович";
        String lastName3 = "Иванов";

        // Формирование полного Ф. И. О. в формате «Фамилия Имя Отчество»
        String fullNam3e = lastName3 + " " + firstName3 + " " + middleName3;

        // Замена всех «ё» на «е»
        String fullNameFixed = fullName.replace('ё', 'е');

        // Вывод результата
        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameFixed);
    }
}