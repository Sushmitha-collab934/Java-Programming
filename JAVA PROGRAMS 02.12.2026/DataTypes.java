// calculate and output the total cost of a number of items
public class DataTypes{
    public static void main(String[]args){
        int items= 60;
        float costPerItems = 19.1f;
        float totalCost = items * costPerItems;
        char currency = '$';
    
        System.out.println("Items = "+items);
        System.out.println("Cost of Per Item = " +costPerItems+currency);
        System.out.println("Total Cost = "+totalCost+currency);
        
    }
}