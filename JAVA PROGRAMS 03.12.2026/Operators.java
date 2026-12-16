//Operators -intro

public class Operators{
    public static void main(String[]args){
              int a=50;
              int b=60;
    //Operators are used to perform operations on variables and values
              int add = 50+60;//operators used to add two values
              System.out.println(add);

              int sum=a+5;
//also it can also be used to add together a variable and a value, 
// or a variable and another variable
              int sum2=sum+b;
              int sum3=sum2+sum2;
              System.out.println(sum);
              System.out.println(sum2);
              System.out.println(sum3);

              int  x = 10;
              int y= 3;
              System.out.println(x/y);
              //print 3 because both are int datatypes java ignores decimal points.
              int x1 =10;
              float y1=3.0f;
              System.out.println(x1/y1);//print 3.3333 because there is different datatypes(int)and(float)

    }
}