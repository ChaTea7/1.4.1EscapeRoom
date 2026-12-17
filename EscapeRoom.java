/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "jump right", "jump left", "jump up", "jump down", "springtrap", "pickup", "p", 
	  "quit", "q", "replay", "help", "?"};
	  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
	  /* Your code here */
    	//Get the input from the user 
		  System.out.println("Enter command: ");
		  String input = UserInput.getValidInput(validCommands); //make all the responses uniform and checks valid input
	
    	// Reset movement changes for this turn
     	px = 0;
     	py = 0;
    	
		// Task 1: Basic movement (by S.B)
		// px controls sideways movement, py controls up and down movement
		//Or is used to make sure all commands are considered and score/player movement is updated accordingly
      if (input.equals("right") || input.equals("r")){
      	px = m;
      	score += game.movePlayer(px,py);
		  }
      else if (input.equals("left") || input.equals("l")){
      	px = -m;
       	score += game.movePlayer(px,py);
		  }
      else if (input.equals("up") || input.equals("u")){
       	py = -m;
       	score += game.movePlayer(px,py);
		  }
      else if (input.equals("down") || input.equals("d")){
       	py = m;
       	score += game.movePlayer(px,py);
		  }
			
		//Task 2: Jump Movement (by C.R)
		// similar to task 1 but the m value is multiplied by 2 for each movement 
		  else if (input.equals("jump") || input.equals("jump right") || input.equals("jr")) {
  			score += game.movePlayer(2 * m, 0);
		  }
		  else if (input.equals("jumpleft") || input.equals("jump left") || input.equals("jl")) {
 			  score += game.movePlayer(-2 * m, 0);
		  }
      else if (input.equals("jumpup") || input.equals("jump up") || input.equals("ju")) {
          score += game.movePlayer(0, -2 * m);
      }
      else if (input.equals("jumpdown") || input.equals("jump down") || input.equals("jd")) {
          score += game.movePlayer(0, 2 * m);
      }
			
		//Task 3: Pick up Prize (by S.B)
		//using or, the prize is picked up 
      else if (input.equals("pickup") || input.equals("p")){
        	score += game.pickupPrize();
      }	

		//Task 4: Trap (by C.R)
		// checks if the game has a trap (if so, will create appropriate animation)
		  else if (input.equals("springtrap")){
        
        if (game.isTrap(0,0)){
          score += game.springTrap(0,0);
        }
        else {
          System.out.println("No trap here.");
          score -= 5;
        }
      
      }
    
		//Task 5: Replay and Quit (by S.B.)
      else if (input.equals("replay")){
      	System.out.println("Current score: " + score);
        score += game.replay();
      	System.out.println("Current step count: " + game.getSteps()); 
      	score = 0;
      }
      
      else if (input.equals("quit") || input.equals("q")){
      	break; 
      }

		//Task 6: Help (by C.R.)	
		  else if (input.equals("help") || input.equals("?")) {
  			System.out.println("Commands:");
  			System.out.println("Commands:");
        System.out.println("Move: right (r), left (l), up (u), down (d)");
        System.out.println("Jump: jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("Other: pickup (p), springtrap, replay, quit (q), help (?)");
  		}
      
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        
