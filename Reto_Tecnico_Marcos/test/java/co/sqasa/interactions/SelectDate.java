package co.sqasa.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SelectDay implements Interaction {

    private final int day;

    public SelectDay(int day) {
        this.day = day;
    }

    public static SelectDay of(int day) {
        return new SelectDay(day);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // cambiar al iframe
        driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));

        // abrir calendario
        driver.findElement(By.id("datepicker")).click();

        // seleccionar el día
        driver.findElement(By.linkText(String.valueOf(day))).click();

        // regresar al contenido principal
        driver.switchTo().defaultContent();
    }
}