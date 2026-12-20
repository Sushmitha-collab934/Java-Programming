public class ContinueWhile{
    public static void main(String[]args){
          int i=1;
          while(i<=10){
            // In continue important point we should increment before continue orelse 
            //continue skips the remaining statements if the condition is true and go back to condition again.
             if(i==7){
                continue;
             }
             System.out.println(i);
             i++;
          }
    }
}