

class Teacher{
    String name ="Hitesh sir";
    void teacher(){
        System.out.println("teacher is teaching..");
    }

}
class Student{
    String name="Shrutika";
    void lear(Teacher t){
        System.out.println(this.name + "is learning From " + t.name);
    }
}
public class Association {
    public static void main(String[] args) {
    
        Teacher t = new Teacher();
        Student s = new Student();
        s.lear(t);

        
    }
}
