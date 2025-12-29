package tests;

import org.junit.jupiter.api.Test;
import pages.RepositoryPage;

import static io.qameta.allure.Allure.step;

public class IssueTitleLambdaStepsTest extends TestBase {

    @Test
    void checkIssueTitleLambdaStepsTest() {
        RepositoryPage page = new RepositoryPage();

        step("Open issue page", () ->
                page.openIssue(OWNER, REPO, ISSUE_NUMBER));

        step("Check issue title", () ->
                page.checkIssueTitle(EXPECTED_TITLE));
    }
}