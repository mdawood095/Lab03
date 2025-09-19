public class Student {
    private static int counter = 1; // for auto ID
    private String studentId;
    private String name;
    private String gender;
    private Date dateOfBirth;
    private String address;


    public Student() {
        this.studentId = generateId();
        this.name = "Unknown";
        this.gender = "Unknown";
        this.dateOfBirth = new Date(1, 1, 2000);
        this.address = "Not specified";
    }


    public Student(String studentId, String name, String gender, Date dateOfBirth, String address) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
    }


    public Student(String name, String gender, Date dateOfBirth, String address) {
        this.studentId = generateId();
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
    }


    public Student(Student other) {
        this.studentId = other.studentId;
        this.name = other.name;
        this.gender = other.gender;
        this.dateOfBirth = other.dateOfBirth; // shallow copy is fine
        this.address = other.address;
    }


    private String generateId() {
        return String.format("SP25-BCS-%03d", counter++);
    }


    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean equals(Student s) {
        return this.studentId.equals(s.studentId) &&
               this.name.equals(s.name) &&
               this.gender.equals(s.gender) &&
               this.dateOfBirth.equals(s.dateOfBirth) &&
               this.address.equals(s.address);
    }


    public String toString() {
        return String.format("ID: %s\nName: %s\nGender: %s\nDOB: %s\nAddress: %s\n",
                studentId, name, gender, dateOfBirth.toString(), address);
    }
}
