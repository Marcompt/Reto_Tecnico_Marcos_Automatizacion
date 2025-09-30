package co.sqasa.questions;
import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Value;


public class SelectedDate {
    public static Question<String> value() {
        return actor -> BrowseTheWeb.as(actor).getDriver()
                .findElement(By.id("datepicker")).getAttribute("value");
    }
}