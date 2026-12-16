/*calculate the percentage of a user's score in relation to the maximum score in a game
the result is a floating-point value, rather than an integer */
public class TypeCastingEx{
        public static void main(String[] args){
         int maxScore=600;
         int userScore=550;
         char percent='%';
         double percentage=(double)userScore/maxScore*100;
         System.out.println("Percentage of user score is(floating-point) :"+percentage+percent);
         
         double maxScore1=750.82; //double to int
         double userScore2=532.78;
         int percentage1=(int)(userScore2/maxScore1*100.0d);
         System.out.println("Percentage of user score is (integer) :"+percentage1+percent);
        }
}