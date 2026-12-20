public class ContinueWhile2{
    public static void main(String[]args){
        int i=0;
        while(i<=7){
             if(i==4){
                i++;//it's mandatory increment before continue.
                //  because if i==4 the condition true.
//it again go back to the condition and skip remaning statement without increment so it cause increment.
                continue;
             }
             System.out.println(i);
             i++;

        }
    }
}