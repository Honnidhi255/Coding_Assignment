class A{

    void sum(int a,int b){
        int p=a+b;
        System.out.println("The Sum of Two int Numbers:"+ p);
    }
}
class B extends A{
    void sum(double a,double b){
        double p=a+b;
        System.out.println("The sum of double numbers is:"+p);
    }
}   
class C extends B{
    void sum(int a,double b){
     double p=a+b;
     System.out.println("The sum of a int and a decimal number is:"+p);
    }
}
class prg10{
    public static void main(String[] args) {
        C c=new C();
        c.sum(10,13.6785);
        c.sum(3,4);
    }
}

    

