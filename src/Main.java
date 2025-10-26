import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Apartment apartment1 = new Apartment("Elite House", 60000, "Чүй 120");
        Apartment apartment2 = new Apartment("Golden Plaza", 90000, "Исанова 45");

        Apartment[] apartments = {apartment1, apartment2};

        Student student1 = new Student("Асан уулу Нурбек", "0500123456", "Чүй 120", 300000);
        Student student2 = new Student("Токтосун кызы Айжан", "0500345678", "Чүй 120", 450000);
        Student student3 = new Student("Жумаш уулу Азамат", "0500789123", "Чүй 120", 200000);
        Student student4 = new Student("Калматова Айгерим", "0500112233", "Исанова 45", 700000);
        Student student5 = new Student("Садык уулу Нурсултан", "0500223344", "Исанова 45", 90000);
        Student student6 = new Student("Токтогул уулу Бекжан", "0500334455", "Исанова 45", 900000);

        Student[] students = {student1, student2, student3, student4, student5, student6};

        Scanner sc = new Scanner(System.in);
        System.out.println("write house");
        String write = sc.nextLine();


        for (Apartment apar : apartments) {
            if (apar.title.equalsIgnoreCase(write)) {
                System.out.println(apar);
                 int count = 0;
                for (Student stu : students) {
                    if (apar.address.equalsIgnoreCase(stu.address)) {
                        System.out.println(stu);
                        count++;

                    }
                    stu.live_month(apar.price);
                }

                apar.payPerMonth(count);
            }else {
                System.out.println("мындай дарек жок");
            }
        }
    }
}

