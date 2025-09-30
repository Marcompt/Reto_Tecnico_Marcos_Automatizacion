package co.sqasa.stepdefinitions;

import co.sqasa.questions.SelectedDate;
import co.sqasa.tasks.OpenThePage;
import co.sqasa.tasks.SelectDate;
import co.sqasa.tasks.TryToTypeDate;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;

public class DatepickerStepDefinition {

    @Managed(driver = "chrome")
    WebDriver navegador;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("Marcos").can(BrowseTheWeb.with(navegador));
    }

    @Given("el usuario abre la página del Datepicker")
    public void elUsuarioAbreLaPaginaDelDatepicker() {
        theActorInTheSpotlight().attemptsTo(OpenThePage.datepicker());
    }

    @When("selecciona el día {int} del mes actual")
    public void seleccionaDiaMesActual(int dia) {
        theActorInTheSpotlight().attemptsTo(SelectDate.onCalendar(String.valueOf(dia), false));
    }

    @When("selecciona el día {int} del próximo mes")
    public void seleccionaDiaProximoMes(int dia) {
        theActorInTheSpotlight().attemptsTo(SelectDate.onCalendar(String.valueOf(dia), true));
    }

    @When("intenta escribir manualmente una fecha")
    public void intentaEscribirFechaManual() {
        theActorInTheSpotlight().attemptsTo(TryToTypeDate.manually("01/01/2025"));
    }

    @Then("la fecha seleccionada debe contener {string}")
    public void validarFechaSeleccionada(String diaEsperado) {
        theActorInTheSpotlight().should(seeThat(SelectedDate.inField(), containsString(diaEsperado)));
    }

    @Then("el campo no debe permitir edición manual")
    public void validarCampoNoEditable() {
        theActorInTheSpotlight().should(seeThat(SelectedDate.inField(), not(containsString("01/01/2025"))));
    }
}
