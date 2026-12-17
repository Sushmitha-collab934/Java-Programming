public class Strings{
    public static void main(String[]args){

         String text = "Welcome to Java Programming";
         System.out.println("Text = "+text);//print full text
         System.out.println("Length of the text:"+text.length());
         //print the length of string(count from 1 )

         System.out.println("Uppercase: "+text.toUpperCase());
         //CAPITAL LETTER
         System.out.println("LowerCase: "+text.toLowerCase());
         //small letter

         String text2="Welcome to Java Program";
         System.out.println("Index of Java :"+text2.indexOf("Java"));
 //return the index of (the position) of the first occurrence 
 // of a specified text in a string (including whitespace)
         System.out.println("Index of the word r : "+text2.indexOf("r"));

//access a character at a specific position in a string
         System.out.println(text2.charAt(5));
         System.out.println(text2.charAt(9));

         //equals()
         String b1="Python Java";
         String b2 ="Python Java";
         String b3 ="Java program";
         String b4="Python";
         System.out.println(b1.equals(b2));//compare two strings are equal(true or false)
         System.out.println(b4.equals(b3));

         //trim - remove whitespaces from the beginning and ending

         String x = "  Helloworld  ";
         System.out.println("["+x+"]");
         System.out.println("["+x.trim()+"]");




    }
}