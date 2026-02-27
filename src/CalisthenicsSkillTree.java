import java.util.*;

public class CalisthenicsSkillTree {

    // Representations
    private Set<String> allSkills;

    // can protentially use Map<String, Set<String>> instead of <String, String>
    // since some skills require multiple prereqs like muscle up requries dips + pullups.
    private Map<String, String> prerequisiteMap;
    private Set<String> unlockedSkills;

    // Want to also add difficulties like easy, medium, hard, so a linked hash map could be useful for that.

    // constructor
    public CalisthenicsSkillTree() {
        this.allSkills = new HashSet<>();
        this.prerequisiteMap = new HashMap<>();
        this.unlockedSkills = new HashSet<>();
    }


    // Kernal Methods

    /**
     * @param skill
     * adds a skill into the set of skills
     */
    public void addSkill(String skill){
        allSkills.add(skill);
    }

    /**
     * @param skill
     * @param prereq
     *  Checks if allskills contains skill and the prereq.
     */
    public void addPrerequisite(String skill, String prereq) {
        if (allSkills.contains(skill) && allSkills.contains(prereq)) {
            prerequisiteMap.put(skill, prereq);
        }
    }

    /**
     * @param skill
     * unlocks a skill (checks canUnlock first)
     */
    public void unlockSkill(String skill) {
        if (canUnlock(skill)) {
            unlockedSkills.add(skill);
        }
    }

    /**
     * @param skill
     * @return
     * Checks if the skill is unlocked or not.
     */
    public boolean isUnlocked(String skill) {
        boolean unlocked = false;
        if (unlockedSkills.contains(skill)) {
            unlocked = true;
        }
        return unlocked;
    }


    /**
     * @param skill
     * @return
     * Checks if you can unlock the skill
     */
    public boolean canUnlock(String skill){
        boolean unlockable = false;

        if (allSkills.contains(skill)) {
            if (!prerequisiteMap.containsKey(skill)) {
                unlockable = true;
            } else {
                String preReq = prerequisiteMap.get(skill);
                unlockable = unlockedSkills.contains(preReq);
            }
        }

        return unlockable;
    }

    /**
     * @return
     * Gets the unlocked skills.
     */

    // getters

    public Set<String> getUnlockedSkills() {
        return new HashSet<>(unlockedSkills);
    }

    /**
     * @return
     * gets the locked skills
     */
     public Set<String> getLockedSkills() {
        Set<String> locked = new HashSet<>(allSkills);
        locked.removeAll(unlockedSkills);
        return locked;
     }
}
