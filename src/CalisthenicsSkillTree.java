import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CalisthenicsSkillTree {

    // Representations
    private Set<String> allSkills;

    // can protentially use Map<String, Set<String>> instead of <String, String>
    // since some skills require multiple prereqs like muscle up requries dips + pullups.
    private Map<String, String> prerequisiteMap;
    private Set<String> unlockedSkills;

    // Future: Want to add difficulties like easy, medium, hard, so a linked hash map could be useful for that.

    // constructor
    public CalisthenicsSkillTree() {
        this.allSkills = new HashSet<>();
        this.prerequisiteMap = new HashMap<>();
        this.unlockedSkills = new HashSet<>();
    }

    // Kernal Methods

    /**
     * @param skill
     *            adds a skill into the set of skills
     */
    public void addSkill(String skill) {
        this.allSkills.add(skill);
    }

    /**
     * @param skill
     * @param prereq
     *            Checks if allskills contains skill and the prereq.
     */
    public void addPrerequisite(String skill, String prereq) {
        if (this.allSkills.contains(skill) && this.allSkills.contains(prereq)) {
            this.prerequisiteMap.put(skill, prereq);
        }
    }

    /**
     * @param skill
     *            unlocks a skill (checks canUnlock first)
     */
    public void unlockSkill(String skill) {
        if (this.canUnlock(skill)) {
            this.unlockedSkills.add(skill);
        }
    }

    /**
     * @param skill
     * @return Checks if the skill is unlocked or not.
     */
    public boolean isUnlocked(String skill) {
        boolean unlocked = false;
        if (this.unlockedSkills.contains(skill)) {
            unlocked = true;
        }
        return unlocked;
    }

    /**
     * @param skill
     * @return Checks if you can unlock the skill
     */
    public boolean canUnlock(String skill) {
        boolean unlockable = false;

        if (this.allSkills.contains(skill)) {
            if (!this.prerequisiteMap.containsKey(skill)) {
                unlockable = true;
            } else {
                String preReq = this.prerequisiteMap.get(skill);
                unlockable = this.unlockedSkills.contains(preReq);
            }
        }

        return unlockable;
    }

    /**
     * @return Gets the unlocked skills.
     */

    // getters

    public Set<String> getUnlockedSkills() {
        return new HashSet<>(this.unlockedSkills);
    }

    /**
     * @return gets the locked skills
     */
    public Set<String> getLockedSkills() {
        Set<String> locked = new HashSet<>(this.allSkills);
        locked.removeAll(this.unlockedSkills);
        return locked;
    }

    /**
     * Checks if all the skills are completly unlocked.
     */
    public boolean isComplete() {
        boolean complete = this.unlockedSkills.containsAll(this.allSkills);
        return complete;
    }

    public static void main(String[] args) {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree();

        //skills
        tree.addSkill("Push-up");
        tree.addSkill("Pull-up");
        tree.addSkill("Dip");
        tree.addSkill("Muscle-up");
        tree.addSkill("Front Lever");

        //prereqs
        tree.addPrerequisite("Dip", "Push-up");
        tree.addPrerequisite("Muscle-up", "Pull-up");
        tree.addPrerequisite("Front Lever", "Muscle-up");

        // unlockables
        tree.unlockSkill("Push-up");
        tree.unlockSkill("Pull-up");
        tree.unlockSkill("Dip");
        tree.unlockSkill("Muscle-up");
        tree.unlockSkill("Front Lever");

        //prints
        System.out.println("Unlocked: " + tree.getUnlockedSkills());
        System.out.println("Locked: " + tree.getLockedSkills());
        System.out.println("Complete: " + tree.isComplete());
    }
}
