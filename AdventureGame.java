import java.util.Scanner;

public class AdventureGame {
    public static void main(String[] args) {

// BUILD CLASSES FOR ROOMS-done, PLAYERS-done, NPCS-done, BUTTONS FOR NAVIGATING,
        // HELPING YOUR PLAYER - NOT ALLOWED TO SEARCH A ROOM IF THERE IS A MONSTER PRESENT( by turning off search button) - need to fix and incorporate this into my room nav

// nav for player :
        int currentRow = 0;
        int currentCol = 0;

 //map/layout - new 2D array of Room objects 10x10
        Room[][] map = new Room[10][10];
//my nested for loops populating my array w/ Room objs
        for (int row = 0; row < map.length; row++) {

            for (int col = 0; col < map[row].length; col++) {

                map[row][col] = new Room(row, col);
            }
        }

        // starting message for my player - should add some type of lore or game objective??
        System.out.println("North, south, east or west. Where to? ");
        Scanner scanner = new Scanner(System.in);
        String move = scanner.nextLine();

        //test a locked room
        //map[0][1].setRoomLocked(true);

        // getting into the navigation, rooms needs to be unlocked and column/row # increases/decreases as we move
        // starting with north
        if (move.equalsIgnoreCase("North") && currentRow >= 1) {
            Room nextRoom = map[currentRow-1][currentCol];
            if (nextRoom.getRoomLocked()) {
                System.out.println("That room is locked. Try going in a different direction..");
            } else {
                currentRow--;
                successfulMove(map, currentRow, currentCol);
            }
        }
            else if
                (move.equalsIgnoreCase("north") && currentRow == 0) {
                    System.out.println("You cannot go further north.");
                }


        // navigation south
        if (move.equalsIgnoreCase("south") && currentRow < 9) {
            Room nextRoom = map[currentRow + 1][currentCol];
            if (nextRoom.getRoomLocked()) {
                System.out.println("That room is locked. Try going in a different direction..");
            } else {
                currentRow++;
                successfulMove(map, currentRow, currentCol);
            }
        }  else if
        (move.equalsIgnoreCase("south") && currentRow == 9) {
            System.out.println("You cannot go further south.");
        }
       
        
        
        // navigation east
        if (move.equalsIgnoreCase("east") && currentCol < 9) {
            Room nextRoom = map[currentRow][currentCol + 1];
            if (nextRoom.getRoomLocked()) {
                System.out.println("That room is locked. Try going in a different direction..");
            } else {
                currentCol++;
                successfulMove(map, currentRow, currentCol);
            }
        }  else if
        (move.equalsIgnoreCase("east") && currentCol == 9) {
            System.out.println("You cannot go further east.");
        }

        // navigation west
        if (move.equalsIgnoreCase("west") && currentCol >= 1) {
            Room nextRoom = map[currentRow][currentCol - 1];
            if (nextRoom.getRoomLocked()) {
                System.out.println("That room is locked. Try going in a different direction..");
            } else {
                currentCol--;
                successfulMove(map, currentRow, currentCol);
            }
        } else if
        (move.equalsIgnoreCase("west") && currentCol == 0) {
            System.out.println("You cannot go further west.");
        }
    }
    
    //after a move here is where i stand
    //making this a method so code isnt repetitive
    public static void successfulMove(Room[][] map, int currentRow, int currentCol) {
        Room room = map[currentRow][currentCol];
        System.out.println("You're in room [" + currentRow + "],[" + currentCol + "] there's " + room.getGoldAmount() + " pieces of gold to discover.");
        System.out.println("Checking for monsters..");
        if (room.getNpc() != null) {
            System.out.println("Watch out! There is a monster here. Fight or flight? ");
        } else {
            System.out.println("No worries, no monsters in here. Search for gold, sleep, or move on.");
        }
    }
}

// need to implement inability to sleep in a room when there is monster present, fight/flight, search for gold




// MAP AND NAV - my two dimensional array currentRoom [10][10] my 10 rows & 10 columns

//            Room roomLocation = map[currentRow][currentCol];
  //          System.out.println("Room location: " + roomLocation.getRow() + ", " + roomLocation.getColumn());
    //        System.out.println("Room locked: " + roomLocation.getRoomLocked());
      //      System.out.println("Gold in room: " + roomLocation.getGoldAmount());
        //    System.out.println("Npc presence: " + roomLocation.getNpc());

