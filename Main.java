import java.util.List;
import java.util.Arrays;
public class Main {

   public static void errorMessage() {
      System.out.println("Error, please enter a valid date");
   }
   public static void errorMessage2() {
      System.out.println("Error, this day does not exist for this month");
   }
   public static boolean dateIsBefore(int m1, int d1, int m2, int d2) {
      List <Integer> valid_months31 = Arrays.asList(1, 3, 5, 7, 8, 10, 12);
      List <Integer> valid_months30 = Arrays.asList(4, 6, 9, 11);
      if ((valid_months31.contains(m1) && d1 > 31) || (valid_months30.contains(m1) && d1 > 30)) {
         errorMessage2();
      }
      if ((valid_months31.contains(m2) && d2 > 31) || (valid_months30.contains(m2) && d2 > 30)) {
         errorMessage2();
      }
      if (((m1 == 2) && (d1 > 29)) || ((m2 == 2) && (d2 > 29))) {
         errorMessage2();
      }
      if (m1 > 12 || m2 > 12 || d1 < 1 || d1 > 31 || d2 < 1 || d2 > 31) {
         errorMessage();
      }
      if (m1 > m2) {
         return false;
      } 
      else if (m1 == m2) {
         if (d1 > d2) {
            return false;
         } 
         else if (d1 == d2) {
            return false;
         } 
         else {
            return true;
         }
      } 
      else {
         return true;
      }
      
   }
      
   public static void main(String[] args) {
      System.out.println(dateIsBefore(6, 3, 9, 20));
      System.out.println(dateIsBefore(10, 1, 2, 25));
      System.out.println(dateIsBefore(8, 15, 8, 15));
      System.out.println(dateIsBefore(8, 15, 8, 16));
   }
}