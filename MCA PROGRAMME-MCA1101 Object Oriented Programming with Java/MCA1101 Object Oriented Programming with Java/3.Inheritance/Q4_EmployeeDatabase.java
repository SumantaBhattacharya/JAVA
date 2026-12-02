/*4. An educational institution wishes to maintain a database of its employees. The database is 
divided into a number of classes whose hierarchical relationships are shown below. Write all 
the classes and defines the methods to create the database and retrieve individual information 
as and when needed. 
Write a driver program to test the classes. 
Staff (code, name) 
Teacher (subject, publication) is a Staff 
Officer (grade) is a Staff 
Typist (speed) is a Staff 
RegularTypist (remuneration) is a Typist 
CasualTypist (daily wages) is a Typist.*/

// Staff (code, name) 
class Staff{
    int code;
    String name;

    public Staff(int code, String name){
        this.code = code;
        this.name = name;
    }

    // retrieve individual information
    public void showData() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
    }
}

// Teacher (subject, publication) is a Staff 
class Teacher extends Staff{
    String subject;
    String publication;

    public Teacher(String subject, String publication, int code, String name){
        super(code, name);
        this.subject = subject;
        this.publication = publication;
    }

    public void showData() {
        // super.showData()
        System.out.println("Teacher Code: " + code);
        System.out.println("Teacher Name: " + name);
        System.out.println("Teacher Subject: " + subject);
        System.out.println("Teacher Publication: " + publication);
    }
}

// Officer (grade) is a Staff 
class Officer extends Staff{
    String grade;

    public Officer(String grade, int code, String name){
        super(code, name);
        this.grade = grade;
    }

    public void showData() {
        System.out.println("Officer Code: " + code);
        System.out.println("Officer Name: " + name);
        System.out.println("Officer Grade: " + grade);
    }

}

// Typist (speed) is a Staff 
class Typist extends Staff{
    int speed;

    public Typist(int speed, int code, String name){
        super(code, name);
        this.speed = speed;
    }

    public void showData() {
        System.out.println("Typist Code: " + code);
        System.out.println("Typist Name: " + name);
        System.out.println("Typist Speed: " + speed);
    }
}

// RegularTypist (remuneration) is a Typist 
class RegularTypist extends Typist{
    double remuneration;

    public RegularTypist(double remuneration, int speed, int code, String name){
        super(speed, code, name);
        this.remuneration = remuneration;
    }

    public void showData() {
        System.out.println("Regular Typist Code: " + code);
        System.out.println("Regular Typist Name: " + name);
        System.out.println("Regular Typist Speed: " + speed);
        System.out.println("Regular Typist Remuneration: " + remuneration);
    }
}

// CasualTypist (daily wages) is a Typist.
class CasualTypist extends Typist{
    double daily_wages;

    public CasualTypist(double daily_wages, int speed, int code, String name){
        super(speed, code, name);
        this.daily_wages = daily_wages;
    }

    public void showData() {
        System.out.println("Casual Typist Code: " + code);
        System.out.println("Casual Typist Name: " + name);
        System.out.println("Casual Typist Speed: " + speed);
        System.out.println("Casual Typist Daily wages: " + daily_wages);
    }
}

public class Q4_EmployeeDatabase {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Object Oriented Programming with Java", "Tata McGraw-Hill", 1101, "Sumon Ghosh");
        teacher.showData();

        Officer officer = new Officer("A", 1102 , "Ani");
        officer.showData();

        RegularTypist regularTypist = new RegularTypist(60000, 60, 1103, "Sumanta Bhattacharya");
        regularTypist.showData();

        CasualTypist casualTypist = new CasualTypist(80000, 80, 1104, "Suman Bhattacharya");
        casualTypist.showData();
    }
}
