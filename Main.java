import java.util.List;
import java.util.Arrays;
public class Main {

   public static void errorMessage() {
      System.out.println("Error, please enter a valid date");
   }
   public static void errorMessage2() {
      System.out.println("Error, this day does not exist for this month");
   }
   public static void dateIsBefore(int d1, int m1, int d2, int m2) {
      List <Integer> valid_months31 = Arrays.asList(1, 3, 5, 7, 8, 10, 12);
      List <Integer> valid_months30 = Arrays.asList(4, 6, 9, 11);
      if ((valid_months31.contains(m1) && d1 > 31) || (valid_months30.contains(m1) && d1 > 30)) {
         errorMessage2();
         return;
      }
      if ((valid_months31.contains(m2) && d2 > 31) || (valid_months30.contains(m2) && d2 > 30)) {
         errorMessage2();
         return;
      }
      if (((m1 == 2) && (d1 > 29)) || ((m2 == 2) && (d2 > 29))) {
         errorMessage2();
         return;
      }
      if (m1 > 12 || m2 > 12 || d1 < 1 || d1 > 31 || d2 < 1 || d2 > 31) {
         errorMessage();
      }
         else if (m1 > m2) {
            System.out.println("The second date comes before the first");
         } 
         else if (m1 == m2) {
            if (d1 > d2) {
               System.out.println("The second date comes before the first");
            } 
            else if (d1 == d2) {
               System.out.println("The dates are the same");
            } 
            else {
               System.out.println("The first date comes before the second");
            }
         } 
         else {
            System.out.println("The first date comes before the second");
         }
      }
   public static void main(String[] args) {
      dateIsBefore(30, 2, 8, 8);
   }
}