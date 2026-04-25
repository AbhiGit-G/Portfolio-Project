import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test cases for the secondary methods in CalisthenicsSkillTreeSecondary.
 */
public class CalisthenicsSkillTreeTest {

    /**
     * Tests that getUnlockedSkills returns empty when no skills are unlocked.
     */
    @Test
    public void testGetUnlockedSkillsEmpty() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        assertEquals(0, tree.getUnlockedSkills().size());
    }

    /**
     * Tests that getUnlockedSkills returns one skill when one is unlocked.
     */
    @Test
    public void testGetUnlockedSkillsOne() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.unlockSkill("push_up");
        assertEquals(1, tree.getUnlockedSkills().size());
    }

    /**
     * Tests that getLockedSkills returns only the locked skills.
     */
    @Test
    public void testGetLockedSkills() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("pull_up");
        tree.unlockSkill("push_up");
        assertEquals(1, tree.getLockedSkills().size());
    }

    /**
     * Tests that isComplete returns true.
     */
    @Test
    public void testIsCompleteTrue() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("pull_up");
        tree.unlockSkill("push_up");
        tree.unlockSkill("pull_up");
        assertEquals(true, tree.isComplete());
    }

    /**
     * Tests that isComplete returns false.
     */
    @Test
    public void testIsCompleteFalse() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.addSkill("pull_up");
        tree.unlockSkill("push_up");
        assertEquals(false, tree.isComplete());
    }

    /**
     * Tests that isComplete returns true.
     */
    @Test
    public void testIsCompleteEmpty() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        assertEquals(true, tree.isComplete());
    }

    /**
     * Tests that equals returns true.
     */
    @Test
    public void testEquals() {
        CalisthenicsSkillTree tree1 = new CalisthenicsSkillTree1L();
        CalisthenicsSkillTree tree2 = new CalisthenicsSkillTree1L();
        tree1.addSkill("push_up");
        tree2.addSkill("push_up");
        assertEquals(true, tree1.equals(tree2));
    }

    /**
     * Tests that equals returns false.
     */
    @Test
    public void testEqualsFalse() {
        CalisthenicsSkillTree tree1 = new CalisthenicsSkillTree1L();
        CalisthenicsSkillTree tree2 = new CalisthenicsSkillTree1L();
        tree1.addSkill("push_up");
        tree2.addSkill("pull_up");
        assertEquals(false, tree1.equals(tree2));
    }

    /**
     * Tests that toString returns the correct string rep.
     */
    @Test
    public void testToString() {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();
        tree.addSkill("push_up");
        tree.unlockSkill("push_up");
        assertEquals("Unlocked Skills: {push_up}\nLocked Skills: {}",
                tree.toString());
    }
}
