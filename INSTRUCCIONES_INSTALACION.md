# 📱 Instrucciones de Instalación - GoldemTime

## 🚀 Pasos para Instalar y Configurar la Aplicación

### 1. Preparación del Entorno

#### Requisitos del Sistema
- **Android Studio**: Versión 2023.1.1 o superior
- **JDK**: Java 11 o superior
- **Android SDK**: API 24 (Android 7.0) o superior
- **Dispositivo**: Android 7.0+ o Emulador

#### Verificar Configuración
```bash
# Verificar versión de Java
java -version

# Verificar Android SDK
sdkmanager --list
```

### 2. Clonar y Configurar el Proyecto

#### Clonar el Repositorio
```bash
git clone [URL_DEL_REPOSITORIO]
cd MyApplication2
```

#### Abrir en Android Studio
1. Abre Android Studio
2. Selecciona "Open an existing project"
3. Navega a la carpeta del proyecto y selecciónala
4. Espera a que Android Studio sincronice las dependencias

#### Sincronizar Dependencias
- Android Studio debería sincronizar automáticamente
- Si no, ve a `File > Sync Project with Gradle Files`
- O haz clic en el botón "Sync Now" que aparece en la barra superior

### 3. Configuración del Dispositivo

#### Opción A: Dispositivo Físico
1. **Habilitar Opciones de Desarrollador**:
   - Ve a `Configuración > Acerca del teléfono`
   - Toca 7 veces en "Número de compilación"
   - Ve a `Configuración > Opciones de desarrollador`
   - Activa "Depuración USB"

2. **Conectar el Dispositivo**:
   - Conecta tu dispositivo Android via USB
   - Autoriza la depuración USB cuando aparezca el diálogo
   - Verifica que el dispositivo aparezca en Android Studio

#### Opción B: Emulador
1. **Crear AVD**:
   - Ve a `Tools > AVD Manager`
   - Haz clic en "Create Virtual Device"
   - Selecciona un dispositivo (ej: Pixel 4)
   - Descarga una imagen del sistema (API 24+)
   - Configura el AVD y haz clic en "Finish"

2. **Iniciar Emulador**:
   - Haz clic en el botón "Play" junto al AVD creado

### 4. Compilar y Ejecutar

#### Compilar la Aplicación
1. En Android Studio, haz clic en el botón "Run" (▶️)
2. O presiona `Shift + F10`
3. Selecciona tu dispositivo o emulador
4. Espera a que la aplicación se compile e instale

#### Verificar Instalación
- La aplicación debería aparecer en el launcher como "GoldemTime"
- Al abrirla, deberías ver la pantalla de inicio con la navegación inferior

### 5. Configuración de Permisos (CRÍTICO)

#### Permisos de Uso de Aplicaciones
**Este paso es esencial para que la app funcione correctamente:**

1. **Abrir Configuración del Sistema**:
   - Ve a `Configuración > Aplicaciones`
   - Busca "GoldemTime" y tócala

2. **Otorgar Permisos Especiales**:
   - Toca "Permisos especiales" o "Acceso especial"
   - Busca "Acceso de uso de aplicaciones" o "Usage access"
   - Toca en "GoldemTime"
   - Activa el permiso

3. **Verificar en la App**:
   - Regresa a GoldemTime
   - Ve a la pestaña "Estadísticas"
   - Deberías ver datos de uso (incluso si es 0)

#### Permisos de Notificaciones (Opcional)
1. Ve a `Configuración > Aplicaciones > GoldemTime > Notificaciones`
2. Activa las notificaciones para recibir recordatorios

### 6. Configuración Inicial de la App

#### Crear Perfil de Usuario
1. Abre GoldemTime
2. Ve a la pestaña "Perfil" (última pestaña)
3. Toca "Crear Perfil"
4. Completa tu información:
   - Nombre
   - Email
   - Edad (opcional)
   - Objetivos (opcional)
5. Toca "Guardar"

#### Configurar Bloqueo de TikTok
1. Ve a la pestaña "Bloqueo"
2. Activa el interruptor "Activar bloqueo"
3. Configura horarios para cada día:
   - Toca "Inicio" y "Fin" para cada día
   - Usa el selector de tiempo
   - Ejemplo: Lunes 09:00 - 17:00
