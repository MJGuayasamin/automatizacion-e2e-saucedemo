Proyecto de Automatización E2E - PARABANK

Este proyecto automatiza las pruebas de las funcionalidades de la aplicación PARABANK:
- Registro de usuario.
- Retiro de dinero.
- Transferencia entre cuentas.
- Validación de mensajes de éxito y error.

Se utilizó Serenity BDD con Screenplay y Cucumber para el desarrollo.
- Java 17+
- Maven 3.6+
- Chrome
- Conexión a internet para acceder PARABANK

Estructura del proyecto
- src/test/resources/features/ : Features en Gherkin.
- src/main/java/com/automatizacion/e2e/ui/ : Page Objects.
- src/main/java/com/automatizacion/e2e/tasks/ : Tasks para Screenplay.
- src/test/java/com/automatizacion/e2e/stepDefinitions/ : Step Definitions.
- src/test/java/com/automatizacion/e2e/runners/ : Runners de Cucumber con Serenity.

Ejecución de pruebas
1. Abrir el proyecto en el IDE o terminal.
2. Ejecutar las pruebas con Maven desde el terminal mvn clean verify -Dwebdriver.driver=chrome -Dserenity.fail.on.tests.failure=false
   Esto ejecuta los tests y genera los resultados, incluso si algunos tests fallan.
3. En caso de que los reportes HTML no se generen automáticamente ejecutar mvn serenity:aggregate
   Esto construye los reportes a partir de los resultados de la ejecución sin volver a correr los tests.
4. Revisar los reportes generados en target/site/serenity
