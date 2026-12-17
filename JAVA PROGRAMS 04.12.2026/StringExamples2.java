public  class StringExamples2{
    public static void main(String[]args){
//concatenation(+)
    
    //In string perfoms concatenation.
    String myName ="Sushmitha";
    String myName2="Anjali";
    String fullname=myName+myName2;
    System.out.println("I am "+fullname);

    //In number performs a addition
    int a= 56;
    int b= 30;
    System.out.println("Sum  "+(a+b));// output=86(bracket is important orelse op is 5660(concat))
     
    //one number and one string also performs concatenation
    int age = 20;
    String q = " minutes";
    System.out.println(age+q);


   // String W = "We are the "Vikings"from the north.";
    //System.out.println(W);
    // strings must be written within quotes, 
    // Java will misunderstand this string("Vikings")

    //Special Characters in java -used to avoid some errors;
    String x ="We are the \"Vikings\"from the north.";//  \" double quote
    String y = "It\'s Over"; //  \' single quote
    String z ="the character \\ is called backslash";  // (\\ backslash)- result(\)

    System.out.println(x);
    System.out.println(y);
    System.out.println(z);

    //Escape Sequence
    String a1="Java\nProgram";// \n-newline
    String a2="Java\tProgram";// \t - tab
    String a3="Java\bprogram"; // \b-backspace(delete)
    String a4="Java\fProgram";// \f -moves to nxt page dependent on the terminal)
    String a5="Java\rProgram";// \r-carriage return.

    System.out.println(a1);
    System.out.println(a2);
    System.out.println(a3);
    System.out.println(a4);
    System.out.println(a5);
    




    }
}