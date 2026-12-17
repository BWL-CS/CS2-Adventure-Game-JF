import java.util.Scanner;

public class Main {

   public static void main(String []args) 
   {
      System.out.println("Welcome to The Haunted Mansion...");
      System.out.println("There are strange noises coming from around the house");
      System.out.println("You are standing in the entrence, there are two hallways on each side of you");

      String command = " ";
   

      command = getCommand("Do you want to go to the LEFT hallway to the study(e) or RIGHT towards the kitchen(r)? ");

      if (command.equals("e"))
      {
         System.out.println("You walked towards the study.");
         
      }
      else if (command.equals("r"))
      {
         System.out.println("You walked towards the kithen.")

      }
   }

   

}
