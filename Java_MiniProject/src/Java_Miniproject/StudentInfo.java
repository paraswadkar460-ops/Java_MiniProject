class StudentInfo
{
    private int studentId;
    private String name;
    private int age;
    private String gender;
    private String email;
    private String mobile;
    private String address;
    private String course;
    private double fees;
    private double percentage;

    public void setStudentId(int studentId)
    {
        this.studentId = studentId;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public int getAge()
    {
        return age;
    }

    public void setGender(String gender)
    {
        this.gender = gender;
    }

    public String getGender()
    {
        return gender;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getEmail()
    {
        return email;
    }

    public void setMobile(String mobile)
    {
        this.mobile = mobile;
    }

    public String getMobile()
    {
        return mobile;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public String getAddress()
    {
        return address;
    }

    public void setCourse(String course)
    {
        this.course = course;
    }

    public String getCourse()
    {
        return course;
    }

    public void setFees(double fees)
    {
        this.fees = fees;
    }

    public double getFees()
    {
        return fees;
    }

    public void setPercentage(double percentage)
    {
        this.percentage = percentage;
    }

    public double getPercentage()
    {
        return percentage;
    }

    public static void main(String[] args)
    {
        StudentInfo s = new StudentInfo();

        s.setStudentId(2168);
        s.setName("Paras");
        s.setAge(20);
        s.setGender("Male");
        s.setEmail("paraswadkar460@gmail.com");
        s.setMobile("9699218354");
        s.setAddress("Pune");
        s.setCourse("Java Full Stack");
        s.setFees(25000.0);
        s.setPercentage(81.14);

        System.out.println("Student ID: " + s.getStudentId());
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Gender: " + s.getGender());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Mobile: " + s.getMobile());
        System.out.println("Address: " + s.getAddress());
        System.out.println("Course: " + s.getCourse());
        System.out.println("Fees: " + s.getFees());
        System.out.println("Percentage: " + s.getPercentage());
    }
}