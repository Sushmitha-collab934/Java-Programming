public class IfExamples3{
    public static void main(String[]args){
        int a = 18;
        int myage = 20; // if(condition){}
        // else{}- runs the block of code when the if condition id false.
        if(myage>=a){
            System.out.println("Eligible to vote");
        }
        else{
            System.out.println("Not Eligible to Vote"); 
        }
    }
}