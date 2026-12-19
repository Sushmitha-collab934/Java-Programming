public class LogicalIf{
    public static void main(String[]args){
         //logical operator also use with if .
         //logical operators are often used for access control. 
// For example, to get access to a system, there are specific requirements:
//You must be logged in, and then you either need to be an admin, 
// or have a high security clearance (level 1 or 2).
         int a = 57;
         int b=37;
         int c = 70;
         if(a>b&&a>c){
            System.out.println("A is greater than b and c");// both condition should true
         }
         if(a>b||a>c){
             System.out.println("A is greater than b and c");//atleast one should true
         }
         if(!(a>c)){
             System.out.println("A is greater c");// reverse it (true means false) == reverse !=,> reverse <.
         }
    }
}