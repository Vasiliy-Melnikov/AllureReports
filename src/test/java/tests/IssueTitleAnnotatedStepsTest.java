package tests;

import org.junit.jupiter.api.Test;
import steps.WebSteps;

public class IssueTitleAnnotatedStepsTest extends TestBase {

    private final String OWNER = "Vasiliy-Melnikov";
    private final String REPO = "Operations";
    private final int ISSUE_NUMBER = 1;
    private final String EXPECTED_TITLE = "Issue for test";

    @Test
    void checkIssueTitle_stepAnnotation() {
        WebSteps steps = new WebSteps();
        steps.openIssue(OWNER, REPO, ISSUE_NUMBER);
        steps.checkIssueTitle(EXPECTED_TITLE);
    }
}