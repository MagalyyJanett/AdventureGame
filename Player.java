package com.example.demo;

import java.util.Random;

public class Player {
    private int strength;
    private int dexterity;
    private int intelligence;
    private int playerHitPoints;
    private int gold;

    // constructor
    public Player() {

        Random random = new Random();
        int roll = random.nextInt(6) + 1; // my six sided dice roll
        int roll1 = random.nextInt(6) + 1;
        int roll2 = random.nextInt(6) + 1;
        int roll3 = random.nextInt(6) + 1;
        int roll4 = random.nextInt(6) + 1;
        int roll5 = random.nextInt(6) + 1;
        int roll6 = random.nextInt(6) + 1;
        int roll7 = random.nextInt(6) + 1;
        int roll8 = random.nextInt(6) + 1;
        int roll9 = random.nextInt(6) + 1;

        // values for my attributes - my hit points start at 20, the rest is 3 dice rolls added
        this.strength = roll1 + roll2 + roll3;
        this.dexterity = roll4 + roll5 + roll6;
        this.intelligence = roll7 + roll8 + roll9;
        this.playerHitPoints = 20;
        this.gold = 0;
    }

    public int getStrength() {
        return strength;
    }

    public int getDexterity() {
        return dexterity;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getPlayerHitPoints() {
        return playerHitPoints;
    }

    public int getGold() {
        return gold;
    }

    public void setPlayerHitPoints(int newPlayerHitPoints) {
        this.playerHitPoints = newPlayerHitPoints;
    }

    public void setGold(int newGold) {
        this.gold = newGold;

    }
}

