
import java.util.Scanner;

class EmployeeInfo1 {

    private String employeeName;
    private int employeeId;
    private int age;
    private String gender;
    private String email;
    private String city;
    private String department;
    private String designation;
    private double salary;
    private String company;

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public int getEmployeeId() {
        return employeeId;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getGender() {
        return gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }

    public void setCity(String city) {
        this.city = city;
    }
    public String getCity() {
        return city;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDepartment() {
        return department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public String getDesignation() {
        return designation;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }

    public void setCompany(String company) {
        this.company = company;
    }
    public String getCompany() {
        return company;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeInfo e1 = new EmployeeInfo();

        System.out.println("Enter First Employee Details:");
        System.out.print("Name: ");
        e1.setEmployeeName(sc.nextLine());
        System.out.print("ID: ");
        e1.setEmployeeId(Integer.parseInt(sc.nextLine()));
        System.out.print("Age: ");
        e1.setAge(Integer.parseInt(sc.nextLine()));
        System.out.print("Gender: ");
        e1.setGender(sc.nextLine());
        System.out.print("Email: ");
        e1.setEmail(sc.nextLine());
        System.out.print("City: ");
        e1.setCity(sc.nextLine());
        System.out.print("Department: ");
        e1.setDepartment(sc.nextLine());
        System.out.print("Designation: ");
        e1.setDesignation(sc.nextLine());
        System.out.print("Salary: ");
        e1.setSalary(Double.parseDouble(sc.nextLine()));
        System.out.print("Company: ");
        e1.setCompany(sc.nextLine());

        EmployeeInfo e2 = new EmployeeInfo();

        System.out.println("\nEnter Second Employee Details:");
        System.out.print("Name: ");
        e2.setEmployeeName(sc.nextLine());
        System.out.print("ID: ");
        e2.setEmployeeId(Integer.parseInt(sc.nextLine()));
        System.out.print("Age: ");
        e2.setAge(Integer.parseInt(sc.nextLine()));
        System.out.print("Gender: ");
        e2.setGender(sc.nextLine());
        System.out.print("Email: ");
        e2.setEmail(sc.nextLine());
        System.out.print("City: ");
        e2.setCity(sc.nextLine());
        System.out.print("Department: ");
        e2.setDepartment(sc.nextLine());
        System.out.print("Designation: ");
        e2.setDesignation(sc.nextLine());
        System.out.print("Salary: ");
        e2.setSalary(Double.parseDouble(sc.nextLine()));
        System.out.print("Company: ");
        e2.setCompany(sc.nextLine());

        EmployeeInfo e3 = new EmployeeInfo();

        System.out.println("\nEnter Third Employee Details:");
        System.out.print("Name: ");
        e3.setEmployeeName(sc.nextLine());
        System.out.print("ID: ");
        e3.setEmployeeId(Integer.parseInt(sc.nextLine()));
        System.out.print("Age: ");
        e3.setAge(Integer.parseInt(sc.nextLine()));
        System.out.print("Gender: ");
        e3.setGender(sc.nextLine());
        System.out.print("Email: ");
        e3.setEmail(sc.nextLine());
        System.out.print("City: ");
        e3.setCity(sc.nextLine());
        System.out.print("Department: ");
        e3.setDepartment(sc.nextLine());
        System.out.print("Designation: ");
        e3.setDesignation(sc.nextLine());
        System.out.print("Salary: ");
        e3.setSalary(Double.parseDouble(sc.nextLine()));
        System.out.print("Company: ");
        e3.setCompany(sc.nextLine());

        System.out.println("\n--- First Employee ---");
        System.out.println("Name: " + e1.getEmployeeName());
        System.out.println("ID: " + e1.getEmployeeId());
        System.out.println("Age: " + e1.getAge());
        System.out.println("Gender: " + e1.getGender());
        System.out.println("Email: " + e1.getEmail());
        System.out.println("City: " + e1.getCity());
        System.out.println("Department: " + e1.getDepartment());
        System.out.println("Designation: " + e1.getDesignation());
        System.out.println("Salary: " + e1.getSalary());
        System.out.println("Company: " + e1.getCompany());

        System.out.println("\n--- Second Employee ---");
        System.out.println("Name: " + e2.getEmployeeName());
        System.out.println("ID: " + e2.getEmployeeId());
        System.out.println("Age: " + e2.getAge());
        System.out.println("Gender: " + e2.getGender());
        System.out.println("Email: " + e2.getEmail());
        System.out.println("City: " + e2.getCity());
        System.out.println("Department: " + e2.getDepartment());
        System.out.println("Designation: " + e2.getDesignation());
        System.out.println("Salary: " + e2.getSalary());
        System.out.println("Company: " + e2.getCompany());

        System.out.println("\n--- Third Employee ---");
        System.out.println("Name: " + e3.getEmployeeName());
        System.out.println("ID: " + e3.getEmployeeId());
        System.out.println("Age: " + e3.getAge());
        System.out.println("Gender: " + e3.getGender());
        System.out.println("Email: " + e3.getEmail());
        System.out.println("City: " + e3.getCity());
        System.out.println("Department: " + e3.getDepartment());
        System.out.println("Designation: " + e3.getDesignation());
        System.out.println("Salary: " + e3.getSalary());
        System.out.println("Company: " + e3.getCompany());

        sc.close();
    }
}
