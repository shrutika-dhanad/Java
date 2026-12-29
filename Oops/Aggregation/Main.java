class Teacher {
    String name;

    Teacher(String name) {
        this.name = name;
    }
}

class Department {
    String departmentName;
    Teacher teacher;

    Department(String departmentName, Teacher teacher) {
        this.departmentName = departmentName;
        this.teacher = teacher;
    }

    void display() {
        System.out.println(departmentName);
        System.out.println(teacher.name);
    }
}

public class Main {
    public static void main(String[] args) {

        Teacher t = new Teacher("Rahul");

        Department d = new Department("Computer Science", t);

        d.display();
    }
}