public class Main {

   public static void main(String []args) {
      
      // WHILE loops repeat instructions in the loop body
      // as long as a certain CONDITION is TRUE

      // COUNTER-CONTROLLED while loop
      // STEP #1: Initialize control variable
      int count = 2;
      // STEP #2: Test a condition
      while ( count<= 10 ) {
         // Loop body executes while (count <= 10) is TRUE
         System.out.println(count);
         // STEP #2: CHANGE the variable
         count++;

      // FOR LOOPS: when you know HOW MANY TIMES to iterate
      // for (initialize; test condition; change)
      for (int i = 5; i < 27; i++)
         System.out.println(i);
      }
      // Modify the CHANGE step to skip certain numbers
      for ( int i = 0; i <= 10; i+=10 ) {
         System.out.println(i);
      }
      // Watch your INITIAL values and your OPERATOR
      for ( int i = 0; i < 11; i+=2 ) {
         System.out.println(i);
      }
      // this loop did the SAME THING as the loop above it!
      for ( int i = 10; i > 0; i-- ) {
         System.out.println(i);

      if ( i == 1 ) {
         System.out.println("Blast off! ");
      }
   }
      // LOOPS & STRINGS 
      // Use a loop to iterate through each character 
      // in a string object (TRAVERSAL)

      // Use a FOR LOOP to visit "visit ever char"
      String name = "zachary";
      int finalIndex = name.length() - 1;
      System.out.println("Final Index: " + finalIndex);
      
      // Build a reversed String using loop
      String reversed = "";
      for (int i = finalIndex; i >= 0; i--) {
         System.out.println("Current Index: " + i);
         String currentLetter = name.substring(i, i+1); //char at index i
         System.out.println("Current Letter: " + currentLetter);
         reversed += currentLetter;
      }
      System.out.println("Your name backwards: " + reversed);

      // WHILE loops can handle tasks other than when you know
      // how many times to iterate
      


      
   } // END MAIN METHOD
} // END CLASS
