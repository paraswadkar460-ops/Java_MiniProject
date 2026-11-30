class EmployeeInfo {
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
        EmployeeInfo e = new EmployeeInfo();

        e.setEmployeeName("Paras");
        e.setEmployeeId(101);
        e.setAge(20);
        e.setGender("Male");
        e.setEmail("paraswadkar460@gmail.com");
        e.setCity("Pune");
        e.setDepartment("IT");
        e.setDesignation("Software Developer");
        e.setSalary(75000.0);
        e.setCompany("Microdynamic Software");

        System.out.println("Employee Name: " + e.getEmployeeName());
        System.out.println("Employee ID: " + e.getEmployeeId());
        System.out.println("Age: " + e.getAge());
        System.out.println("Gender: " + e.getGender());
        System.out.println("Email: " + e.getEmail());
        System.out.println("City: " + e.getCity());
        System.out.println("Department: " + e.getDepartment());
        System.out.println("Designation: " + e.getDesignation());
        System.out.println("Salary: " + e.getSalary());
        System.out.println("Company: " + e.getCompany());
    }
}
