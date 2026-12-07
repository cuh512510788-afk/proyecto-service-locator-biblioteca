# Sistema de Gestión de Biblioteca — Caso de Uso con Patrón Service Locator

## 1. Problema y Caso de Uso
En un sistema de gestión de biblioteca, distintos módulos operativos —como el **Módulo de Circulación y Préstamos** (`ModuloPrestamosBiblioteca`) y el **Módulo de Devoluciones y Multas** (`ModuloDevolucionesBiblioteca`)— necesitan despachar avisos a los lectores (por correo electrónico institucional, mensajería SMS o notificaciones *push*) sin acoplarse a las clases concretas de cada proveedor ni instanciarlas manualmente con `new`.

Además, el entorno de la biblioteca puede registrar o sustituir dinámicamente qué canal está disponible bajo una clave lógica (por ejemplo: `"NOTIF_CORREO"`, `"NOTIF_SMS"`, `"NOTIF_PUSH"`). Si un módulo solicita una clave que no ha sido registrada en el directorio central, el sistema debe responder con un **comportamiento explícito y controlado** mediante una excepción de dominio (`ServicioNoEncontradoException`), evitando fallos silenciosos o `NullPointerException`.

El caso de uso **Localizar y Despachar Canales de Notificación Bibliográfica** aplica el patrón **Service Locator** para registrar servicios concretos en un registro centralizado (`LocalizadorServiciosBiblioteca`) y recuperarlos por clave mediante la interfaz `ServicioNotificacion`.

---

## 2. Patrón Aplicado: Service Locator (Localizador de Servicios)
Se implementó el patrón **Service Locator** con los siguientes roles:
* **Interfaz de Servicio (`ServicioNotificacion`):** Contrato común que define las operaciones de cualquier canal (`obtenerClaveServicio()`, `enviarAviso(String destinatario, String asunto, String mensaje)`).
* **Servicios Concretos:**
  * `ServicioNotificacionCorreo`: Implementa el envío institucional por correo electrónico.
  * `ServicioNotificacionSms`: Implementa el envío de alertas breves por mensajería SMS.
  * `ServicioNotificacionPush`: Implementa alertas móviles en la aplicación institucional de la biblioteca.
* **Excepción de Control Explícito (`ServicioNoEncontradoException`):** Excepción verificada/de dominio lanzada cuando se consulta una clave inexistente en el registro, informando la clave solicitada y las claves válidas disponibles.
* **Localizador Central / Registro (`LocalizadorServiciosBiblioteca`):** Mantiene un registro centralizado seguro frente a concurrencia (`ConcurrentHashMap<String, ServicioNotificacion>`) con métodos para `registrarServicio(clave, servicio)`, `obtenerServicio(clave)` y `existeServicio(clave)`.
* **Consumidores / Clientes (`ModuloPrestamosBiblioteca`, `ModuloDevolucionesBiblioteca` y `Main`):** Solicitan el servicio al localizador usando una clave lógica y operan exclusivamente mediante la interfaz `ServicioNotificacion`.

---

## 3. Dependencias Ocultas y Cuándo Preferir Inyección de Dependencias (DI)

### ¿Qué dependencia queda oculta en Service Locator?
Cuando un consumidor como `ModuloPrestamosBiblioteca` recibe o consulta `LocalizadorServiciosBiblioteca` y solicita `localizador.obtenerServicio("NOTIF_CORREO")` dentro de sus métodos de negocio:
1. **Dependencia real oculta en la firma de la clase:** Al inspeccionar el constructor de `ModuloPrestamosBiblioteca(LocalizadorServiciosBiblioteca)`, no es visible de qué servicios concretos (`ServicioNotificacion`) depende realmente la clase; la dependencia está **escondida dentro de la implementación** de sus métodos.
2. **Acoplamiento con la infraestructura del localizador y las claves mágicas (`String`):** El consumidor queda acoplado a la clase `LocalizadorServiciosBiblioteca` y a cadenas de texto como `"NOTIF_CORREO"`. Si una clave cambia o no se registró previamente en el arranque, el error solo se descubre **en tiempo de ejecución** (`ServicioNoEncontradoException`) y no en tiempo de compilación.
3. **Mayor dificultad en pruebas unitarias aisladas:** Para probar `ModuloPrestamosBiblioteca`, es obligatorio inicializar y poblar previamente el registro global/central con los servicios esperados.

