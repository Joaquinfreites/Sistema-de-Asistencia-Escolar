# Guía de Puesta en Marcha: Sistema de Asistencia Escolar

Esta guía está redactada especialmente para **no programadores**. Siguiendo estos pasos sencillos podrás poner en funcionamiento tu propia aplicación web de control de asistencia, alojarla gratis en internet y garantizar la privacidad absoluta de los alumnos de tu colegio.

---

## 1. Elección Tecnológica: ¿Por qué Firebase en lugar de Supabase?

Para un usuario que no es desarrollador y busca una solución que funcione sin complicaciones técnicas:

1. **Sin comandos ni instalaciones complejas:** Firebase permite que la aplicación funcione directamente en un único archivo web (`index.html`) que se abre en cualquier navegador de celular o computadora. No necesitás instalar Node.js, Git, bases de datos locales ni consolas de comandos.
2. **Sin código SQL:** En Supabase es obligatorio escribir tablas relacionales, llaves foráneas y políticas complejas en lenguaje SQL Postgres. En Firebase (Cloud Firestore) la base de datos es NoSQL y se crea automáticamente a medida que usás la aplicación.
3. **Seguridad simple y garantizada para menores:** Firestore tiene una separación nativa entre `get` (consultar un único alumno con su código exacto) y `list` (pedir la lista de todos los alumnos). Esto permite impedir que cualquier padre pueda espiar a otros estudiantes con una sola regla clara.
4. **Costo $0 real (Plan Spark Gratuito de Google):** Ofrece 50.000 lecturas y 20.000 escrituras diarias de por vida sin pedir tarjeta de crédito. Para un colegio o curso, este límite es prácticamente imposible de agotar.

---

## 2. Paso a Paso: Configurar Firebase (10 minutos)

### Paso 2.1: Crear el proyecto
1. Ingresá en [Firebase Console](https://console.firebase.google.com/) con tu cuenta de Google.
2. Hacé clic en **"Agregar proyecto"** (o "Crear un proyecto").
3. Escribí un nombre (por ejemplo: `asistencia-colegio`) y hacé clic en **Continuar**.
4. Podés desactivar Google Analytics (no es necesario para esta app) y hacé clic en **Crear proyecto**. Esperá unos segundos y presioná **Continuar**.

---

### Paso 2.2: Crear el usuario Administrador (Login)
1. En el menú lateral izquierdo de Firebase, hacé clic en **Compilación** (Build) y luego en **Authentication**.
2. Hacé clic en el botón **Comenzar** (Get started).
3. En la pestaña **Método de acceso** (Sign-in method), seleccioná **Correo electrónico/contraseña**.
4. Activá la primera casilla (**Habilitar**) y hacé clic en **Guardar**.
5. Ahora andá a la pestaña **Users** (Usuarios) arriba a la izquierda.
6. Hacé clic en **Agregar usuario** (Add user).
7. Ingresá tu correo electrónico escolar y una contraseña segura (esta será tu clave para iniciar sesión como administrador). Hacé clic en **Agregar usuario**.

---

### Paso 2.3: Crear la Base de Datos (Cloud Firestore)
1. En el menú lateral izquierdo, hacé clic en **Firestore Database** (debajo de Compilación).
2. Hacé clic en **Crear base de datos**.
3. Elegí la ubicación del servidor: seleccioná `southamerica-east1` (São Paulo) o `us-central1` (EE.UU.). Hacé clic en **Siguiente**.
4. Seleccioná **Iniciar en modo de producción** y hacé clic en **Habilitar**.

---

### Paso 2.4: Pegar las Reglas de Seguridad (Privacidad de Alumnos)
1. Dentro de Firestore Database, hacé clic en la pestaña superior **Reglas** (Rules).
2. Borrá todo el contenido que aparece en el editor y pegá exactamente el siguiente texto:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {

    // 1. Configuración global (Ciclo lectivo y feriados):
    // Las familias pueden leer las fechas de inicio, cierre y feriados para ver el calendario.
    // Solo el administrador autenticado puede modificar las fechas.
    match /config/{docId} {
      allow read: if true;
      allow write: if request.auth != null;
    }

    // 2. Carpetas de cursos (1° A, 3° B, etc.):
    // Solo el administrador escolar autenticado puede ver, crear, editar o eliminar cursos.
    match /cursos/{cursoId} {
      allow read, write: if request.auth != null;
    }

    // 3. Alumnos y registros de asistencia:
    // - allow get: Un padre puede consultar ÚNICAMENTE el documento de SU alumno
    //   si conoce el identificador único del enlace.
    // - allow list: TERMINANTEMENTE PROHIBIDO para lectores sin cuenta.
    //   Nadie en internet puede pedir la lista de todos los alumnos ni hacer búsquedas generales.
    // - allow write: Solo el administrador autenticado puede marcar faltas o editar datos.
    match /alumnos/{alumnoId} {
      allow get: if true;
      allow list: if request.auth != null;
      allow write: if request.auth != null;
    }

    // Bloqueo total preventivo para cualquier otra colección
    match /{document=**} {
      allow read, write: if false;
    }
  }
}
```

3. Hacé clic en el botón azul **Publicar** (Publish).

---

### Paso 2.5: Obtener las claves de conexión web
1. En el panel de Firebase, hacé clic en el ícono de engranaje ⚙️ (arriba a la izquierda, junto a "Descripción general del proyecto") y seleccioná **Configuración del proyecto**.
2. En la pestaña **General**, bajá hasta la sección **Tus apps**.
3. Hacé clic en el ícono web **`</>`**.
4. Escribí un apodo para la aplicación (por ejemplo: `web-asistencia`) y hacé clic en **Registrar app**. (No hace falta marcar Firebase Hosting por ahora).
5. Firebase te mostrará un bloque de código con tu configuración (`const firebaseConfig = { ... }`).
6. Copiá ese bloque con tus credenciales:
   - `apiKey`
   - `authDomain`
   - `projectId`
   - `storageBucket`
   - `messagingSenderId`
   - `appId`

---

## 3. Conectar tu archivo `index.html`

1. Abrí el archivo `index.html` que creamos con cualquier editor de texto (Bloc de Notas, VS Code, Notepad++, etc.).
2. Buscá alrededor de la **línea 1397** (o presioná `Ctrl + F` y buscá la palabra `firebaseConfig`) el siguiente fragmento:

```javascript
    export const firebaseConfig = {
      apiKey: "TU_API_KEY_DE_FIREBASE",
      authDomain: "TU_PROYECTO.firebaseapp.com",
      projectId: "TU_PROYECTO_ID",
      storageBucket: "TU_PROYECTO.appspot.com",
      messagingSenderId: "1234567890",
      appId: "1:1234567890:web:abcdef123456"
    };
