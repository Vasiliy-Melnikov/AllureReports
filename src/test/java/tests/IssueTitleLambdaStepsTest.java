package tests;

import org.junit.jupiter.api.Test;
import pages.RepositoryPage;

import static io.qameta.allure.Allure.step;

public class IssueTitleLambdaStepsTest extends TestBase {

    private final String OWNER = "Vasiliy-Melnikov";
    private final String REPO = "Operations";
    private final int ISSUE_NUMBER = 1;
    private final String EXPECTED_TITLE = "Issue for test";

    @Test
    void checkIssueTitle_lambdaSteps() {
        RepositoryPage page = new RepositoryPage();

        step("Open issue page", () ->
                page.openIssue(OWNER, REPO, ISSUE_NUMBER));

        step("Check issue title", () ->
                page.checkIssueTitle(EXPECTED_TITLE));
    }
}