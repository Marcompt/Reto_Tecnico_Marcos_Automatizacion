package co.sqasa.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
public class AbrirPagina implements Task {
    public static AbrirPagina delDatepicker() {
        return Tasks.instrumented(AbrirPagina.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("https://jqueryui.com/datepicker/"));
    }
}