package org.example;

public class SpecialSkill {
    private String skillName;
    private int skillDamage;
    private int skillCooldown;
    private int skillLevel;
    private int skillRange;
    private String description;

    public SpecialSkill(String skillName, int skillDamage, int skillCooldown, int skillLevel, int skillRange, String description) {
        this.skillName = skillName;
        this.skillDamage = skillDamage;
        this.skillCooldown = skillCooldown;
        this.skillLevel = skillLevel;
        this.skillRange = skillRange;
        this.description = description;
    }

    public String getSkillName() {
        return skillName;
    }

    public int getSkillDamage() {
        return skillDamage;
    }

    public int getSkillCooldown() {
        return skillCooldown;
    }
    public int getSkillLevel() {
        return skillLevel;
    }

    public int getSkillRange() {
        return skillRange;
    }
    public String getDescription() {
        return description;
    }

    public void use(Character user, SpecialSkill skill){
        //Implement the logic for use of skill
    }

    public boolean isReady(){
        //Implement the logic to check if the skill is ready to use (not on cooldown)
        if (skillCooldown > 0){
            return false;
        }else{
            return true;
        }
    }

}
