HydroTrack - App de Hidratacion Diaria

Aplicacion movil nativa para Android desarrollada en Kotlin y Jetpack Compose, disenada para ayudar a los usuarios a registrar, monitorear y alcanzar su meta diaria de consumo de agua de forma sencilla e intuitiva.


Tabla de Contenidos

1. Caracteristicas Principales
2. Capturas de Pantalla
3. Tecnologias y Arquitectura
4. Estructura del Proyecto
5. Requisitos Previos
6. Instalacion y Ejecucion
7. Roadmap (Proximas Mejoras)
8. Contribucion
9. Licencia

Caracteristicas Principales

• Registro rapido de vasos o mililitros: Anade o resta vasos de agua tomados con un solo toque.
• Meta diaria personalizable: Configura el objetivo diario de hidratacion (por ejemplo, 8 vasos o 2,000 ml).
• Indicador visual de progreso: Barra o anillo de progreso dinamico que se actualiza en tiempo real al registrar cada ingesta.
• Reinicio diario: Opcion para restablecer el contador al iniciar un nuevo dia.
• Interfaz moderna (Material Design 3): Diseno limpio, adaptable a tema claro y oscuro (Dark Mode).

Capturas de Pantalla

Nota: Reemplaza estos espacios con capturas reales de tu emulador o dispositivo fisico.

Pantalla Principal	Meta Alcanzada	Modo Oscuro		

Capturas de PantallaExportar a Hojas de cálculo

Tecnologias y Arquitectura

Este proyecto esta construido siguiendo las practicas recomendadas de desarrollo moderno en Android:
• Lenguaje: Kotlin
• Interfaz de Usuario (UI): Jetpack Compose
• Sistema de Diseno: Material Design 3 (MaterialTheme, Card, Button, Scaffold, IconButton)
• Gestion de Estado: Manejo reactivo mediante remember, mutableIntStateOf / StateFlow y State Hoisting (elevacion de estado).
• Arquitectura: Unidirectional Data Flow (UDF) / MVVM (ajusta segun la arquitectura exacta de tu codigo: MVVM, MVI o MVP).

Estructura del Proyecto

text
app/src/main/java/com/tuusuario/hidratacion/
|-- model/                  # Modelos de datos y estado de la UI
|   `-- HidratacionState.kt
|-- ui/

|   |-- components/         # Componentes reutilizables (Tarjetas, Botones, Indicadores)
|   |-- screens/            # Pantallas principales (PantallaHidratacion.kt)
|   `-- theme/              # Paleta de colores, tipografia y formas (Material 3)
`-- MainActivity.kt         # Punto de entrada de la aplicacion
Usa el código con precaución.

Requisitos Previos

Antes de clonar y ejecutar el proyecto, asegurate de contar con:
• Android Studio: Version Ladybug (2024.2.1) o superior.
• JDK: Java Development Kit 17.
• SDK de Android: Minimo API 24 (Android 7.0) / Compilacion API 35.
• Git: Instalado y configurado en tu equipo.

Instalacion y Ejecucion

1. Clona este repositorio en tu maquina local:bash
git clone https://github.com/tu-usuario/nombre-del-repositorio.git
Usa el código con precaución.
2. Abre el proyecto en Android Studio:
	• Selecciona File > Open y busca la carpeta del proyecto clonado.
3. Sincroniza Gradle:
	• Espera a que Android Studio descargue las dependencias necesarias automaticamente.
4. Ejecuta la aplicacion:
	• Conecta un dispositivo Android fisico (con Depuracion USB activada) o inicia un emulador (AVD).
	• Presiona el boton Run (Shift + F10).

Roadmap (Proximas Mejoras)

• [ ] Persistencia de datos local con Room o DataStore para guardar el historial.
• [ ] Notificaciones y recordatorios programables con WorkManager.
• [ ] Graficas semanales y mensuales de consumo de agua.
• [ ] Widget para la pantalla de inicio de Android.

Contribucion

Las contribuciones son bienvenidas. Si deseas mejorar este proyecto:
1. Haz un Fork del repositorio.
2. Crea una rama para tu funcionalidad (git checkout -b feature/nueva-funcionalidad).
3. Realiza tus cambios y haz commit (git commit -m "Agrega nueva funcionalidad").
4. Sube los cambios a tu rama (git push origin feature/nueva-funcionalidad).
5. Abre un Pull Request.

Licencia

Este proyecto esta bajo la Licencia MIT. Consulta el archivo LICENSE para mas detalles.
Desarrollado en Kotlin y Jetpack Compose.
