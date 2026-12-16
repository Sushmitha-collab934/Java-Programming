public class TypeCasting{
    public static void main(String[] args){
        //Widening Casting(automatic)-small to large size
        int myInt=20;
        double myDouble=myInt; // int to double

        char mychar ='O';
        int myInt1=mychar;// char to int

        System.out.println("Double :"  +myDouble);
        System.out.println("Int :" +myInt1);

        //Narrowing Casting(manual)-large to small size
        float myFloat=9.78f;
        int myInt2=(int)myFloat; //float to int

        double myDouble2=9.788888;
        int myInt3=(int)myDouble2;//double to int
        
        System.out.println("Int :" +myInt2);
        System.out.println("Int :" +myInt3);
    }
}