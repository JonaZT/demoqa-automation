package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ButtonsPage;

/**
 * Pruebas del módulo Buttons.
 * Cubre: TC013, TC014, TC015
 */
public class ButtonsTest extends BaseTest {

    private ButtonsPage buttonsPage;

    @BeforeMethod
    public void goToButtons() {
        buttonsPage = new ButtonsPage(driver);
        buttonsPage.navigateTo();
    }

    // TC013 - Clic simple en "Click Me"
    @Test(description = "TC013 - Clic simple en botón dinámico")
    public void testClickSimple() {
        buttonsPage.clickDynamicButton();
        String mensaje = buttonsPage.getDynamicClickMessage();
        Assert.assertEquals(mensaje, "You have done a dynamic click",
                "Debe mostrar mensaje de clic dinámico");
    }

    // TC014 - Doble clic en botón
    @Test(description = "TC014 - Doble clic en botón")
    public void testDobleClick() {
        buttonsPage.doubleClickButton();
        String mensaje = buttonsPage.getDoubleClickMessage();
        Assert.assertEquals(mensaje, "You have double clicked",
                "Debe mostrar mensaje de doble clic");
    }

    // TC015 - Clic derecho en botón
    @Test(description = "TC015 - Clic derecho en botón")
    public void testClickDerecho() {
        buttonsPage.rightClickButton();
        String mensaje = buttonsPage.getRightClickMessage();
        Assert.assertEquals(mensaje, "You have done a right click",
                "Debe mostrar mensaje de clic derecho");
    }
}
