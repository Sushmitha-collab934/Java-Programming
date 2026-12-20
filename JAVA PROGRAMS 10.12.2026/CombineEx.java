public class CombineEx{
    public static void main(String[]args){
        for(int i=0;i<=10;i++){
            //combine break and continue.
            if(i>5){
                break;
            }
            if(i==6){
                continue;
            }
            System.out.println(i);
    
        }
    }
}