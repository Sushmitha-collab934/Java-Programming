public class IfExamples2{
    public static void main(String[]args){
          int a = 2;
          int b = 2;
          if(a==b)
          System.out.println("A equals to B"); // if statements without braces.
          //if the statement is only we us if statement without braces{}.

          //but the problem is it takes only the first line after the condition.
          //if some other line run it not care anything which cause unexpected result.

          //ex:
          int x= 56;
          int y= 46;
          if(x>=y)
          System.out.println("A greater than B");
          System.out.println("B is greater");//this line will always run no matter what(not the part of the if)
          // (so this is the potential problem).so using braces is safe way.

          int x1=56;
          int y2=46;
          if (x1>=y2){
            System.out.println("A is greater");
            System.out.println("I am the part of if");
          }
          System.out.println("I am outside , not the part of the if");
    }
}