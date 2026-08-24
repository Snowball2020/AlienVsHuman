package org.example;

public class Human extends Character {
    private int armor;
    private int agility;
    private CharacterClass className;


    Human(String name, int health, int maxHealth) {
        super(name, health, maxHealth);
    }
    Human(String name, int health, int maxHealth, int armor, int agility, CharacterClass className) {
        super(name, health, maxHealth);
        this.armor = armor;
        this.agility = agility;
        this.className = className;
    }

    public int getArmor() {
        return armor;
    }
    public int getAgility() {
        return agility;
    }
    public CharacterClass getClassName() {
        return className;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }
    public void setAgility(int agility) {
        this.agility = agility;
    }
    public void setClassName(CharacterClass className) {
        this.className = className;
    }

    public void useSkill(Character target,CharacterClass className, SpecialSkill skill  ) {
        // Implement the logic for using a skill based on the class of the human character
    }
}
