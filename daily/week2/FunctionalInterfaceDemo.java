package daily.week2;
@FunctionalInterface
interface FunInte{
    void show();
}
// class Child implements FunInte{
//     @Override
//     public void show(){
//         System.out.println("It is show method");
//     }
// }
public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        FunInte obj =  ()->System.out.println("It is show time !!");
        obj.show();
         
    }
}