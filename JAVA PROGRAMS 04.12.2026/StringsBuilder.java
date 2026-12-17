public class StringsBuilder{
    public static void main(String[]args){
        //StringBuilder - used to make changes in string

        StringBuilder b =new StringBuilder("Hello");
        b.append("World!!"); //append - call it as many times as you like, and it also works with numbers.
        b.append("2027");
        b.append("Java");
        b.append("Python");
        b.append("Programming");
        b.append("python").append("programming"); // we can also perform append in single line.
        System.out.println(b);

        //In stringbuilder we can also perform

        //1.Insert(position,text)
        StringBuilder sb = new StringBuilder(); //()-empty paranthesis
        sb.append("I Like Cats");
        System.out.println(sb);
        sb.insert(7," black ");
        System.out.println(sb);

         
        //2.replace(start,end,text)
        sb.replace(14,18," dogs");
        System.out.println(sb);

        //3.delete(start,end)
        sb.delete(7,13);
        System.out.println(sb);

        //4.reverse
        sb.reverse();
        System.out.println(sb);

        //tostring() - to convert stringbuilder to string.
        StringBuilder s = new StringBuilder("Hello World!!"); 
        String txt = s.toString();
        System.out.println(txt);
        System.out.println(txt.toUpperCase());//now we can perform touppercase after convert it string.
        


    }
}