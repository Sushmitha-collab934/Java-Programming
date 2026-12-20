public class BreakWhile{
    public static void main(String[]args){
        int i=0;
        while(i<=10){
            if(i==4){
                break;
            }
            System.out.println(i);
            i++;//mandatory otherwise infinite loop.
        }
    }
}