package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.TextBoxPage;

/**
 * Pruebas del módulo Text Box.
 * Cubre: TC008, TC009
 */
public class TextBoxTest extends BaseTest {

    private TextBoxPage textBoxPage;

    @BeforeMethod
    public void goToTextBox() {
        textBoxPage = new TextBoxPage(driver);
        textBoxPage.navigateTo();
    }

    // TC008 - Envío de formulario con datos válidos
    @Test(description = "TC008 - Envío de formulario con datos válidos")
    public void testFormularioValido() {
        textBoxPage.fillForm(
                "Juan Pérez",
                "juan@mail.com",
                "Av. Principal 123",
                "Calle Permanente 456"
        );
        textBoxPage.submit();

        String outputName = textBoxPage.getOutputName();
        Assert.assertTrue(outputName.contains("Juan Pérez"),
                "La tabla de salida debe mostrar el nombre ingresado");

        String outputEmail = textBoxPage.getOutputEmail();
        Assert.assertTrue(outputEmail.contains("juan@mail.com"),
                "La tabla de salida debe mostrar el email ingresado");
    }

    // TC009 - Envío con email con formato inválido
    @Test(description = "TC009 - Email con formato inválido")
    public void testEmailInvalido() {
        textBoxPage.fillForm(
                "Juan Pérez",
                "juanmail.com",    // email sin @
                "Av. Principal 123",
                "Calle Permanente 456"
        );
        textBoxPage.submit();

        Assert.assertTrue(textBoxPage.isEmailHighlightedRed(),
                "El campo email debe resaltarse en rojo con formato inválido");
    }
}
