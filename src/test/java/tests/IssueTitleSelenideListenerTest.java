package tests;

import org.junit.jupiter.api.Test;
import pages.RepositoryPage;

public class IssueTitleSelenideListenerTest extends TestBase {

    private final String OWNER = "Vasiliy-Melnikov";
    private final String REPO = "Operations";
    private final int ISSUE_NUMBER = 1;
    private final String EXPECTED_TITLE = "Issue for test";

    @Test
    void checkIssueTitle_pureSelenide() {
        new RepositoryPage()
                .openIssue(OWNER, REPO, ISSUE_NUMBER)
                .checkIssueTitle(EXPECTED_TITLE);
    }
}