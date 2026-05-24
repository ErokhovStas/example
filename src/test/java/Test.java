import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * @author
 */
public class SearchTests {
    @Test
    void successfulSearchTest() {
        Configuration.holdBrowserOpen = true;

        open("https://www.google.com/");
        $("[name=q]").setValue("wey07").pressEnter();
    }

}
