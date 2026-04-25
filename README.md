# AA2 EV02

## Estructura del proyecto

- `src/`: código Java en paquete `co.empresa`
- `Web/`: aplicación web
- `Web/WEB-INF/web.xml`: configuración de servlets
- `build-lib/servlet-api.jar`: stub de compilación de la API de servlets
- `dist/AA2EV02.war`: paquete WAR generado

## Cómo compilar

Ejecuta en la raíz del proyecto:

```powershell
build.cmd
```

## Cómo generar el WAR

Ejecuta:

```powershell
deploy.cmd
```

El WAR resultante queda en `dist/AA2EV02.war`.

## Nota importante

- El `servlet-api.jar` incluido es solo un stub de compilación y se encuentra en `build-lib/`.
- Para ejecutar en Tomcat necesitas un Tomcat real y el driver MySQL correcto en `Web/WEB-INF/lib`.
- Usa `download-mysql-driver.cmd` para descargar automáticamente el driver MySQL más reciente disponible desde Maven Central.
- Si la versión más reciente no está disponible, el script buscará versiones anteriores con jar público.
- `database.sql/mysql-setup.sql` contiene el script SQL de creación de la base de datos y tabla.

## Requisitos de ejecución

1. Instala Tomcat.
2. Copia el driver MySQL real (`mysql-connector-java-*.jar`) a `Web/WEB-INF/lib`.
3. Despliega `dist/AA2EV02.war` en Tomcat.
4. Asegúrate de tener la base de datos `seguridad` con la tabla `documentos`.
