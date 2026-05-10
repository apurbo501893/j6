// interface & static
interface Animal{
    int eyes = 2;
    void walk();
}
interface Herbivore{

}
class Horse implements Animal,Herbivore{
    public void walk(){
        System.out.println("walks on 4 legs");
    }
}
class Student{
    String name;
    static String school;
}

public class five{
    public static void main(String[] args) {
        Horse h1 = new Horse();
        h1.walk();

        Student.school ="jvm";
        Student s1 = new Student();
        s1.name="apurbo";
        System.out.println(s1.school);
    }
}