PROTOTIPO 2 - PROGRAMACION ANDROID

INFORMACION DEL PROYECTO

Institucion: Santo Tomas
Asignatura: Programacion Android
Evaluacion: Prototipo 2 (15%)
Version Android: API 34 (Android 14)
Gradle: 8.x
Lenguaje: Java

---

EQUIPO DE DESARROLLO

- Integrante 1: [Nombre completo]
- Integrante 2: [Nombre completo]

---

DESCRIPCION DEL PROYECTO

Aplicacion Android que implementa intents explicitos e implicitos para mejorar la interaccion entre pantallas y componentes del sistema. El proyecto incluye funcionalidades de hardware, sensores, validaciones y navegacion entre activities.

---

FUNCIONALIDADES PRINCIPALES

INTENTS IMPLICITOS (5 implementados)

1. Abrir Sitio Web
   - Descripcion: Abre el navegador con la URL de Santo Tomas
   - Implementacion: Intent.ACTION_VIEW con https://www.santotomas.cl
   - Ubicacion: HomeActivity.java - boton btnAbrirWeb
   - Pasos para probar:
     1. Abrir la aplicacion
     2. Presionar boton "Abrir sitio web"
     3. Verifica que se abre el navegador con la URL

2. Enviar Correo Electronico
   - Descripcion: Abre cliente de correo con datos prellenados
   - Implementacion: Intent.ACTION_SENDTO con mailto:
   - Ubicacion: HomeActivity.java - boton btnEnviarCorreo
   - Pasos para probar:
     1. Presionar boton "Enviar correo"
     2. Seleccionar app de correo
     3. Verifica asunto y cuerpo prellenados

3. Compartir Texto
   - Descripcion: Comparte texto usando apps del sistema
   - Implementacion: Intent.ACTION_SEND con tipo text/plain
   - Ubicacion: HomeActivity.java - boton btnCompartir
   - Pasos para probar:
     1. Presionar boton "Compartir texto"
     2. Elegir app (WhatsApp, Telegram, etc.)
     3. Verifica que el texto se comparte correctamente

4. Llamar Telefono
   - Descripcion: Abre marcador telefonico con numero prellenado
   - Implementacion: Intent.ACTION_DIAL con tel:+56912345678
   - Ubicacion: HomeActivity.java - boton btnLlamar
   - Pasos para probar:
     1. Presionar boton "Llamar Telefono"
     2. Verifica que se abre el marcador con el numero

5. Grabar Audio
   - Descripcion: Abre app de grabacion de audio del sistema
   - Implementacion: MediaStore.Audio.Media.RECORD_SOUND_ACTION
   - Ubicacion: HomeActivity.java - boton btnGrabarAudio
   - Pasos para probar:
     1. Presionar boton "Grabar Audio"
     2. Verifica que se abre la app de grabacion

6. Tomar Fotografia (Bonus)
   - Descripcion: Captura foto y la guarda en galeria
   - Implementacion: MediaStore.ACTION_IMAGE_CAPTURE
   - Ubicacion: CamaraActivity.java
   - Permisos requeridos: CAMERA
   - Pasos para probar:
     1. Ir a "Abrir Camara"
     2. Presionar "Tomar foto"
     3. Capturar imagen
     4. Verifica preview en ImageView

7. Compartir Archivo (Bonus)
   - Descripcion: Selecciona y comparte cualquier archivo
   - Implementacion: Intent.ACTION_SEND con URI de archivo
   - Ubicacion: HomeActivity.java - boton btnCompartirArchivo
   - Pasos para probar:
     1. Presionar boton "Compartir Archivo"
     2. Seleccionar archivo del sistema
     3. Elegir app para compartir

---

INTENTS EXPLICITOS (11 implementados)

1. HomeActivity hacia PerfilActivity
   - Descripcion: Navega al perfil del usuario con datos
   - Datos enviados: email_usuario (String)
   - Respuesta esperada: nombre_editado (String)
   - Codigo clave:
     Intent i = new Intent(HomeActivity.this, PerfilActivity.class);
     i.putExtra("email_usuario", emailUsuario);
     editarPerfilLauncher.launch(i);

2. HomeActivity hacia CamaraActivity
   - Descripcion: Abre actividad para capturar fotos
   - Permisos: CAMERA

3. HomeActivity hacia UbicacionActivity
   - Descripcion: Obtiene ubicacion GPS del dispositivo
   - Permisos: ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION
   - API utilizada: Google Play Services Location

4. HomeActivity hacia BrilloActivity
   - Descripcion: Controla el brillo de la pantalla
   - Hardware: Sistema de brillo Android

