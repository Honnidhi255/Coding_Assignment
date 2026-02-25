class Shape{
    void display(){
        System.out.println("These are the Shapes in the Geometry");
    }
}
class Circle extends Shape{
    @Override
    void display(){
        System.out.println("This is a circle");
    }
}
class Rectangle extends Shape{
    @Override
    void display(){
        System.out.println("This is a rectangle");
    }
}
public class prg14{
    public static void main(String[] args) {
        Shape s;
        s = new Circle();
        s.display();
        s=new Rectangle();
        s.display();
    }
}