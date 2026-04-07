import components.set.Set;
import components.set.Set1L;

/**
 * Abstract class.
 */
public abstract class CalisthenicsSkillTreeSecondary
        implements CalisthenicsSkillTree {

    /*
     * Public members ---------------------------------------------------------
     */

    /*
     * Common methods (from Object) -------------------------------------------
     */

    @Override
    public final String toString() {
        return "Unlocked Skills: " + this.getUnlockedSkills()
                + "\nLocked Skills: " + this.getLockedSkills();
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof CalisthenicsSkillTree)) {
            return false;
        }

        CalisthenicsSkillTree other = (CalisthenicsSkillTree) obj;
        Set<String> thisSkills = this.getAllSkills();
        Set<String> otherSkills = other.getAllSkills();

        if (!thisSkills.equals(otherSkills)) {
            return false;
        }

        for (String skill : thisSkills) {
            if (this.isUnlocked(skill) != other.isUnlocked(skill)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int result = 0;
        for (String skill : this.getAllSkills()) {
            result += skill.hashCode();
            if (this.isUnlocked(skill)) {
                result += 1;
            }
        }
        return result;
    }

    /*
     * Other non-kernel methods
     */

    @Override
    public final Set<String> getUnlockedSkills() {
        Set<String> unlockedSkills = new Set1L<>();

        for (String skill : this.getAllSkills()) {
            if (this.isUnlocked(skill)) {
                unlockedSkills.add(skill);
            }
        }
        return unlockedSkills;
    }

    @Override
    public final Set<String> getLockedSkills() {
        Set<String> lockedSkills = new Set1L<>();

        for (String skill : this.getAllSkills()) {
            if (!this.isUnlocked(skill)) {
                lockedSkills.add(skill);
            }
        }
        return lockedSkills;
    }

    @Override
    public final boolean isComplete() {
        for (String skill : this.getAllSkills()) {
            if (!this.isUnlocked(skill)) {
                return false;
            }
        }
        return true;
    }

}
