package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AlertsPage;

/**
 * Pruebas del módulo Alerts.
 * Cubre: TC019
 */
public class AlertsTest extends BaseTest {

    private AlertsPage alertsPage;

    @BeforeMethod
    public void goToAlerts() {
        alertsPage = new AlertsPage(driver);
        alertsPage.navigateTo();
    }

    // TC019 - Aceptar alerta simple
    @Test(description = "TC019 - Aceptar alerta simple")
    public void testAceptarAlertaSimple() {
        alertsPage.triggerSimpleAlert();
        String textoAlerta = alertsPage.getAlertText();
        Assert.assertTrue(textoAlerta.contains("You clicked a button"),
                "El texto de la alerta debe indicar que se hizo clic en un botón");
        alertsPage.acceptAlert();
        // Verificar que la página sigue accesible (sin alert abierta)
        Assert.assertTrue(driver.getTitle().length() > 0,
                "La página debe seguir disponible tras cerrar la alerta");
    }
}
