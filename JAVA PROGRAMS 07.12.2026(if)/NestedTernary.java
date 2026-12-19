public class NestedTernary{
    public static void main(String[]args){

        int num=3;
        String a = (num>0)?"Positive number":
                   (num<0)?"Negative number":
                    "Zero";
        System.out.println(a);//use nested ternary in short and simple choice orelse use if else.

    }
}