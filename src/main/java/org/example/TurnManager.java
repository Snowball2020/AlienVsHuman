package org.example;

public class TurnManager {
    private Character currentTurn;
    private int turnCount;


    TurnManager(Character currentTurn, int turnCount) {
        this.currentTurn = currentTurn;
        this.turnCount = turnCount;
    }

    public Character getCurrentTurn() {
        return currentTurn;
    }

    public void nextTurn(){
        // Logic to determine the next character's turn
        // This could involve checking a list of characters and their statuses
        // For now, we'll just increment the turn count and set currentTurn to null
        //Could use a for loop but also could just be a using the currentTurn variable to determine the next character in line by agility
        turnCount++;
        currentTurn = null; // Placeholder for actual logic to select the next character
    }

}
