package com.example.demo;

import java.util.Random;

public class Room {
    private int row;
    private int column;
    private int goldAmount;
    private boolean roomLocked;
    private NPC npc;

    public Room(int row, int column) { // my constructor with its navigation parameters
        this.row = row;
        this.column = column;

        Random random = new Random(); // setting up my room gold generator
        // my six sided dice roll - 3 roll values times 5
        int roll1 = random.nextInt(6) + 1;
        int roll2 = random.nextInt(6) + 1;
        int roll3 = random.nextInt(6) + 1;
        this.goldAmount = (roll1 + roll2 + roll3) * 5;

        this.roomLocked = false;
        //npc presence is randomly chosen by system

        if (random.nextBoolean() == true) {
            this.npc = new NPC();
        } else this.npc = null;

    }   //getters for my room

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getGoldAmount() {
        return goldAmount;
    }

    public boolean getRoomLocked() {
        return roomLocked;
    }

    public NPC getNpc() {
        return npc;
    }


    public void setGoldAmount(int newGoldAmount) {
        this.goldAmount = newGoldAmount;
    }

    public void setRoomLocked(boolean locked) {
        this.roomLocked = locked;
    }

    public void setNpc(NPC newNpc) {
        this.npc = newNpc;
    }
}
