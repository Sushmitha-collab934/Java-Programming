public class ArithmeticOperator{
    public static void main(String[] args){
        int a=50;
        int b=60;

        System.out.println("Addition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("Multiplication:"+(a*b));
        System.out.println("Division:"+(a/b));
        System.out.println("Modulus:"+(a%b));//remainder
        System.out.println("Pre-Increment & decrement:"+(++a)+" "+(--a));//print 50 and stores as 51 and then decrement by 1 and store as 50
        System.out.println("Post-Increment & decrement:"+(a++)+" "+ (a--));//increment by 1 and store as 51+1
    
        System.out.println("Decrement:"+(b--));//decrement by 1  print 60 store as 59
        System.out.println("Decrement:"+(--b));//decrement by 1  print 58

    }
}