### ¿Cuándo preferir Inyección de Dependencias (Dependency Injection)?
Se debe preferir **Inyección de Dependencias (DI)** frente a **Service Locator** en los siguientes escenarios:
* **Cuando se busca transparencia total y bajo acoplamiento (regla general en aplicaciones empresariales):** En DI, las dependencias se declaran explícitamente en el constructor (por ejemplo, `public ModuloPrestamosBiblioteca(ServicioNotificacion servicio)`), haciendo evidente todo lo que la clase necesita desde su firma.
* **Detección de errores en tiempo de compilación:** Si falta una dependencia requerida, el compilador o el contenedor de DI lo detecta antes de ejecutar la lógica de negocio.
* **Pruebas unitarias directas sin estado global:** Con DI basta pasar un doble de prueba (*mock* o *stub*) directamente al constructor sin configurar ningún registro central compartido.
* **Cuándo sí tiene sentido Service Locator:** En sistemas *legacy* donde no es viable modificar las firmas de constructores existentes, en arquitecturas de *plugins* o módulos dinámicos donde la implementación se resuelve por clave en tiempo de ejecución, o cuando un punto de integración actúa como puente hacia un contenedor externo.

| Criterio | Service Locator | Inyección de Dependencias (DI) |
| :--- | :--- | :--- |
| **Visibilidad de dependencias** | Ocultas dentro del cuerpo de los métodos mediante claves. | Explícitas en los parámetros del constructor. |
| **Detección de faltantes** | En tiempo de ejecución (`ServicioNoEncontradoException`). | En tiempo de compilación / arranque del ensamblador. |
| **Acoplamiento con infraestructura** | El consumidor conoce al `LocalizadorServiciosBiblioteca`. | El consumidor es un POJO puro que solo conoce interfaces de dominio. |
| **Facilidad de pruebas unitarias** | Requiere preparar el registro central antes de probar. | Basta instanciar la clase pasando un *mock* al constructor. |

---

## 4. Estructura de Carpetas
```text
proyecto-service-locator-biblioteca/
├── README.md
├── .gitignore
├── src/
│   └── mx/com/cuh/biblioteca/
│       ├── Main.java
│       ├── servicios/
│       │   ├── ServicioNotificacion.java
│       │   ├── ServicioNotificacionCorreo.java
│       │   ├── ServicioNotificacionSms.java
│       │   └── ServicioNotificacionPush.java
│       ├── localizador/
│       │   ├── ServicioNoEncontradoException.java
│       │   └── LocalizadorServiciosBiblioteca.java
│       └── consumidores/
│           ├── ModuloPrestamosBiblioteca.java
│           └── ModuloDevolucionesBiblioteca.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.pdf
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## 5. Requisitos
* **Java Development Kit (JDK):** Versión 17 o superior.
* Terminal o consola de comandos (Windows PowerShell, CMD, Linux o macOS).

## 6. Instrucciones para Compilar y Ejecutar
Desde la carpeta raíz del repositorio (`proyecto-service-locator-biblioteca/`):

1. **Compilar el proyecto:**
   ```bash
   javac -encoding UTF-8 -d out src/mx/com/cuh/biblioteca/servicios/*.java src/mx/com/cuh/biblioteca/localizador/*.java src/mx/com/cuh/biblioteca/consumidores/*.java src/mx/com/cuh/biblioteca/Main.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java -cp out mx.com.cuh.biblioteca.Main
   ```
