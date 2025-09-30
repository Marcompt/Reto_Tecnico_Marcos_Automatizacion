Feature: Automatización del Datepicker

  Scenario: Seleccionar el día 15 del mes actual
    Given el usuario abre la página del Datepicker
    When selecciona el día 15 del mes actual
    Then la fecha seleccionada debe contener "15"

  Scenario: Seleccionar el día 10 del próximo mes
    Given el usuario abre la página del Datepicker
    When selecciona el día 10 del próximo mes
    Then la fecha seleccionada debe contener "10"

  Scenario: Validar que el campo no permite edición manual
    Given el usuario abre la página del Datepicker
    When intenta escribir manualmente una fecha
    Then el campo no debe permitir edición manual