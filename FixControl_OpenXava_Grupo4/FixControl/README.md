# FixControl · Grupo 4

Proyecto 6 de Validación y Verificación de Software, Universidad de Las Américas. Esqueleto de gestión de reparaciones generado con OpenXava 7.5.3. Los autores del trabajo son Jorge Ramos, Emil Encalada, Esteban Cueva y Stheeven Quishpe.

## Ejecutar en Windows

1. Descomprime el proyecto y abre PowerShell en la carpeta que contiene `pom.xml`.
2. Comprueba que `java -version` y `mvn -version` usan un **JDK 21** y **Maven 3.9**. La primera compilación necesita Internet para descargar dependencias.
3. Ejecuta `.\iniciar.ps1`. También puedes pegar directamente en PowerShell el contenido de ese archivo.
4. Abre **http://localhost:8080/fixcontrol/**. El acceso inicial del arquetipo para esta práctica local es `admin` / `admin`. Usa el navegador en español para ver las etiquetas del informe.
5. Para detener la aplicación, presiona Ctrl+C. Los datos locales quedan en `data/`. Usa una sola instancia a la vez.

En Linux o macOS, desde la carpeta del proyecto ejecuta `sh iniciar.sh`. En OpenXava Studio importa el proyecto Maven, ejecuta `mvn package` y lanza la clase `ec.edu.udla.fixcontrol.run.fixcontrol` con la raíz del proyecto como directorio de trabajo. Puertos utilizados: 8080 para el servidor web y 1666 para HSQLDB.

## Repetir la verificación

| Módulo | Acción | Resultado esperado |
|---|---|---|
| Clientes | Crear a Elena Mora con teléfono 0991234567 y correo elena@example.test. | Se genera un código CL y se guarda el cliente. |
| Técnicos | Crear a Diego Ruiz, especialidad Diagnóstico de celulares. | Se genera un identificador. |
| Dispositivos | Elegir a Elena Mora, ingresar Samsung, Galaxy A54 y serie fc-lab-054. | El equipo recibe código EQ. Al volver a abrirlo, la serie es FC-LAB-054. |
| Órdenes de reparación | Elegir el equipo y a Diego. Registrar el problema, un costo de USD 85,50 y una entrega de ayer frente al ingreso de hoy. Intentar guardar. | Se muestra el error de fechas y se conserva el formulario. |
| Órdenes de reparación | Conservar el folio y los demás valores. Cambiar la entrega a tres días después del ingreso y guardar. | En la lista aparece una orden pendiente. Al abrirla conserva el técnico, el equipo y la estimación. El folio cambia en cada ejecución. |
| Cuentas de usuario | Intentar guardar tecnico.demo con perfil técnico y sin técnico asociado. Repetir seleccionando a Diego. | El primer intento se rechaza y el segundo crea la cuenta de dominio. |
| Eventos de auditoría | Abrir el módulo desde el menú. | Lista de consulta con acciones para exportar. La primera fase no escribe automáticamente eventos al guardar órdenes. |
| Dispositivos | Intentar crear otro equipo con la serie Fc-LaB-054. | La base rechaza el duplicado. La versión evaluada muestra el identificador de la restricción. |

## Consultar las tablas y las claves

Con la aplicación abierta y tras visitar un módulo, ejecuta en una segunda ventana de PowerShell desde la raíz:

```powershell
$deps = (Get-Content -Raw target/classpath.txt).Trim()
java -cp "$deps" herramientas/VerificarModelo.java
```

La utilidad consulta metadatos, comprueba que existan las seis tablas y sus claves primarias, cuenta siete claves foráneas e imprime las órdenes con su cliente, serie, técnico, costo y fecha. Es de solo lectura. El archivo `evidencias/verificacion-jdbc.txt` conserva la salida de la práctica con datos ficticios.

## Correspondencia con el Avance 5

Seis entidades JPA y un valor embebido: Cliente, Dispositivo, Tecnico, CuentaUsuario, OrdenReparacion, EventoAuditoria y Estimacion. El paquete de dominio está en `src/main/java/ec/edu/udla/fixcontrol/model/`. La configuración de módulos está en `src/main/resources/xava/application.xml`. Se conserva el perfil autónomo HSQLDB del arquetipo. El diseño previsto para MySQL necesita su propio controlador y configuración antes de verificarlo en ese motor.

Esta entrega cubre estructura, persistencia, validaciones básicas y pantallas. Las cuentas de dominio son diferentes de las credenciales de NaviOX. La emisión atómica de eventos, los permisos por rol, el cierre inmutable, los reintentos idempotentes y la exclusión concurrente de órdenes activas pertenecen a la lógica transaccional posterior.

## Subir el código al repositorio del grupo

El repositorio indicado es https://github.com/Jorgerv1105/FixControl. Si sigue vacío, desde la carpeta que contiene este README ejecuta con tu cuenta de GitHub:

```console
git init -b main
git add .
git commit -m "Implementar clases y modulos OpenXava de FixControl"
git remote add origin https://github.com/Jorgerv1105/FixControl.git
git push -u origin main
```

Comprueba en GitHub que aparezcan `pom.xml`, `src/` y el README en la raíz. El directorio de datos locales y los binarios de compilación se excluyen con `.gitignore`.

## Documentación oficial

- [Primeros pasos](https://openxava.org/OpenXavaDoc/docs/getting-started_es.html)
- [Modelo](https://openxava.org/OpenXavaDoc/docs/model_es.html)
- [Vista](https://openxava.org/OpenXavaDoc/docs/view_es.html)
