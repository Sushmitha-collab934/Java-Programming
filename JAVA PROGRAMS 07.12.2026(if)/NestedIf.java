public class NestedIf{
    //if statement inside another if is called nested if.it allows to check nested if only ,the first if condition is true.
    public static void main(String[]args){
         int age=18;
         boolean isCitizen=true;
         if(age>=18){
            System.out.println("Eligible to Vote");
            if(isCitizen){
                System.out.println("you are a citizen,enough to vote");
            }
            else{
                 System.out.println("you are not a citizen,so not enough to vote");

            }
         }
         else{
            System.out.println("Not Eligible to vote");
         }

    }
}
//you can use many nested if you want but not so deep.
//it also work with else,else if.