```

3. Reemplazá esos valores entre comillas con las claves reales que te dio Firebase en el Paso 2.5.
4. Guardá el archivo (`Ctrl + G` o Archivo -> Guardar).

---

## 4. Publicar la Web en Internet Gratis (Sin Programar)

La opción más rápida y recomendada para no programadores es **Netlify Drop**:

1. Ingresá a [app.netlify.com/drop](https://app.netlify.com/drop) (podés crear una cuenta gratuita con tu correo de Google en 1 minuto).
2. Verás un círculo que dice *"Drag and drop your site output folder here"*.
3. Tomá la carpeta `control-asistencia` donde está tu archivo `index.html` y arrastrala con el mouse adentro del círculo.
4. En 10 segundos, Netlify publicará tu página y te dará un enlace seguro (HTTPS) como:
   `https://nombre-aleatorio.netlify.app`
5. En **Site configuration** -> **Change site name**, podés cambiar el nombre por uno propio de tu colegio, por ejemplo:
   `https://asistencia-colegio-san-martin.netlify.app`

*(Alternativas: también podés usar GitHub Pages o Vercel simplemente subiendo el archivo `index.html`).*

---

## 5. Buenas Prácticas para Datos de Menores (Ley 25.326 Argentina)

Para cumplir con la legislación argentina de protección de datos de menores y mantener la máxima privacidad:

1. **Principio de minimización de datos:**
   - Al agregar alumnos, ingresá únicamente el **Nombre de pila y la inicial del apellido** (por ejemplo: `Santiago M.`, `Camila R.`, `Lucas B.`).
   - Si en el curso hay dos alumnos con el mismo nombre e inicial, usá la segunda letra del apellido (ej. `Santiago Mo.` y `Santiago Ma.`).
2. **Qué NO cargar nunca en el sistema:**
   - **No ingresar número de DNI.**
   - **No ingresar teléfonos de contacto ni domicilios.**
   - **No ingresar correos personales de los alumnos.**
   - **No ingresar diagnósticos médicos ni motivos privados de salud.**
3. **Enlaces con identificadores criptográficos:**
   - La aplicación genera para cada alumno una clave de 28 caracteres aleatorios mediante el generador criptográfico del navegador (`crypto.getRandomValues()`).
   - La probabilidad de que alguien adivine una de estas direcciones es de 1 en miles de billones de intentos.

---

## 6. Cómo Probar que un Padre NO Puede Ver a Otros Alumnos

Para tener absoluta tranquilidad de que la privacidad es inviolable:

