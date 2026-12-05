import java.util.Random;

public class NPC {

    // attributes for my NPCs
    private int strength;
    private int dexterity;
    private int intelligence;
    private int hitPoints;

// constructor
    public NPC() {
        Random random = new Random();
        int roll = random.nextInt(6) + 1;
//# between 0&5 () excluded/aka "exclusive upper bound",
// my +1 gives me 1-6

// values i need for my attributes:
        this.strength = 2 * roll;
        this.dexterity = 2 * roll;
        this.intelligence = 2 * roll;
        this.hitPoints = roll;
    }
// getters for my NPCs
       public int getStrength(){
           return strength;
        }
        public int getDexterity(){
           return dexterity;
        }
        public int getIntelligence(){
           return intelligence;
        }
        public int getHitPoints(){
           return hitPoints;
        }

        // setting my NPCs hitPoints
        public void setHitPoints(int newHitPoints){
           this.hitPoints = newHitPoints;

        }

}

