public class NestedFor{
    public static void main(String[]args){
        int i;
        int j;
        for(i=1;i<=2;i++){ //outer loop
            System.out.println("Its a Outer Loop :"+i);

            for(j=1;j<=2;j++){//Inner loop - executes each time the outer loop iterates.
                System.out.println(" Its a Inner Loop"+j);
            }
            
        }
    }
}