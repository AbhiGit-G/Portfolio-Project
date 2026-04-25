import components.set.Set;

/**
 * A demo that prints out a calisthenics skill tree
 */
public class CalisthenicsSkillTreePrinter {

    /**
     * Prints the current state of the skill tree.
     *
     * @param tree
     *            the skill tree to print
     */
    public static void printTree(CalisthenicsSkillTree tree) {
        System.out.println("Calisthenics Skill Tree (demo)");
        System.out.println();
        System.out.println("SKILL YOU HAVE UNLOCKED::");
        Set<String> unlocked = tree.getUnlockedSkills();
        if (unlocked.size() == 0) {
            System.out.println("Work harder. You have nothing unlocked.");
        } else {
            for (String skill : unlocked) {
                System.out.println("  [X] " + skill);
            }
        }

        System.out.println();
        System.out.println("SKILLS YOU CAN UNLOCK:");
        Set<String> locked = tree.getLockedSkills();
        boolean anyAvailable = false;
        for (String skill : locked) {
            if (tree.canUnlock(skill)) {
                System.out.println("  [ ] " + skill);
                anyAvailable = true;
            }
        }
        if (!anyAvailable) {
            System.out.println(" None Availble.");
        }

        System.out.println();
        System.out.println("LOCKED SKILLS:");
        for (String skill : locked) {
            if (!tree.canUnlock(skill)) {
                System.out.println("  [X] " + skill);
            }
        }

        System.out.println();
        if (tree.isComplete()) {
            System.out.println(
                    "Skill tree complete! You have unlocked everything!");
        } else {
            System.out.println("Keep going!");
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

        printTree(tree);
    }
}
