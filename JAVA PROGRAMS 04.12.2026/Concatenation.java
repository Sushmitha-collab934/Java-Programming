public class Concatenation{
    public static void main(String[]args){
         String name = "Joy";
         int age = 25;
         String name2 = "Rose";
         System.out.println(name+" "+name2);
         System.out.println(name+" and "+name2+" are best friends");//multiple sentence can asl concatenate.
         System.out.println(name+" is "+age+" Years old");//string concatenation can combine both string and numbers.
         
         //Concat method 
         String a="Java";
         String b="Programming";
         System.out.println(a.concat(b));

         //also add multiple string by chaining concat() :
         String x="Sin";
         String y="dhu";
         String z="ja";
         System.out.println(x.concat(y).concat(z));

    }
}