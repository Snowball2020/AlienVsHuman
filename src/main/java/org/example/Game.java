package org.example;

public class Game {
    private Player player;
    private Battle battle;
    private TurnManager turnManager;
    private boolean isRunning;


    Game(Player player, Battle battle, TurnManager turnManager) {
        this.player = player;
        this.battle = battle;
        this.turnManager = turnManager;
        this.isRunning = true;
    }

    public void start() {
        //implement the way the game starts (probably just starts everything with like a thread or something)
    }

    public void end(){
        //TODO: implement the way the game ends (probably just stops everything with like a thread or something)
    }

    public Battle getBattle() {
        return battle;
    }
}
