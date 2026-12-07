# Documentación del Flujo de Trabajo Asistido (Agéntico)

## 1. Objetivo
Diseñar, implementar, documentar y validar el caso de uso **Localizar y Despachar Canales de Notificación Bibliográfica** aplicando el patrón **Service Locator** en Java, permitiendo registrar y recuperar servicios por clave desde un registro central sin que el consumidor instancie implementaciones concretas, demostrando manejo explícito y controlado ante claves inexistentes y entregando código en español, diagramas UML en SVG e infografía.

## 2. Entradas
* **Especificación funcional:** Registro centralizado (`LocalizadorServiciosBiblioteca`) que almacena implementaciones de `ServicioNotificacion` bajo claves lógicas (`"NOTIF_CORREO"`, `"NOTIF_SMS"`, `"NOTIF_PUSH"`).
* **Criterios de aceptación:**
  * Registro y recuperación de servicios por clave definida; consumidores acoplados únicamente a la interfaz `ServicioNotificacion`.
  * Demostración ejecutable tanto de claves válidas como de claves inexistentes con comportamiento explícito y controlado (`ServicioNoEncontradoException`).
  * Análisis en `README.md` sobre qué dependencia queda oculta y cuándo preferir **Inyección de Dependencias (DI)**.
* **Entregables obligatorios:** Código Java organizado en carpetas en español, `README.md`, `docs/flujo_agentico.md`, diagramas UML en `.svg` dentro de `docs/uml/` y `docs/infografia_patron.pdf`.

## 3. Pasos del Flujo de Trabajo
1. **Definición de interfaz e implementaciones de servicio:** Creación de `ServicioNotificacion` y sus tres implementaciones (`ServicioNotificacionCorreo`, `ServicioNotificacionSms`, `ServicioNotificacionPush`).
2. **Implementación del registro y control de errores:** Codificación de `LocalizadorServiciosBiblioteca` con `ConcurrentHashMap` y `ServicioNoEncontradoException` detallando la clave solicitada y las claves válidas disponibles.
3. **Implementación de consumidores y demostración en `Main.java`:** Desarrollo de `ModuloPrestamosBiblioteca`, `ModuloDevolucionesBiblioteca` y `Main` probando claves registradas y claves inexistentes.
4. **Generación de diagramas UML en SVG:** Creación de `diagrama_clases.svg` y `diagrama_secuencia.svg` con los roles del patrón y el flujo de localización exitosa y fallida.
5. **Redacción de documentación e infografía:** Explicación de dependencias ocultas vs. DI en `README.md`, documentación del proceso en `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA / Agente de Codificación (LLM):** Utilizado para estructurar los paquetes Java, implementar el registro de servicios y manejo de excepciones, generar los diagramas UML en SVG y redactar la documentación.
* **Compilador y Entorno Java (JDK):** `javac` y `java` para compilar los paquetes y ejecutar los escenarios de demostración.
* **Generador de Documentos PDF (ReportLab / Python):** Creación de la infografía `docs/infografia_patron.pdf`.
* **Control de Versiones (Git) y Navegador Web:** Control de versiones del repositorio e inspección visual de los diagramas `.svg`.

## 5. Archivos Generados
* `src/mx/com/cuh/biblioteca/servicios/ServicioNotificacion.java`
* `src/mx/com/cuh/biblioteca/servicios/ServicioNotificacionCorreo.java`
* `src/mx/com/cuh/biblioteca/servicios/ServicioNotificacionSms.java`
* `src/mx/com/cuh/biblioteca/servicios/ServicioNotificacionPush.java`
* `src/mx/com/cuh/biblioteca/localizador/ServicioNoEncontradoException.java`
* `src/mx/com/cuh/biblioteca/localizador/LocalizadorServiciosBiblioteca.java`
* `src/mx/com/cuh/biblioteca/consumidores/ModuloPrestamosBiblioteca.java`
* `src/mx/com/cuh/biblioteca/consumidores/ModuloDevolucionesBiblioteca.java`
* `src/mx/com/cuh/biblioteca/Main.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana del Flujo Asistido
* **Verificación de desacoplamiento en consumidores:** Se revisaron `ModuloPrestamosBiblioteca.java` y `ModuloDevolucionesBiblioteca.java` comprobando que ninguno importa clases concretas del paquete `servicios` (`Correo`, `Sms` ni `Push`), operando únicamente con `ServicioNotificacion`.
* **Validación de comportamiento controlado ante clave inexistente:** Se comprobó que `obtenerServicio("NOTIF_WHATSAPP")` y `obtenerServicio("NOTIF_TELEGRAM")` lanzan `ServicioNoEncontradoException` con mensaje descriptivo y permiten recuperación controlada.
* **Revisión crítica en README:** Se verificó que la sección comparativa identifique con precisión las dependencias ocultas en tiempo de compilación y los criterios para elegir Inyección de Dependencias.
* **Inspección visual de UML e Infografía:** Se revisó la claridad tipográfica de `diagrama_clases.svg`, `diagrama_secuencia.svg` y `docs/infografia_patron.pdf`.
