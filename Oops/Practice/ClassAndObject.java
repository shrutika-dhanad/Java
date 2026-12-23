class Hello{
    String name;
    int age;


    void printName(String name ){
        System.out.print("name is :" + this.name);
    }
    void printAge(int age){
        System.out.println("Age is :" + this.age);
    }

}


public class ClassAndObject {


    public static void main(String[] args) {
        Hello h1 = new Hello();
        h1.printName("shrutika");
        h1.printAge(21);

    }
}
