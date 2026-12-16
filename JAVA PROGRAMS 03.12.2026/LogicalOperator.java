public class LogicalOperator{
    public static void main(String[]args){
          int a = 35;
          int b = 45;
          //Logical AND(&&)
          System.out.println((a>40)&&(b>=45)); //false//Returns true if both statements are true or else false
          System.out.println((a>=20)&&(b>=45));//true
          //Logical OR(||)
          System.out.println((a>40)|(b<50));//True  (Returns true if one of the statements is true)
          //Logical NOT(!)
          System.out.println((a>40&&b<50));//False  
          // (Reverse the result, returns false if the result is true)
    }
}