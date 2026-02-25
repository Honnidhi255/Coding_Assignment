class Animal{
    void display1(){
        System.out.println("All Animals are Lovable");
    }
}
class Dog extends Animal{
   
    void display(){
        System.out.println("The animal is a Dog");

    }
}
public class prg13{
    public static void main(String[] args) {
        Dog d=new Dog();
        d.display();
        d.display1();
    }
}