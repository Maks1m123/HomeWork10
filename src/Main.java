public class Main {
    public static void main(String[] args) {
        System.out.println("Hello SkyPro!");
        //Task 1
        System.out.println("Task1");


        String firstName = "ivan";
        String middleName = "ivanovich";
        String lastName = "ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О.сотрудника — " + fullName);

        //task 2
        System.out.println("Task2");

        fullName = fullName.toUpperCase();
        System.out.println("Данные Ф.И.О.сотрудника для заполнения отчета — " + fullName);

        // Task 3
        System.out.println("Task3");

        String firstName1 = "Семён";
        String middleName1 = "Семёнович";
        String lastName1 = "Иванов";
        String fullName1 = lastName1 + " " + firstName1 + " " + middleName1;
        fullName1 = fullName1.replace("ё", "е");
        System.out.println("Данные Ф.И.О.сотрудника — " + fullName1);


    }


}
