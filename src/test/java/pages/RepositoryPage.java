package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RepositoryPage {

    private final SelenideElement issuePageContent = $("main");

    public RepositoryPage openIssue(String owner, String repo, int issueNumber) {
        open(String.format("/%s/%s/issues/%d", owner, repo, issueNumber));
        return this;
    }

    public RepositoryPage checkIssueTitle(String expectedTitle) {
        issuePageContent.shouldHave(Condition.text(expectedTitle));
        return this;
    }
}