package org.example;

public class Player {
    private String name;

    Player(final String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void startNewGame() {
        //write in a way for the player to start new game (probably just starts a new game object)
    }

    public void viewStats(){
        //write in a way to view stats
    }

    public void quit(){
        //Player wants to leave we let them leave.
    }

}
