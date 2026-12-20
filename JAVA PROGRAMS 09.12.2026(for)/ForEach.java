public class ForEach{
    public static void main(String[]args){
        //for-each used to loop through elements in arrays or (datastructures).
        int[] num ={1,7,8,9,3};
        for(int numbers:num){
            System.out.println(numbers);
        }

        String[] cars ={"BMW"," KIA"," SWIFT"," VOLVO"," FORD"};
        for(String car:cars){
            System.out.print(car);
        }
        
    }
}