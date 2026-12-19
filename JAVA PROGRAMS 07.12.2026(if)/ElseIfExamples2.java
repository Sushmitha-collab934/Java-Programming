public class ElseIfExamples2{
    public static void main(String[]args){
        int weather = 1; // 0-rainny,1- sunny,2-cold,
        if (weather==0){
            System.out.println("It is Rainy");
        }
        else if(weather==1){
             System.out.println("It is sunny");
        }
        else{
            System.out.println("It is Cold");
        }
    }
}