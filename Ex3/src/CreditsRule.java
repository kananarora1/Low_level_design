public class CreditsRule implements EligibilityRule {
    @Override
    public boolean check(StudentProfile s) {
        return s.earnedCredits >= 20;
    }

    @Override
    public String getReason() {
        return "credits below 20";
    }
}
