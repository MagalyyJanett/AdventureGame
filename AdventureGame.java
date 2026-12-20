package com.example.demo;
import java.util.Random;
import java.util.Scanner;

public class AdventureGame {
    public static void main(String[] args) {

        Player player = new Player();
        System.out.println("Player strength: " + player.getStrength());
        System.out.println("Player dexterity: " + player.getDexterity());
        System.out.println("Player intelligence: " + player.getIntelligence());
        System.out.println("Player health: " + player.getPlayerHitPoints());
        System.out.println("Player's gold: " + player.getGold());

        // nav/starting location for player
        int currentRow = 0;
        int currentCol = 0;

         // map/layout - new 2D array of Room objects 10x10
        Room[][] map = new Room[10][10];
        
        // my nested for loops populating my array w/ Room objs
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                map[row][col] = new Room(row, col);
            }
        }
        // my game starts
        Scanner scanner = new Scanner(System.in);
        while (player.getPlayerHitPoints() > 0) {
            System.out.println("North, south, east or west. Where to? ");
            String move = scanner.nextLine();

        // getting into the navigation, rooms locked/unlocked and column&row # increases/decreases as we move
        // starting with north
        if (move.equalsIgnoreCase("North") && currentRow >= 1) {
            Room nextRoom = map[currentRow-1][currentCol];
            if (nextRoom.getRoomLocked()) {
                System.out.println("That room is locked. Try going in a different direction..");
            } else {
                currentRow--;
                successfulMove(player, map, currentRow, currentCol, scanner);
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
                successfulMove(player, map, currentRow, currentCol, scanner);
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
                successfulMove(player, map, currentRow, currentCol, scanner);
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
                successfulMove(player, map, currentRow, currentCol, scanner);
            }
        } else if
        (move.equalsIgnoreCase("west") && currentCol == 0) {
            System.out.println("You cannot go further west.");
        }
    } 
        // game loop ends when player health <=0 
        System.out.println("GAME OVER!");
         System.out.println("Total gold collected: "+ player.getGold());
    }
    


        // after a move here is where i stand
        // making this a method so code isnt repetitive
        // upon entering a room and as long as my player is alive, will check for monster and ask players move
    public static void successfulMove(Player player, Room[][] map, int currentRow, int currentCol, Scanner scanner) {
        Room room = map[currentRow][currentCol];
        System.out.println("You're in room [" + currentRow + "],[" + currentCol + "] there's " + room.getGoldAmount() + " pieces of gold to discover.");
        System.out.println("Checking for monsters..");

        while (player.getPlayerHitPoints() > 0) {
        if (room.getNpc() != null) {
            System.out.println("Watch out! There is a monster here. Fight or flight? ");
            String input = scanner.nextLine();

        // if player fights, java calls my fight method
        if (input.equalsIgnoreCase("fight")) {
                    fight(player, room, scanner);
            
        // if player wants to run away, java will call my flight method instead
                } else if (input.equalsIgnoreCase("flight")) {
                    flight(player, room, scanner);
                    break; }
        } else {
            System.out.println("No worries, no monsters in here. Search for gold, sleep, or move on.");
         String input = scanner.nextLine();
                {
        // if player wants to search for gold, java will call my search method
                    if (input.equalsIgnoreCase("search")) {
                        searchForGold(player, room);
                    }
        // if player wants to move on, java asks for direction
                    if (input.equalsIgnoreCase("move on")) {
                        System.out.println("Choose direction: ");
                        break;

        // if player wants to sleep, java calls my sleep method which restores health
                    } else if (input.equalsIgnoreCase("sleep")) {
                        sleeping(player, room, scanner);
                    }
                }
            }
        }
    }

