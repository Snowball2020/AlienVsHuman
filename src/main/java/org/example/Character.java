package org.example;
import java.util.List;

public abstract class Character {
    private String name;
    private int health;
    private int maxHealth;
    private List <Weapon> weapons;
    private List <SpecialSkill> skills;

    Character(String name, int health, int maxHealth) {
        this.name = name;
        this.health = health;
        this.maxHealth = maxHealth;
    }

    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getMaxHealth() {
        return maxHealth;
    }

    public void setHealth(int health) {
        this.health = health;
    }
    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void attack(Character target, Weapon weapon) {
    //Implement the logic for attacking a target with a weapon or no weapon at all (could have fists).
    }

    public void useSkill(Character target, SpecialSkill skill) {
    //Implement the logic for using a skill
    }

    public void takeDamage(int amount){
    //Implement the logic for taking damage
    }

    public boolean isAlive() {
        //This method should return true if the character's health is greater than 0, and false otherwise.
        return health > 0;
    }

}
