public class SwitchExample1{
    public static void main(String[]args){
      int day=5;
      switch(day){//switch selects one of many code blocks to be executed .
      // used instead of multiple if else.
        case 1 :
            System.out.println("Monday");
            break; // it breaks out the switch block.
        case 2:
            System.out.println("Tuesday");
            break;
         case 3 :
            System.out.println("Wednesday");
            break;
         case 4:
            System.out.println("Thursday");
            break;
        case 5 :
            System.out.println("Friday");
            break;
        case 6 :
            System.out.println("Saturday");
            break;
        case 7 :
            System.out.println("Sunday");
            break;
        default: //run when no match founds,no break requires.
            System.out.println("Invalid");
      }
    }
}