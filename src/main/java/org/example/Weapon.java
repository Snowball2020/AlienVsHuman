package org.example;

public class Weapon {
    private String name;
    private int damage;
    private double accuracy;
    private String description;
    private WeaponType type;

    public Weapon(String name, int damage, double accuracy, String description, WeaponType type) {
        this.name = name;
        this.damage = damage;
        this.accuracy = accuracy;
        this.description = description;
        this.type = type;
    }

    public String getName() {
        return name;
    }
    public int getDamage() {
        return damage;
    }
    public double getAccuracy() {
        return accuracy;
    }
    public String getDescription() {
        return description;
    }

    public WeaponType getType() {
        return type;
    }
}
