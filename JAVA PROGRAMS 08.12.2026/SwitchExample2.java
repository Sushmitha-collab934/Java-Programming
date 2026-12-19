public class SwitchExample2{
    public static void main(String[]args){
         int choice= 2;
         switch(choice){
            case 1:
                System.out.println("You Ordered Pizza");
                break;//mandatory
            case 2:
                System.out.println("You Ordered Burger");
                break;
            case 3:
                System.out.println("You Ordered Coffee");
                break;
            case 4:
                System.out.println("You Ordered Dosa");
                break;
            default:
                System.out.println("Nothing You Ordered");
            
         }
    }
}