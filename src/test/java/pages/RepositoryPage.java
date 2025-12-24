package pages;

import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.*;

public class RepositoryPage {

    public RepositoryPage openIssue(String owner, String repo, int issueNumber) {
        open(String.format("/%s/%s/issues/%d", owner, repo, issueNumber));
        return this;
    }

    public RepositoryPage checkIssueTitle(String expectedTitle) {
        $("main").shouldHave(Condition.text(expectedTitle));
        return this;
    }
}