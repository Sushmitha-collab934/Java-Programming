public class BreakContinue{
    public static void main(String[]args){
//Imagine processing a list of numbers where you want to skip
//   negative values, but stop completely if you find a zero.
      int[] num={2,-1,7,-1,4,0,9,-7};
      for(int number:num){
        if(number<0){
            continue;
        }
        if(number==0){
            break;
        }//op-2,7,4 it breaks 0 and not print 9,-7.
        System.out.println(number);

      }
    }
}