4. Toca "Guardar Configuración"

#### Explorar Hábitos Saludables
1. Ve a la pestaña "Hábitos"
2. Selecciona un día de la semana
3. Ve las recomendaciones de hábitos saludables
4. Marca los hábitos como completados cuando los realices

### 7. Verificación del Funcionamiento

#### Probar Monitoreo de TikTok
1. Abre TikTok en tu dispositivo
2. Úsalo por unos segundos
3. Regresa a GoldemTime
4. Ve a "Estadísticas"
5. Deberías ver que se registró un acceso

#### Probar Bloqueo (Simulado)
1. Ve a la pestaña "Bloqueo"
2. Verifica que el estado muestre "TikTok Bloqueado" o "TikTok Disponible"
3. El estado cambia según el horario configurado

#### Probar Hábitos
1. Ve a la pestaña "Hábitos"
2. Selecciona el día actual
3. Marca algunos hábitos como completados
4. Ve el progreso en la pantalla de inicio

### 8. Solución de Problemas

#### La App No Detecta Uso de TikTok
**Causa**: Permisos de uso de aplicaciones no otorgados
**Solución**:
1. Ve a `Configuración > Aplicaciones > GoldemTime > Permisos especiales`
2. Activa "Acceso de uso de aplicaciones"
3. Reinicia la aplicación

#### La App Se Cierra Inesperadamente
**Causa**: Problemas de memoria o configuración
**Solución**:
1. Reinicia el dispositivo
2. Limpia la caché de la aplicación
3. Reinstala la aplicación

#### No Se Pueden Configurar Horarios
**Causa**: Problemas con la base de datos
**Solución**:
1. Ve a `Configuración > Aplicaciones > GoldemTime > Almacenamiento`
2. Toca "Limpiar datos"
3. Reinicia la aplicación y vuelve a configurar

#### El Bloqueo No Funciona
**Nota Importante**: El bloqueo real de aplicaciones requiere permisos de sistema que no están disponibles para apps normales. La implementación actual:
- ✅ Monitorea y registra el uso de TikTok
- ✅ Muestra el estado de bloqueo según horarios
- ❌ No puede bloquear físicamente TikTok

### 9. Configuración Avanzada

#### Para Desarrolladores
```bash
# Ver logs de la aplicación
adb logcat | grep "GoldemTime"

# Verificar servicios en ejecución
adb shell dumpsys activity services | grep "goldemtime"

# Limpiar datos de la aplicación
adb shell pm clear com.goldemtime.app
```

#### Configuración de Notificaciones
- Las notificaciones aparecen en la barra de estado
- Puedes personalizar los tipos de notificaciones en Configuración del sistema
- La app usa canales de notificación para organizar las alertas

### 10. Actualizaciones Futuras

#### Preparación para Supabase
- La estructura de datos está lista para sincronización
- Los repositorios pueden extenderse fácilmente
- La UI ya maneja estados de carga y error

#### Funcionalidades Planificadas
- Bloqueo real de aplicaciones (requiere permisos especiales)
- Sincronización en la nube
- Notificaciones inteligentes
- Estadísticas más detalladas

---

## ✅ Checklist de Instalación

- [ ] Android Studio instalado y configurado
- [ ] Proyecto clonado y sincronizado
- [ ] Dispositivo o emulador configurado
- [ ] Aplicación compilada e instalada
- [ ] Permisos de uso de aplicaciones otorgados
- [ ] Perfil de usuario creado
- [ ] Bloqueo de TikTok configurado
- [ ] Monitoreo de uso verificado
- [ ] Hábitos saludables explorados

---

## 🆘 Soporte

Si encuentras problemas:

1. **Revisa los logs**: `adb logcat | grep "GoldemTime"`
2. **Verifica permisos**: Asegúrate de que todos los permisos estén otorgados
3. **Reinicia la app**: Cierra y vuelve a abrir GoldemTime
4. **Reinicia el dispositivo**: A veces ayuda con problemas de permisos
5. **Reinstala la app**: Como último recurso

---

**¡Felicitaciones! 🎉 Has instalado exitosamente GoldemTime.**

*Tu compañero para una vida más saludable y equilibrada está listo para ayudarte.*
