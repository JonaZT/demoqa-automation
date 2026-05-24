# DemoQA Automation — Proyecto QA Final

## Tecnologías
- Java 11+
- Selenium WebDriver 4.x
- TestNG 7.x
- WebDriverManager (descarga automática del ChromeDriver)
- Maven
- Patrón: Page Object Model (POM)

## Estructura del proyecto

```
demoqa-automation/
├── pom.xml
└── src/
    ├── main/java/
    │   ├── pages/
    │   │   ├── BasePage.java        ← Clase base de páginas
    │   │   ├── LoginPage.java       ← TC001–TC004
    │   │   ├── TextBoxPage.java     ← TC008–TC009
    │   │   ├── ButtonsPage.java     ← TC013–TC015
    │   │   └── AlertsPage.java      ← TC019
    │   └── utils/
    │       ├── DriverManager.java   ← Singleton WebDriver
    │       └── WaitUtils.java       ← Esperas explícitas
    └── test/java/
        └── tests/
            ├── BaseTest.java        ← setUp / tearDown
            ├── LoginTest.java
            ├── TextBoxTest.java
            ├── ButtonsTest.java
            └── AlertsTest.java
```

## Cómo ejecutar

### Requisitos previos
- JDK 11 o superior instalado
- Maven instalado
- Google Chrome instalado (WebDriverManager descarga el driver automáticamente)

### Desde línea de comandos
```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar solo una clase
mvn test -Dtest=LoginTest

# Ejecutar un solo método
mvn test -Dtest=LoginTest#testLoginValido
```

### Desde IntelliJ IDEA
1. Abrir el proyecto (File → Open → carpeta `demoqa-automation`)
2. Maven se sincroniza automáticamente
3. Click derecho sobre `testng.xml` → Run

## Buenas prácticas aplicadas
- **Page Object Model**: cada página tiene su propia clase en `pages/`
- **WebDriverWait**: todas las esperas usan `WaitUtils`, nunca `Thread.sleep()`
- **Assertions TestNG**: cada test valida el resultado esperado
- **Singleton Driver**: un solo navegador por ejecución de clase
- **Métodos reutilizables**: `login()`, `fillForm()`, etc.
- **Capas separadas**: pages / tests / utils

## Casos de prueba automatizados

| ID     | Módulo   | Tipo        | Clase de test   |
|--------|----------|-------------|-----------------|
| TC001  | Login    | Funcional   | LoginTest       |
| TC002  | Login    | Negativa    | LoginTest       |
| TC003  | Login    | Negativa    | LoginTest       |
| TC004  | Login    | Negativa    | LoginTest       |
| TC008  | Text Box | Funcional   | TextBoxTest     |
| TC009  | Text Box | Negativa    | TextBoxTest     |
| TC013  | Buttons  | Funcional   | ButtonsTest     |
| TC014  | Buttons  | Funcional   | ButtonsTest     |
| TC015  | Buttons  | Funcional   | ButtonsTest     |
| TC019  | Alerts   | Funcional   | AlertsTest      |
