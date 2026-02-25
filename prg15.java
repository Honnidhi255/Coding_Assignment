

class sum{

    
    void add(int a, int b) {
        System.out.println("Sum (int): " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("Sum (double): " + (a + b));
    }
}


class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

//Main Class 
public class prg15 {
    public static void main(String[] args) {

        // Method Overloading
        sum ob = new sum();
        ob.add(9, 3);        
        ob.add(3.5, 6.5);   

        // Method Overriding
        Shape s = new Circle();
        s.draw();               
    }
}