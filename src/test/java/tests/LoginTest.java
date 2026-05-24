package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * Pruebas del módulo Login.
 * Cubre: TC001, TC002, TC003, TC004
 */
public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void goToLogin() {
        loginPage = new LoginPage(driver);
        loginPage.navigateTo();
    }

    // TC001 - Login con credenciales válidas
    @Test(description = "TC001 - Login con credenciales válidas")
    public void testLoginValido() {
        loginPage.login("testuser", "Test@1234");
        Assert.assertTrue(loginPage.isLoggedIn(),
                "El usuario debería estar en su perfil tras login exitoso");
    }

    // TC002 - Login con contraseña incorrecta
    @Test(description = "TC002 - Login con contraseña incorrecta")
    public void testLoginContrasenaIncorrecta() {
        loginPage.login("testuser", "wrongpass");
        String mensaje = loginPage.getErrorMessage();
        Assert.assertTrue(mensaje.contains("Invalid username or password"),
                "Debe mostrar mensaje de credenciales inválidas");
    }

    // TC003 - Login con campos vacíos
    @Test(description = "TC003 - Login con campos vacíos")
    public void testLoginCamposVacios() {
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isUsernameBorderRed(),
                "El campo username debe resaltarse en rojo cuando está vacío");
    }

    // TC004 - Login con usuario inexistente
    @Test(description = "TC004 - Login con usuario inexistente")
    public void testLoginUsuarioInexistente() {
        loginPage.login("noexiste", "Test@1234");
        String mensaje = loginPage.getErrorMessage();
        Assert.assertTrue(mensaje.contains("Invalid username or password"),
                "Debe mostrar mensaje de credenciales inválidas para usuario inexistente");
    }
}
