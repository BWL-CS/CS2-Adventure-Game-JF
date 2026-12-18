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
         System.out.println("You walked towards the kithen.");

      }

   
      
      command = getCommand ("Do you want to search the DESK (d) or read the NOTE on the table (n)");

      if(command.equals("d"))
      {
         System.out.println("You searched the desk and found a gold key");

         command = getCommand("Do you want to take the key(k) or leave it (l)?");

         if (command.equals("k"))
         {
            System.out.println("You have unlocked a hidden door!");
         }
         
      }
      else if (command.equals("n"))
         {
            System.out.println("You read the note and found a strange message.");

            command = getCommand("Do you want to follow the clue (C) or ignore it(i)");

            if (command.equals("c"))
            {
               System.out.println("The clue led you to a safe behind a picture frame!");
            }
            else if (command.equals("i"))
            {
               System.out.println("You ignored the note and the floor started creaking...");
            }
         }
         if (command.equals("r"))
         {
            System.out.println("Do you want to look inside the CABINETS(g) or look in the trash (t)?");

         if (command.equals("g"))
          {
             System.out.println("You opened the Cabinets and found an old flashlight!");
          }
          else if (command.equals("t"))
          {
            System.out.println("You searched the trash and found an envelope! ");

            command = getCommand("Do you KEEP the envelope(p) or throw it away(w)");

            if (command.equals("p"))
            {
               System.out.println("You kept the envelope and found a key inside!");
               System.out.println("You used the key to escape the mainsion!");
            }
            else 
             
               {
                  System.out.println("You threw away the photo and a clown started chasing you.");
               }
          }

            command = getCommand("Do you want to go to the BASEMENT (b) or go back to the HALLWAY (h)");

          
             if (command.equals("b"))
                {
                  System.out.println("You went to explore the basement");
                  System.out.println("An old TV turned on and a voice wispered 'Now your here you'll never leave"); 
                }
            else 
                {
                   System.out.println("You went back to the hallway and escaped through the front door.");
                   System.out.println("Congrats, you win!");
                }
             
               
         }

         
         
         }
   }

   


public static String getCommand(String prompt) 
    {
       System.out.println("\n▶︎▶︎▶︎ " + prompt);
       Scanner scan = new Scanner(System.in);
       String command = scan.nextLine().toLowerCase();
       scan.close();
       return command;

      }


