import components.set.Set;

/**
 * Enhanced interface for CalisthenicsSkillTree.
 */
public interface CalisthenicsSkillTree extends CalisthenicsSkillTreeKernel {

    /**
     * Returns all unlocked skills.
     *
     * @return the set of unlocked skills
     * @ensures getUnlockedSkills contains every unlocked skill in this
     */
    Set<String> getUnlockedSkills();

    /**
     * Returns all locked skills.
     *
     * @return the set of locked skills
     * @ensures getLockedSkills contains every skill that is not unlocked
     */
    Set<String> getLockedSkills();

    /**
     * Determines whether all skills are unlocked.
     *
     * @return true if every skill is unlocked
     * @ensures isComplete = true iff all skills in this are unlocked
     */
    boolean isComplete();

}
