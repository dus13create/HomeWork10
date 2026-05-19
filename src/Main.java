//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //task1
        System.out.println("Задача 1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = firstName + " " + middleName + " " + lastName;
        System.out.println("Ф.И.О. сотрудника- " + fullName);
        //task2
        System.out.println("Задача 2");
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullName.toUpperCase());
        //task3
        System.out.println("Задача 3");
        String fullName2 = "Иванов Семён Семёнович";
        String fullName3 = fullName2.replace("ё", "е");
        System.out.println("Данные Ф. И. О. сотрудника —  " + fullName3);
    }
}