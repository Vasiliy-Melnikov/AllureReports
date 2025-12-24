package steps;

import io.qameta.allure.Step;
import pages.RepositoryPage;

public class WebSteps {

    private final RepositoryPage page = new RepositoryPage();

    @Step("Open issue {owner}/{repo} #{issueNumber}")
    public void openIssue(String owner, String repo, int issueNumber) {
        page.openIssue(owner, repo, issueNumber);
    }

    @Step("Check issue title: {expectedTitle}")
    public void checkIssueTitle(String expectedTitle) {
        page.checkIssueTitle(expectedTitle);
    }
}