# Sistema de Asistencia Escolar

Aplicación web para la gestión de cursos, registro de inasistencias, consulta familiar de solo lectura mediante enlace único (`?alumno=<id>`) y generación de informes en PDF.

## Probar en Modo Demo Local

No necesitás configurar Firebase ni crear `firebase-config.js`. Si el archivo no existe (o conserva los valores de ejemplo), la aplicación entra automáticamente en **Modo Demo Local** y guarda los datos de prueba en el `localStorage` del navegador.

Como la aplicación utiliza módulos ES (`<script type="module">`), serví la carpeta del proyecto con cualquier servidor HTTP local:

```bash
# Con Node.js
npx serve .

# O con Python
python -m http.server 8000
```

También podés usar la extensión **Live Server** de VS Code. Luego abrí la URL local en tu navegador (por ejemplo, `http://localhost:3000` o `http://localhost:8000`) y presioná **Entrar en Modo Demo Local**.

## Conectar con Firebase

1. **Preparar el proyecto en Firebase Console:**
   - Creá un proyecto en [Firebase Console](https://console.firebase.google.com/).
   - En **Authentication → Sign-in method**, habilitá **Correo electrónico/contraseña** y creá el usuario administrador en la pestaña **Users**.
   - En **Firestore Database**, creá la base de datos en modo de producción.
   - En **Configuración del proyecto → Tus apps**, registrá una app web (`</>`) para obtener el objeto `firebaseConfig`.

2. **Configurar las credenciales locales:**
   - Copiá `firebase-config.example.js` como `firebase-config.js`:
     ```bash
     cp firebase-config.example.js firebase-config.js
     ```
   - Completá `firebase-config.js` con tus credenciales reales de Firebase. Este archivo está listado en `.gitignore` para no exponer claves en el repositorio.

3. **Configurar el UID del administrador en `firestore.rules`:**
   - En **Firebase Console → Authentication → Users**, copiá el **User UID** de tu cuenta administradora.
   - Abrí `firestore.rules` y reemplazá `"REEMPLAZAR_CON_TU_ADMIN_UID"` por ese UID dentro de `isAdmin()`.

4. **Desplegar las reglas de seguridad:**
   - Abrí **Firebase Console → Firestore Database → Reglas**.
   - Pegá el contenido actualizado de `firestore.rules` y hacé clic en **Publicar** (o desplegalas con Firebase CLI usando `firebase deploy --only firestore:rules`).

## Seguridad

- `firebase-config.js` y los respaldos JSON (`asistencia_escuela_backup_*.json`, `*.backup.json`) están excluidos en `.gitignore` para evitar subir credenciales o datos reales por error.
- Las reglas en `firestore.rules` restringen toda escritura y listado únicamente al UID administrador, permitiendo solo lectura puntual (`get`) de `/config/global` y `/alumnos/{alumnoId}` para los enlaces familiares.