5. HomeActivity hacia VibracionActivity
   - Descripcion: Controla patrones de vibracion
   - Permisos: VIBRATE
   - Patrones: Corta (200ms), Larga (1s), Patron personalizado

6. HomeActivity hacia VolumenActivity
   - Descripcion: Ajusta volumen del sistema
   - API: AudioManager

7. HomeActivity hacia BrujulaActivity
   - Descripcion: Brujula digital usando sensores
   - Sensores: TYPE_ACCELEROMETER, TYPE_MAGNETIC_FIELD
   - Caracteristicas:
     * Muestra direccion en grados
     * Indica punto cardinal (N, S, E, W, etc.)
     * Rotacion animada de imagen de brujula

8. HomeActivity hacia MovimientoActivity
   - Descripcion: Detector de movimiento y aceleracion
   - Sensor: TYPE_ACCELEROMETER
   - Caracteristicas:
     * Detecta ejes X, Y, Z
     * Calcula magnitud total
     * Contador de sacudidas

9. HomeActivity hacia BateriaActivity
   - Descripcion: Monitor completo de bateria
   - API: BatteryManager
   - Datos mostrados:
     * Porcentaje de bateria
     * Estado de carga (AC/USB/Inalambrica)
     * Temperatura en grados Celsius
     * Voltaje en V
     * Tecnologia (Li-ion, etc.)
     * Salud de la bateria

10. HomeActivity hacia TemperaturaActivity
    - Descripcion: Monitor de temperaturas del sistema
    - Caracteristicas:
      * Temperatura CPU (lectura de archivos del sistema)
      * Temperatura de bateria
      * Temperatura ambiente (si sensor disponible)
      * Estados: NORMAL, TEMPLADA, CALIENTE

11. LoginActivity hacia HomeActivity
    - Descripcion: Login con validaciones y paso de datos
    - Validaciones implementadas:
      * Email valido (patron regex)
      * Contrasena minimo 6 caracteres
      * Credenciales: estudiante@st.cl / 123456

---

VALIDACIONES IMPLEMENTADAS

LoginActivity
- Validacion de email vacio
- Validacion de formato de email (Patterns.EMAIL_ADDRESS)
- Validacion de contrasena vacia
- Validacion de longitud minima (6 caracteres)
- Validacion de credenciales

PerfilActivity
- Validacion de nombre vacio
- Validacion de longitud minima (3 caracteres)

Permisos y Hardware
- Verificacion de permisos en runtime
- Validacion de disponibilidad de sensores
- Validacion de hardware de camara/flash
- Manejo de errores de GPS/ubicacion

---

CAPTURAS DE PANTALLA

Pantalla de Login
Archivo: screenshots/login.png
Descripcion: Validacion de credenciales y diseno Material

Pantalla Principal (Home)
Archivo: screenshots/home.png
Descripcion: Menu principal con todos los intents implementados

Monitor de Bateria
Archivo: screenshots/bateria.png
Descripcion: Informacion completa de bateria en tiempo real

Brujula Digital
Archivo: screenshots/brujula.png
Descripcion: Brujula funcional con animacion y deteccion cardinal

Detector de Movimiento
Archivo: screenshots/movimiento.png
Descripcion: Acelerometro con visualizacion de ejes X, Y, Z

Monitor de Temperatura
Archivo: screenshots/temperatura.png
Descripcion: Temperaturas de CPU, bateria y ambiente

---

CARACTERISTICAS DE DISENO

- Material Design 3 con componentes modernos
- Paleta de colores personalizada (brand_primary, text_main, app_bg)
- Diseno responsivo con ConstraintLayout y LinearLayout
- Toolbar personalizado en cada Activity
- Cards elevadas con sombras
- Animaciones en brujula y transiciones
- Emojis integrados en toda la UI

---

CONFIGURACION Y PERMISOS

AndroidManifest.xml - Permisos implementados:
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.VIBRATE" />
<uses-permission android:name="android.permission.RECORD_AUDIO" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

Features opcionales:
<uses-feature android:name="android.hardware.camera.flash" android:required="false" />

build.gradle (app) - Dependencias:
implementation 'com.google.android.material:material:1.11.0'
implementation 'com.google.android.gms:play-services-location:21.0.1'
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

---

ESTRUCTURA DEL PROYECTO

