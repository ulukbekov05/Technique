class Student {
    String fullName;
     String phoneNumber;
      String address;
     double bankAccount;

    public Student(String fullName, String phoneNumber, String address, double bankAccount) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.bankAccount = bankAccount;
    }

    public void live_month(double month){
        double live = bankAccount / month;
        System.out.println(fullName+" live month: "+(int)live);
    }



    @Override
    public String toString() {
        return "Student{" +
                "fullName='" + fullName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", bankAccount=" + bankAccount +
                '}';
    }
}