import components.map.Map;
import components.map.Map1L;
import components.set.Set;
import components.set.Set1L;

/**
 * CONVENTION:
 *
 * Every Key in this.rep is not null and not an empty string (representing a
 * unique skill name). Every string in any SkillData.prereqs must also be a key
 * in this.rep No skill name appears as its own prerequisite
 *
 * CORRESPONDENCE: allSkills represents all skills in the tree the skill is
 * unlocked if unlocked = true
 *
 */
public class CalisthenicsSkillTree1L extends CalisthenicsSkillTreeSecondary {

    /*
     * Private representation ------------------------------------------------
     */

    /**
     * Stores whether a skill is unlocked and what its prerequisites are.
     */
    private static final class SkillData {

        /**
         * this is true if this skill is unlocked.
         */
        private boolean unlocked;

        /**
         * Set of prerequisite skill names.
         */
        private Set<String> prereqs;

        /**
         * Creates a new SkillData object.
         */
        private SkillData() {
            this.unlocked = false;
            this.prereqs = new Set1L<>();
        }
    }

    /**
     * The map from skill name to its data.
     */
    private Map<String, SkillData> rep;

    /**
     * Creates a new empty Rep.
     */
    private void createNewRep() {
        this.rep = new Map1L<>();
    }

    /**
     * No-argument constructors.
     */
    public CalisthenicsSkillTree1L() {
        this.createNewRep();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public CalisthenicsSkillTree newInstance() {
        return new CalisthenicsSkillTree1L();
    }

    @Override
    public void transferFrom(CalisthenicsSkillTree source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";

        CalisthenicsSkillTree1L localSource = (CalisthenicsSkillTree1L) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    @Override
    public void addSkill(String skill) {
        assert skill != null : "Violation of: skill is not null";
        assert !this.rep
                .hasKey(skill) : "Violation of: skill is not already in this";

        this.rep.add(skill, new SkillData());
    }

    @Override
    public void addPrerequisite(String skill, String prereq) {
        assert skill != null : "Violation of: skill is not null";
        assert prereq != null : "Violation of: prereq is not null";
        assert this.rep.hasKey(skill) : "Violation of: skill is in this";

        this.rep.value(skill).prereqs.add(prereq);
    }

    @Override
    public void unlockSkill(String skill) {
        assert skill != null : "Violation of: skill is not null";
        assert this.rep.hasKey(skill) : "Violation of: skill is in this";

        this.rep.value(skill).unlocked = true;
    }

    @Override
    public boolean isUnlocked(String skill) {
        assert skill != null : "Violation of: skill is not null";
        assert this.rep.hasKey(skill) : "Violation of: skill is in this";

        return this.rep.value(skill).unlocked;
    }

    @Override
    public boolean canUnlock(String skill) {
        assert skill != null : "Violation of: skill is not null";
        assert this.rep.hasKey(skill) : "Violation of: skill is in this";

        boolean unlockable = true;
        Set<String> prereqSet = this.rep.value(skill).prereqs;

        for (String prereq : prereqSet) {
            if (!this.rep.value(prereq).unlocked) {
                unlockable = false;
            }
        }
        return unlockable;
    }

    @Override
    public Set<String> getAllSkills() {

        Set<String> allSkills = new Set1L<>();
        Map<String, SkillData> temp = this.rep.newInstance();
        temp.transferFrom(this.rep);

        while (temp.size() > 0) {
            Map.Pair<String, SkillData> pair = temp.removeAny();
            allSkills.add(pair.key());
            this.rep.add(pair.key(), pair.value());
        }
        return allSkills;
    }

    @Override
    public Set<String> getPrerequisites(String skill) {
        assert skill != null : "Violation of: skill is not null";
        assert this.rep.hasKey(skill) : "Violation of: skill is in this";

        Set<String> prereqs = new Set1L<>();
        for (String prereq : this.rep.value(skill).prereqs) {
            prereqs.add(prereq);
        }
        return prereqs;
    }

}