// SEARCHING FOR GOLD
// If roll < player intelligence, collect gold
// If roll >= player intelligence, no gold is collected
// when searching the room - you'll roll a 20 sided die and if you roll a value < player intelligence score, collect and add to gold count
//set rooms gold to 0 after its collected
// if the roll is greater than players intelligence no gold is collected
public static void searchForGold(Player player, Room room) {
        Random random = new Random();
        int roll = random.nextInt(20) + 1; // 2

        if (room.getNpc() == null && roll < player.getIntelligence()) {

            player.setGold(player.getGold() + room.getGoldAmount());
            System.out.println("You've found the gold! " + player.getGold() + " pieces of gold are now yours.");
            room.setGoldAmount(0);
        } else if (room.getNpc() != null) {
            System.out.println("There is a monster here. Cannot search for gold.");
        } else {
            System.out.println("Gold search was unsuccessful. Better luck next time.");
        }


        System.out.println("Room location: " + room.getRow() + ", " + room.getColumn());
        System.out.println("Room locked: " + room.getRoomLocked());
        System.out.println("Gold in room: " + room.getGoldAmount());
        System.out.println("Npc presence: " + room.getNpc());



   

// new monster & printing out its own values - stays
   NPC monster = room.getNpc();
if (room.getNpc() != null) {
   System.out.println("NPC strength: " + monster.getStrength());
  System.out.println("NPC dexterity: " + monster.getDexterity());
    System.out.println("NPC intelligence: " + monster.getIntelligence());
    System.out.println("NPC health: " + monster.getHitPoints());
}
}

    // monster attack method 
 public static void monsterAttack(Player player, Room room) {
        NPC monster = room.getNpc();
        Random random = new Random();

        int monsterHit = monster.getStrength() / 3;
        int monsterAttackRoll = random.nextInt(20) + 1; // 2
        int playerDamage = player.getPlayerHitPoints() - monsterHit;
        int minMonsterDamage = player.getPlayerHitPoints() - 1;


        if (monsterAttackRoll >= player.getDexterity() && monster.getHitPoints() > 0) {
            if (monster.getStrength() >= 3) {
                player.setPlayerHitPoints(playerDamage);

            } else {
                player.setPlayerHitPoints(minMonsterDamage);
            }
            System.out.println("Monster attacks!");
            System.out.println("You've taken damage. Current health is " + player.getPlayerHitPoints());
        } else {
            System.out.println("Monster's attack missed!");
        }
    }

// fight method
public static void fight(Player player, Room room, Scanner scanner) {
        NPC monster = room.getNpc();
        Random random = new Random();
        int playerHit = player.getStrength() / 3;
        int monsterDamage = monster.getHitPoints() - playerHit;
        int playerAttackRoll = random.nextInt(20) + 1; // 2

        if (playerAttackRoll >= monster.getDexterity()) {
            monster.setHitPoints(monsterDamage);
            System.out.println("Monster takes " + playerHit + " damage!");
            System.out.println("It's remaining health is " + monsterDamage + ".");
        } else {
            System.out.println("Your attack missed!");
        }

        if (monster.getHitPoints() <= 0) {
            room.setNpc(null);
            System.out.println("Monster is dead!");
        }
        if (room.getNpc() != null) {
            monsterAttack(player, room);
        }
    }

// run away method
// If we run away, roll a 20 sided die.
// If roll < monster intelligence, it sees us escaping.
// Monster gets one chance to attack us.
// Normal attack rules apply, with a minimum of 1 damage if hit.
// If player survives, move to another open/availablee room.

    public static void flight(Player player, Room room, Scanner scanner) {
        NPC monster = room.getNpc();
        Random random = new Random();
        int roll = random.nextInt(20) + 1; // 2

        if (roll < monster.getIntelligence()) {
            System.out.println("Monster sees you escaping!");
            monsterAttack(player, room);
        }
        if (player.getPlayerHitPoints() > 0) {
            System.out.println("Escape to another room!");
        }
    }

// sleeping method
    // when you sleep, you regain all your hit points ( players health ponits returns to 20 )
    // BUT
    // 1-in-6 chance an npc sees us while sleeping and gets to attack us
    // add a new npc to the room and start again, && cannot sleep while there is npc in room

 public static void sleeping(Player player, Room room, Scanner scanner) {
        NPC monster = room.getNpc();
        Random random = new Random();
        int npcSpawn = random.nextInt(6) + 1;

        if (room.getNpc() == null) {
            player.setPlayerHitPoints(20);
            if (npcSpawn == 1) {
                NPC npcSpawned = new NPC();
                room.setNpc(npcSpawned);
                System.out.println("A monster has entered the room. It attacks you during your sleep.");
                monsterAttack(player, room); // add attack of at least 1 damage
            } else {
                System.out.println("Well rested. Health is restored.");
            }
        }
    }
}