//code above is done


//PLAYER CLASS stays
// life/hit points, start with 20, starts with 0 gold
// Player player = new Player();

//        System.out.println("Player strength: " + player.getStrength());
//        System.out.println("Player dexterity: " + player.getDexterity());
//        System.out.println("Player intelligence: " + player.getIntelligence());
//        System.out.println("Player health: " + player.getPlayerHitPoints());
//        System.out.println("Player's gold: " + player.getGold());
        //testing hitPoints:
        //int newPlayerHitPoints = player.getPlayerHitPoints();
        // player.setPlayerHitPoints(newPlayerHitPoints); //assigning it my previous line
        //System.out.println(player.getPlayerHitPoints());
        //testing gold 
        //int newPlayerGold = player.getGold() + 5;
        //player.setGold(newPlayerGold);
        //System.out.println(player.getGold());
        
        // strength - roll a 6 sided die 3 times and add together
        // dexterity - roll a 6 sided die 3 times and add together
        // intelligence - roll a 6 sided die 3 times and add together
//I pick a random number 3 times and add them together- 9 DICE ROLLS FOR CREATING PLAYER
// total gold player now has/has collected




  


// non player characters - monsters/NPCs
        // hit points - randomly between 1 and 6

        //whatever that 1-6 number is, multiply by 2 to get their strength, dexterity, and intelligence




// new monster & printing out its own values - stays
//    NPC monster = new NPC();

//    System.out.println("NPC strength: " + monster.getStrength());
//    System.out.println("NPC dexterity: " + monster.getDexterity());
//    System.out.println("NPC intelligence: " + monster.getIntelligence());
//    System.out.println("NPC health: " + monster.getHitPoints());
//testing it
// int newHitPoints = monster.getHitPoints() - 2 ;
// monster.setHitPoints(newHitPoints); 
// System.out.println(monster.getHitPoints());




// NPC ENCOUNTER PROBABILITY
// in a room you will have a 1-in-2 chance of encountering an npc to fight/run away from
// if there is no npc, or after i kill it, i can search the room for gold or sleep




//SEARCHING FOR GOLD
// If roll < player intelligence, collect gold
// If roll >= player intelligence, no gold is collected
// when searching the room - you'll roll a 20 sided die and if you roll a value < than PLAYER'S intelligence score:
// (< intelligenceScore), you find the gold in the room, add to players total gold,
        //set rooms gold to 0 after its collected
        // if the roll is greater than players intelligence no gold is collected

//FIGHTING
// Player hits if roll >= monster dexterity
// Monster hits if roll >= player dexterity
// If monster HitPoints <= 0, delete monster from room
// when fighting a monster or npc you roll the 20 sided die, pick a random number (1-20),
// if you roll greater than or equall to their dexterity value, you hit .  they take your {strength /3 damage} - will reduce npc points by that value.
        // after we attack, if the monster is alive (has > 0 hit points) it can attack us, same rules, but in reverse, so minimum 1 damaged.
        // ^ they have to get roll die greater than or equal to our dexterity


// we can keep fighting until its dead or we can choose to run away

//RUNNING AWAY
// If we run away, roll a 20 sided die.
// If roll < monster intelligence, it sees us escaping.
// Monster gets one chance to attack us.
// Normal attack rules apply, with a minimum of 1 damage if hit.
// If player survives, move to another open/availablee room.


//SLEEPING
    // when you sleep, you regain all your hit points ( players health ponits returns to 20 )
    // BUT
    // 1-in-6 chance an npc sees us while sleeping and gets to attack us
    // add a new npc to the room and start again, && cannot sleep while there is npc in room


// also need: buttons for north south east west
// buttons for fihgt, run away, search/look for gold,sleep

// show/display player attributes, HP and total gold
// & current room location
// & NPC info, strength,etc if present

// turn off fight and run away if no NPC is there?
// along w search and sleep if NPC is present
// update buttons and displayed information after each move

    // GAME OVER
// game runs forever or until player dies
// If player HP <= 0:
// print game over and total gold collected
// turn off all gameplay buttons
    //CLOSE MAIN METHOD
//CLOSE ADVENTURE GAME CLASS
