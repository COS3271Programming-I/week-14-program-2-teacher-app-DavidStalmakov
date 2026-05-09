package projectdavid;

//

///// Person Class
class Person {

protected String firstName;
protected String lastName;
protected int age;

public Person(String fName, String lName, int personAge) {
    firstName = fName;
    lastName = lName;
    age = personAge;
}

String getName() {
    return firstName + " " + lastName;
}

int getAge() {
    return age;
}

String getRole() {
    return "";
}
}

///// Student Class
class Student extends Person {

private String major;

public Student(String fName, String lName, int personAge, String studentMajor) {
    super(fName, lName, personAge);
    major = studentMajor;
}

void goToClass() {
    System.out.println(firstName + " is going to " + major + " class.");
}

String getRole() {
    return "student";
}
}

///// Teacher Class
class Teacher extends Person {

private String subject;

public Teacher(String fName, String lName, int personAge, String teacherSubject) {
    super(fName, lName, personAge);
    subject = teacherSubject;
}

void teachClass() {
    System.out.println(firstName + " is teaching " + subject + ".");
}

String getRole() {
    return "teacher";
}
}

public class MyClass {
public static void main(String[] args) {

    Person person1 = new Teacher("Caleb", "Jefferson", 65, "Math");

    Person person2 = new Student("Alex", "Kelly", 17, "Computer Science");

    Person person3 = new Person("Vova", "Zub", 47);

    Person person4 = new Person("Jake", "Palvin", 22);

    
    Person[] people = {person1, person2, person3, person4};

    for (int i = 0; i < people.length; i++) {

        System.out.print("Person " + (i + 1) + ": ");
        System.out.print(people[i].getName());
        System.out.print(", age " + people[i].getAge());

        if (!people[i].getRole().equals("")) {
            System.out.print(", " + people[i].getRole());
        }

        System.out.println();
        System.out.println();
    }
}

}

    
    