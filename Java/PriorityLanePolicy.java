public class PriorityLanePolicy implements PriorityPolicy {
    private boolean pwdEligible;
    private boolean seniorEligible;
    private boolean facultyEligible;
    private String idRule;

    public PriorityLanePolicy(boolean pwd, boolean senior, boolean faculty, String idRule) {
        this.pwdEligible = pwd;
        this.seniorEligible = senior;
        this.facultyEligible = faculty;
        this.idRule = idRule;
    }

    public boolean isEligible(Customer c, boolean hasId) {
        boolean groupMatch =
            (pwdEligible && c.isPwd()) ||
            (seniorEligible && c.isSenior()) ||
            (facultyEligible && c.getClassification().equals("Faculty"));
        if (!groupMatch) return false;
        if (idRule.equals("required")) return hasId;
        return true;
    }

    public String getIdRule() { return idRule; }
}