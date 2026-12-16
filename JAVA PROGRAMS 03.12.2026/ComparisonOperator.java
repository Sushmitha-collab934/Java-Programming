public class ComparisonOperator{
    public static void main(String[]args){
          int x = 10,y=20;

          System.out.println(x==y);
          System.out.println(x==10); //Equal to
          System.out.println(x!=20);
          System.out.println(y!=20); //Not Equal
          System.out.println(y>x);  //Greater than
          System.out.println((x>=10)+""+(y<=20));//Greater that or equal to
          //System.out.println((x>=10)(y<=20)); it is syntax error when two boolean give side by side
          System.out.println(x<y);//less than
          System.out.println(y<=20);//Less than or equal to



    }
}