app/
├── src/
│   └── main/
│       ├── java/com/devst/app/
│       │   ├── LoginActivity.java
│       │   ├── HomeActivity.java
│       │   ├── PerfilActivity.java
│       │   ├── CamaraActivity.java
│       │   ├── UbicacionActivity.java
│       │   ├── BrilloActivity.java
│       │   ├── VibracionActivity.java
│       │   ├── VolumenActivity.java
│       │   ├── BrujulaActivity.java (NUEVO)
│       │   ├── MovimientoActivity.java (NUEVO)
│       │   ├── BateriaActivity.java (NUEVO)
│       │   └── TemperaturaActivity.java (NUEVO)
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_login.xml
│       │   │   ├── activity_home.xml
│       │   │   ├── activity_bateria.xml (NUEVO)
│       │   │   ├── activity_brujula.xml (NUEVO)
│       │   │   ├── activity_movimiento.xml (NUEVO)
│       │   │   └── activity_temperatura.xml (NUEVO)
│       │   ├── drawable/
│       │   │   └── ic_compass.xml (NUEVO)
│       │   ├── values/
│       │   │   ├── colors.xml
│       │   │   ├── strings.xml
│       │   │   └── themes.xml
│       │   └── xml/
│       │       └── ruta_archivo.xml
│       └── AndroidManifest.xml
└── build.gradle

---

INSTALACION Y COMPILACION

Requisitos:
- Android Studio Hedgehog 2023.1.1 o superior
- JDK 17
- Android SDK API 34
- Gradle 8.x

Pasos para compilar:

1. Clonar el repositorio:
   git clone [URL_DEL_REPOSITORIO]
   cd [NOMBRE_DEL_PROYECTO]

2. Abrir en Android Studio:
   File -> Open -> Seleccionar carpeta del proyecto

3. Sincronizar Gradle:
   Android Studio sincronizara automaticamente
   O manualmente: File -> Sync Project with Gradle Files

4. Compilar APK Debug:
   ./gradlew assembleDebug

5. Ubicacion del APK:
   app/build/outputs/apk/debug/app-debug.apk

Instalar en dispositivo:
adb install app/build/outputs/apk/debug/app-debug.apk

O usar el boton Run en Android Studio

---

PRUEBAS REALIZADAS

Dispositivos de Prueba:
- Emulador Pixel 6 API 34
- Dispositivo fisico [Marca/Modelo]
- Android 14 (API 34)

Casos de Prueba:
- Login con credenciales validas/invalidas
- Navegacion entre todas las activities
- Funcionamiento de intents implicitos
- Permisos en runtime (camara, ubicacion)
- Sensores (brujula, acelerometro)
- BroadcastReceiver de bateria
- Control de hardware (vibracion, volumen, brillo)
- Linterna on/off
- Captura y preview de fotos

---

PROBLEMAS CONOCIDOS Y SOLUCIONES

Temperatura CPU:
- Problema: No todos los dispositivos exponen archivos de temperatura
- Solucion: Implementamos multiples rutas de lectura y validacion

Sensor de Temperatura Ambiente:
- Problema: Pocos dispositivos tienen este sensor
- Solucion: Validamos disponibilidad y mostramos mensaje apropiado

Brujula en Emulador:
- Problema: Emulador no simula sensores magneticos correctamente
- Solucion: Probar en dispositivo fisico real

---

LECCIONES APRENDIDAS

Retos Superados:
1. Integracion de sensores multiples para brujula (acelerometro + magnetometro)
2. Lectura de archivos del sistema para temperatura CPU
3. Manejo de BroadcastReceiver para bateria en tiempo real
4. Gestion de permisos en runtime con ActivityResultLauncher
5. Animaciones complejas en brujula con RotateAnimation

Mejoras Implementadas:
- Validaciones exhaustivas en todos los formularios
- Manejo de errores con try-catch y mensajes claros
- UI/UX mejorada con Material Design 3
- Codigo modular y reutilizable
- Comentarios en espanol para mejor comprension

Proximas Mejoras:
- Implementar base de datos SQLite para persistencia
- Agregar mas animaciones y transiciones
- Modo oscuro (Dark Theme)
- Internacionalizacion (i18n)

---

REFERENCIAS Y RECURSOS

- Documentacion oficial de Android: https://developer.android.com
- Material Design 3: https://m3.material.io/
- Android Intents Guide: https://developer.android.com/guide/components/intents-filters
- Android Sensors Overview: https://developer.android.com/guide/topics/sensors/sensors_overview
- Battery Manager API: https://developer.android.com/reference/android/os/BatteryManager

---

LICENCIA

Este proyecto es desarrollado con fines educativos para la asignatura de Programacion Android de Santo Tomas.

---

CONTACTO

Equipo de Desarrollo:
- [Nombre 1] - [email@ejemplo.com]
- [Nombre 2] - [email@ejemplo.com]

Docente: [Nombre del Profesor]
Fecha de Entrega: Jueves 16 de Octubre de 2025

---

Gracias por revisar nuestro proyecto

Hecho por [Nombres del Equipo]
