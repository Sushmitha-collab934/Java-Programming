public class Maths{
    public static void main(String[]args){
              //Math class is a method used to perform mathematical tasks on number.
              int a = 50;
              int b = 76;

              System.out.println("Maximum Number = "+Math.max(a,b));//Math.max(x,y)
              System.out.println("Minimum Number = "+Math.min(a,b));//Math.min(x,y)

              //Math.abs()- returns absolute positive number of the given number
              float x = -5.677f;
              System.out.println("Absolute ="+Math.abs(x));

              int x1=81;
              System.out.println("Square root of "+x1+"is :"+Math.sqrt(x1));//Math.sqrt()(square root)

              //Math.pow(x,y) x 
              System.out.println("3 Power 7 ="+Math.pow(3,7));

              //Rounding methods 
              //1.round

              System.out.println(Math.round(7.5)); //round(normal)
              System.out.println(Math.round(7.1));

              //2.ceil()-rounds upwards to the next integer value or keep same integer values.
              System.out.println(Math.ceil(6.4));//rounds up 6.4 means 7
              System.out.println(Math.ceil(5.0));//5.0

              //3.floor()-rounds downwards to the next intger value or keep same integer value.
              System.out.println(Math.floor(6.4));//rounds downs 6.4 means 6.0
              System.out.println(Math.floor(5.0));//5.0

              //Random() gives in double .so type cast to get as int.
              System.out.println(Math.random());

              //random number b/w 0 to 10;

              System.out.println((int)(Math.random()*10));

              //random number b/w 0 to 100;
              System.out.println((int)(Math.random()*100));

              //random number b/w 1 to 100;
              System.out.println((int)(Math.random()*100)+1);


             







    }
}