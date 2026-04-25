import components.set.Set;
import components.standard.Standard;

/**
 * Kernal interface for CalisthenicsSkillTree A skill tree that tracks
 * calisthenics skills and their prerequisite.
 */
public interface CalisthenicsSkillTreeKernel
        extends Standard<CalisthenicsSkillTree> {

    /**
     * adds the skill {@code skill} to {@code this}.
     *
     * @param skill
     *            the {@code skill} to be added.
     * @updates this
     * @requires skill is not already in this
     * @ensures this = #this + skill
     */
    void addSkill(String skill);

    /**
     * adds a prerequisite {@code prereq} to {@code skill}.
     *
     * @param skill
     *            the {@code skill} that requires the prerequisite
     * @param prereq
     *            the {@code prereq} skill
     * @updates this
     * @requires skill and prereq exist in this and prereq is not already a
     *           prerequisite of skill
     * @ensures prereq is added as a prerequisite of skill
     */
    void addPrerequisite(String skill, String prereq);

    /**
     * Unlocks the skill {@code skill}.
     *
     * @param skill
     *            the skill to unlock
     * @updates this
     * @requires canUnlock(skill)
     * @ensures skill is unlocked
     */
    void unlockSkill(String skill);

    /**
     * checks if {@code skill} is unlocked.
     *
     * @param skill
     *            the skill to check if it's unlocked
     * @return true if the skill is unlocked
     * @ensures isUnlocked = true if skill is unlocked in this
     */
    boolean isUnlocked(String skill);

    /**
     * Determines if {@code skill} can be unlocked.
     *
     * @param skill
     *            the skill to check
     * @return true if all prerequisites are satisfied
     * @ensures canUnlock = true if prerequisites of the skill are unlocked
     */
    boolean canUnlock(String skill);

    /**
     * Returns all skills in this skill tree.
     *
     * @return the set of all skills
     * @ensures getAllSkills contains every skill in this
     */
    Set<String> getAllSkills();

    /**
     * Returns the set of prerequisites Skill.
     *
     * @param skill
     *            the skill to get prerequisites for
     * @return the set of prerequisite skill names
     * @ensures getPrerequisites contains every prerequisite of skill in this
     */
    Set<String> getPrerequisites(String skill);

}
