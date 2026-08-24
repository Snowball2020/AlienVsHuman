package org.example;

public class AlienRace {
    private String nameOfRace;
    private String descriptionOfRace;
    private AlienType typeOfRace;

    public AlienRace(String nameOfRace, String descriptionOfRace, AlienType typeOfRace) {
        this.nameOfRace = nameOfRace;
        this.descriptionOfRace = descriptionOfRace;
        this.typeOfRace = typeOfRace;
    }

    public String getNameOfRace() {
        return nameOfRace;
    }

    public String getDescriptionOfRace() {
        return descriptionOfRace;
    }

    public AlienType getTypeOfRace() {
        return typeOfRace;
    }

    public void setNameOfRace(String nameOfRace) {
        this.nameOfRace = nameOfRace;
    }

    public void setDescriptionOfRace(String descriptionOfRace) {
        this.descriptionOfRace = descriptionOfRace;
    }

    public void uniqueAbility(AlienType typeOfRace) {
        // Implement the unique ability of the alien race
    }
}