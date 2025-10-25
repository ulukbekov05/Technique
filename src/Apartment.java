import java.util.Scanner;

class Apartment {
     String title;
     double price;
     String address;



    public Apartment(String title, double price, String address) {
        this.title = title;
        this.price = price;
        this.address = address;
    }

    void payPerMonth(int Count) {
        double Student = price / Count;
        System.out.println("1 student pay month: " +(int)Student + " som");
    }






    @Override
    public String toString() {
        return "Apartment{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", address='" + address + '\'' +
                '}';
    }
}