package tests;

import org.junit.jupiter.api.Test;
import pages.RepositoryPage;

public class IssueTitleSelenideListenerTest extends TestBase {

    @Test
    void checkIssueTitlePureSelenideTest() {
        new RepositoryPage()
                .openIssue(OWNER, REPO, ISSUE_NUMBER)
                .checkIssueTitle(EXPECTED_TITLE);
    }
}