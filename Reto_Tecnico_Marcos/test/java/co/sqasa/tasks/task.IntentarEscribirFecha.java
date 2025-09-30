package co.sqasa.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class IntentarEscribirFecha implements Task {
    private final String fecha;

    public IntentarEscribirFecha(String fecha) {
        this.fecha = fecha;
    }

    public static IntentarEscribirFecha con(String fecha) {
        return Tasks.instrumented(IntentarEscribirFecha.class, fecha);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
        WebElement campo = driver.findElement(By.id("datepicker"));
        campo.sendKeys(fecha);
    }
}