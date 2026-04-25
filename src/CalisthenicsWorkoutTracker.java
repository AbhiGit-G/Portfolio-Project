/**
 * user progressing through a calisthenics skill tree (DEMO).
 */
public class CalisthenicsWorkoutTracker {

    /**
     * Attempts to unlock a skill and prints the result.
     *
     * @param tree
     *            the skill tree
     * @param skill
     *            the skill to attempt to unlock
     */
    public static void attemptUnlock(CalisthenicsSkillTree tree, String skill) {
        if (tree.isUnlocked(skill)) {
            System.out.println("  Already unlocked: " + skill);
        } else if (tree.canUnlock(skill)) {
            tree.unlockSkill(skill);
            System.out.println("  Unlocked: " + skill + "!");
        } else {
            System.out.println("  Can't unlock yet: " + skill
                    + " (prerequisites not met)");
        }
    }

    /**
     * Main method.
     *
     * @param args
     */
    public static void main(String[] args) {
        CalisthenicsSkillTree tree = new CalisthenicsSkillTree1L();

        tree.addSkill("push_up");
        tree.addSkill("pull_up");
        tree.addSkill("dip");
        tree.addSkill("muscle_up");
        tree.addSkill("handstand");
        tree.addSkill("handstand_push_up");

        tree.addPrerequisite("dip", "push_up");
        tree.addPrerequisite("muscle_up", "pull_up");
        tree.addPrerequisite("muscle_up", "dip");
        tree.addPrerequisite("handstand_push_up", "handstand");

        System.out.println("Workout Progression Tracker");
        System.out.println();

        System.out.println("Week 1:");
        attemptUnlock(tree, "muscle_up");
        attemptUnlock(tree, "push_up");
        attemptUnlock(tree, "pull_up");
        System.out.println("  Progress: " + tree.getUnlockedSkills().size()
                + "/" + tree.getAllSkills().size() + " skills");

        System.out.println();

        System.out.println("Week 2:");
        attemptUnlock(tree, "dip");
        attemptUnlock(tree, "handstand");
        System.out.println("  Progress: " + tree.getUnlockedSkills().size()
                + "/" + tree.getAllSkills().size() + " skills");

        System.out.println();

        System.out.println("Week 3:");
        attemptUnlock(tree, "muscle_up");
        attemptUnlock(tree, "handstand_push_up");
        System.out.println("  Progress: " + tree.getUnlockedSkills().size()
                + "/" + tree.getAllSkills().size() + " skills");

        System.out.println();

        if (tree.isComplete()) {
            System.out.println(
                    "Congrats, you've mastered the skill tree! S tier!!!!");
        }
    }
}
