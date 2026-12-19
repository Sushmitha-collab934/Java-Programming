public class IfExamples1{
    public static void main(String[]args){
         //if(condition) - executes block of statement if the condition is true.
                int a =10;
                int b=25;
                if(a<=b){
                    System.out.println("A is Less than or equal to B");
                }

                if(a==b){
                    System.out.println("A equal to B");//op doesn't show anything because it is not equal
                       // using comparison operators.
                }

                boolean isLightOn = true;
                if(isLightOn){
                    System.out.println("Light is On"); //using boolean variables(isLightOn).
                }

                boolean isRaining = true;
                if(isRaining){
                    System.out.println("Raining"); //using boolean variables(isLightOn).
                }
                System.out.println("Not Raining"); // with false value . this line always print even if it is true or false.
                //op- Raining
                //Not Raining


    }
    
    
}