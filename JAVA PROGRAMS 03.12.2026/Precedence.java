public class Precedence{
    public static void main(String[]args){

        //Java follows order of operations
        int a =5;
        int b=11;
        int c =3;
        int  d = a*b+c; //multiplication happens before addition (highest precedence)
        int  value= a*(b+c); 
//if we want to perform addition we should add paranthesis(1st highest precedence)
//paranthesis is must
        int sum = a+b-c;//it perform from left hand side (same precedence for both + and -)
        System.out.println(d);
        System.out.println(value);
        System.out.println(sum);
          
    }
}