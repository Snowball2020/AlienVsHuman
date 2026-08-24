package org.example;

public class Alien extends Character {
    private int  agility;
    private int intelligence;
    private AlienRace race;

    Alien(String name, int health, int maxHealth) {
        super(name, health, maxHealth);
    }

    Alien(String name, int health, int maxHealth, int agility, int intelligence, AlienRace race) {
        super(name, health, maxHealth);
        this.agility = agility;
        this.intelligence = intelligence;
        this.race = race;
    }

    public int getAgility() {
        return agility;
    }
    public int getIntelligence() {
        return intelligence;
    }
    public AlienRace getRace() {
        return race;
    }

    public void setAgility(int agility) {
        this.agility = agility;
    }
    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }
    public void setRace(AlienRace race) {
        this.race = race;
    }

    public void useSkill(Character target, AlienRace race, SpecialSkill skill) {
        // Implement the logic for using a skill
    }

}
