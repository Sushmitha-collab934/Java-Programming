public class Main{
    public static void main(String[]args){
         boolean loggedIn = true;
         boolean isAdmin=false;
         int securityLevel = 3; //level 1=high ,2=low;
         if(loggedIn && (isAdmin||securityLevel<=2)){
            System.out.println("Grant to access");
         }
         else{
            System.out.println("Decline to access");
            
         }


    }
}