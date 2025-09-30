package co.sqasa.tasks;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.Tasks;

public class SeleccionarFecha implements Task {
    private final String dia;
    private final boolean siguienteMes;

    public SeleccionarFecha(String dia, boolean siguienteMes) {
        this.dia = dia;
        this.siguienteMes = siguienteMes;
    }

    public static SeleccionarFecha enCalendario(String dia, boolean siguienteMes) {
        return Tasks.instrumented(SeleccionarFecha.class, dia, siguienteMes);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Switch.toFrame(DatepickerPage.IFRAME),
                Click.on(DatepickerPage.DATE_FIELD)
        );

        if (siguienteMes) {
            actor.attemptsTo(Click.on(DatepickerPage.NEXT_MONTH));
        }

        actor.attemptsTo(Click.on(DatepickerPage.DAY(dia)));
    }
}