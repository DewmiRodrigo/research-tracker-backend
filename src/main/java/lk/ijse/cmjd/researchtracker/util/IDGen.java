package lk.ijse.cmjd.researchtracker.util;

public class IDGen {

    private static int userCounter = 1;
    private static int projectCounter = 1;
    private static int milestoneCounter = 1;
    private static int documentCounter = 1;

    public static String generateUserID() {
        return String.format("admin-%03d", userCounter++);
    }

    public static String generateProjectID() {
        return String.format("proj-%03d", projectCounter++);
    }

    public static String generateMilestoneID() {
        return String.format("mile-%03d", milestoneCounter++);
    }

    public static String generateDocumentID() {
        return String.format("doc-%03d", documentCounter++);
    }
}