### Prueba A: Consulta sin cuenta (Enlace normal de padre)
1. Como administrador, entrá a un alumno (ej. "Santiago M.") y hacé clic en **🔗 Compartir Enlace Familiar**.
2. Copiá el enlace.
3. Abrí una **Ventana de incógnito** en tu navegador (o usá el celular de otra persona).
4. Pegá el enlace. Verás la ficha de Santiago M.
5. Verificá que:
   - No aparece la barra de pinceles.
   - Si hacés clic en los días del calendario, no se modifican ni se marcan.
   - No existe ningún botón para volver a ver la lista de cursos ni los otros alumnos.

### Prueba B: Intento de adivinar o modificar el enlace
1. En la barra de direcciones de la ventana de incógnito, cambiá las últimas 3 letras del código del alumno en el enlace (por ejemplo, si terminaba en `xyz`, cambialo a `abc`) y dale Enter.
2. Verás que la aplicación responde: *"El enlace ingresado no es válido o ha caducado"*. Nadie puede explorar alumnos cambiando números consecutivos porque no son correlativos (1, 2, 3...) sino claves criptográficas largas.

### Prueba C: Prueba técnica de bloqueo total en consola (F12)
1. En la ventana de incógnito donde estás viendo al alumno, presioná la tecla `F12` en tu teclado y hacé clic en la pestaña **Console** (Consola).
2. Si alguien intentara ejecutar código para pedir la lista de todos los alumnos, Firestore rechaza la solicitud de inmediato arrojando el error de seguridad oficial de Google:
   `FirebaseError: Missing or insufficient permissions`.
3. Esto demuestra que la regla `allow list: if request.auth != null;` bloquea el acceso en los servidores de Google antes de entregar cualquier dato.

### Prueba D: Regeneración de enlace (por si un padre comparte el link con quien no debe)
1. Si un enlace se filtró o querés renovarlo, abrí la ficha del alumno como administrador y hacé clic en **🔄 Regenerar Enlace**.
2. Confirmá la acción.
3. El sistema creará un enlace totalmente nuevo. Si alguien intenta abrir el enlace viejo, recibirá un error y ya no podrá ver nada.

---

## 7. Copias de Seguridad (Backups) y Restauración

Tenés dos formas de respaldar tu información:

### Método 1: Respaldo en 1 Clic desde la Aplicación (El más fácil)
1. Entrá con tu usuario administrador.
2. En la barra superior, hacé clic en **💾 Respaldo**.
3. Hacé clic en **Exportar Copia de Seguridad (JSON)**.
4. Tu navegador descargará automáticamente un archivo con la fecha de hoy, por ejemplo:
   `asistencia_escuela_backup_2026-10-13.json`.
5. Guardá ese archivo en tu Google Drive o pendrive. Contiene todos los cursos, todos los alumnos, todo el historial de faltas y la configuración de feriados.
6. **Para restaurar:** Si alguna vez cambiás de cuenta o necesitás recuperar datos, hacés clic en **Seleccionar Archivo y Restaurar**, elegís el archivo y en un segundo se recupera todo.

### Método 2: Respaldo automático en la nube de Google
Cloud Firestore almacena tus datos con triple redundancia en los centros de datos de Google. Incluso si tu computadora se rompe o se apaga, tus datos siguen seguros en tu proyecto de Firebase.

---

## 8. Lista de Verificación (Checklist) Antes de Usar con Alumnos Reales

Marcá cada punto para asegurarte de que todo está listo:

- [ ] **Ciclo lectivo configurado:** Entraste al botón ⚙️ y definiste la fecha exacta de inicio y fin de clases de tu provincia/institución.
- [ ] **Feriados institucionales agregados:** Cargaste los feriados nacionales y asuetos de tu calendario escolar.
- [ ] **Carpetas creadas:** Creaste las carpetas de tus cursos (ej. "1° A", "3° B").
- [ ] **Alumnos cargados con alias o iniciales:** Cargaste los alumnos respetando la privacidad (sin DNI ni teléfonos).
- [ ] **Prueba de pinceles:** Marcaste una falta completa (1 - rojo), media falta (½ - naranja), cuarto de falta (¼ - amarillo), justificada (verde) y feriado (índigo). Verificaste que los conteos semanales y acumulados sumen con exactitud.
- [ ] **Prueba de enlace familiar:** Abriste un enlace en modo incógnito o en tu celular y confirmaste que solo se ve la información de ese alumno en modo solo lectura.
- [ ] **Primera copia de seguridad descargada:** Descargaste tu primer archivo `.json` de respaldo mediante el botón **💾 Respaldo**.
