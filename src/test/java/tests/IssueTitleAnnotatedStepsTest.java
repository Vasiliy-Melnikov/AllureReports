package tests;

import org.junit.jupiter.api.Test;
import steps.WebSteps;

public class IssueTitleAnnotatedStepsTest extends TestBase {

    @Test
    void checkIssueTitleStepAnnotationTest() {
        WebSteps steps = new WebSteps();
        steps.openIssue(OWNER, REPO, ISSUE_NUMBER);
        steps.checkIssueTitle(EXPECTED_TITLE);
    }
}