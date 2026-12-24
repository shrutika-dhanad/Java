public class StudentDetails {

    String name;
    int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;

        } else {
            System.out.println("invalid Age");
        }
    }

    public String getName() {
        return name;

    }

    public int getAge() {
        return age;

    }

    public static void main(String[] args) {
        StudentDetails sd = new StudentDetails();
        sd.setName("shrutika");
        sd.setAge(19);
        System.out.println(sd.getName());
        System.out.println(sd.getAge());
    }

}
