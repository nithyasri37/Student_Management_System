package Model;

public class Student {
    private String name;
    private String rollNo;
    private String email;
    private String phoneNumber;

    public Student(String name, String rollNo, String email, String phoneNumber) {
        this.name = name;
        this.rollNo = rollNo;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
