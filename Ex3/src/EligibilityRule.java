public interface EligibilityRule {
    boolean check(StudentProfile s);
    String getReason();
}
