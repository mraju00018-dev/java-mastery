package daily.week1.Day1Poymorphism;
//Polymorphism : poly = many + morphism = forms
//We have two typesof polymorphism
//1.compile timepoly morphism -> which method or behavior of the class should be executed  is determined at compile time (Overrinding)
class Rectangle{
    int len;
    int wid;
    public Rectangle(){
        this.len=10;
        this.wid=20;
    }
    public Rectangle(int len){
        this.len=len;
        this.wid=len;
    }
    public Rectangle(int len, int wid){
        this.len=len;
        this.wid=wid;
    }
    int area(){
        int area = len*wid;
        return area;
    }
}
public class PolymorphismC {
    public static void main(String[] args) {

        Rectangle r1= new Rectangle();
        Rectangle r2= new Rectangle(30);
        Rectangle r3= new Rectangle(20,40);
        System.out.println("Area of r1 : "+r1.area()+ " | Area of r2 : "+r2.area()+" | Area of r3 : "+r3.area());

    }
}