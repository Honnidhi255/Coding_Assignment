class Animal{
    Animal(){
        System.out.println(" Animals are lovable.");
    }
    Animal(String st,String s){
        System.out.println(st +"says"+ s);
    }
}
 public class prg11{
    public static void main(String[] args) {
        Animal a=new Animal();
        Animal a1=new Animal("Pig","oink-oink!!");
    }
}