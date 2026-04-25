import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * JUnit test cases for CalisthenicsSkillTree1L kernel methods.
 */
public class CalisthenicsSkillTree1LTest {

    /**
     * tests for add skill.
     */

    @Test
    public void testAddOneSkill() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        assertEquals(true, tree.getAllSkills().contains("push_up"));
    }

    /**
     * Tests add prereq.
     */
    @Test
    public void testAddPrerequisite() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("dip");
        tree.addPrerequisite("dip", "push_up");
        assertEquals(false, tree.canUnlock("dip"));
    }

    /**
     * tests unlock Skill.
     */
    @Test
    public void testUnlockSkill() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.unlockSkill("push_up");
        assertEquals(true, tree.isUnlocked("push_up"));
    }

    /**
     * tests is unlocked (false).
     */
    @Test
    public void testIsUnlockedFalse() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        assertEquals(false, tree.isUnlocked("push_up"));
    }

    /**
     * tests can unlock without prereqs.
     */
    @Test
    public void testCanUnlockNoPrereqs() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        assertEquals(true, tree.canUnlock("push_up"));
    }

    /**
     * tests can unlock with prereqs met.
     */
    @Test
    public void testCanUnlockPrereqMet() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("dip");
        tree.addPrerequisite("dip", "push_up");
        tree.unlockSkill("push_up");
        assertEquals(true, tree.canUnlock("dip"));
    }

    /**
     * tests get all skills (empty).
     */
    @Test
    public void testGetAllSkillsEmpty() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        assertEquals(0, tree.getAllSkills().size());
    }

    /**
     * tests get all skills (size).
     */
    @Test
    public void testGetAllSkillsSize() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("pull_up");
        assertEquals(2, tree.getAllSkills().size());
    }

    /**
     * tests add dupes skills.
     */
    @Test
    public void testAddDuplicateSkill() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("push_up");

        assertEquals(1, tree.getAllSkills().size());
    }

    /**
     * tests unlock wihout prereqs.
     */
    @Test
    public void testUnlockWithoutPrereqs() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.unlockSkill("push_up");

        assertTrue(tree.isUnlocked("push_up"));
    }

    /**
     * Tests that getPrerequisites returns the correct set of prerequisites.
     */
    @Test
    public void testGetPrerequisites() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("dip");
        tree.addPrerequisite("dip", "push_up");
        assertEquals(1, tree.getPrerequisites("dip").size());
    }

}
