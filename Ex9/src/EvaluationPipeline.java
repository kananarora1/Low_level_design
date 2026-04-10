public class EvaluationPipeline {
    private final PlagiarismCheckService plagChecker;
    private final GradingService grader;
    private final ReportService writer;
    private final Rubric rubric;

    public EvaluationPipeline() {
        this(new PlagiarismChecker(), new CodeGrader(), new ReportWriter(), new Rubric());
    }

    public EvaluationPipeline(PlagiarismCheckService plagChecker, GradingService grader,
                               ReportService writer, Rubric rubric) {
        this.plagChecker = plagChecker;
        this.grader = grader;
        this.writer = writer;
        this.rubric = rubric;
    }

    public void evaluate(Submission sub) {
        int plag = plagChecker.check(sub);
        System.out.println("PlagiarismScore=" + plag);

        int code = grader.grade(sub, rubric);
        System.out.println("CodeScore=" + code);

        String reportName = writer.write(sub, plag, code);
        System.out.println("Report written: " + reportName);

        int total = plag + code;
        String result = (total >= 90) ? "PASS" : "FAIL";
        System.out.println("FINAL: " + result + " (total=" + total + ")");
    }
}
