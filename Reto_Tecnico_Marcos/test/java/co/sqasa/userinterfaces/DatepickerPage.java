package co.sqasa.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {
    public static final Target IFRAME = Target.the("iframe del calendario")
            .located(By.cssSelector(".demo-frame"));

    public static final Target DATE_FIELD = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_MONTH = Target.the("botón siguiente mes")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static Target DAY(String day) {
        return Target.the("día " + day)
                .located(By.xpath("//a[text()='" + day + "']"));
    }