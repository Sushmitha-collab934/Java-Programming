//var used in ArrayList and Hashmap,java 10(2018)
public class Var{
    public static void main(String[]args){
 //*var is used to declare a variable without specifying its type*//
        var myNum= 29;//int
        var percentage =99.9f; //float 
        var Grade ='B';//char 
        var bool =true;//boolean
        
        var x;//Error:var works only value is initialized.
        var x = 25;//no error
        x = 30;//no error for same datatype declared for variable.
        var x = "Hello";//same variable cannot be declared with different types .


        System.out.println("Mynum"+myNum);
        System.out.println("Percentage"+percentage);
        System.out.println("Grade"+Grade);
        System.out.println("Bool"+bool);
        System.out.println("X"+x);
        
      } 
}