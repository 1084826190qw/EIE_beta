# GoldemTime - Tu Compañero para una Vida Saludable

GoldemTime es una aplicación Android diseñada para ayudarte a controlar el uso de TikTok y desarrollar hábitos saludables en tu vida diaria.

## 🚀 Características Principales

### 📱 Bloqueo Inteligente de TikTok
- **Horarios Personalizables**: Configura días y horarios específicos para bloquear TikTok
- **Monitoreo en Tiempo Real**: La app detecta automáticamente cuando intentas acceder a TikTok
- **Estado Visual**: Ve claramente si TikTok está bloqueado o disponible en tiempo real

### 📊 Estadísticas de Uso
- **Contador de Accesos**: Registra cuántas veces abres TikTok cada día
- **Historial Detallado**: Ve tu actividad de los últimos días
- **Métricas Útiles**: Total de accesos, días con uso, último acceso

### 🌱 Hábitos Saludables Diarios
- **Recomendaciones Personalizadas**: Recibe sugerencias de actividades saludables para cada día de la semana
- **Categorías Diversas**: Ejercicio, bienestar y actividades recreativas
- **Seguimiento de Progreso**: Marca tus hábitos como completados y ve tu progreso

### 👤 Perfil de Usuario
- **Registro Local**: Crea tu perfil sin necesidad de internet
- **Estadísticas Personales**: Ve cuántos días has usado la app y hábitos completados
- **Preparado para Supabase**: Estructura lista para sincronización futura

## 🛠️ Instalación y Configuración

### Requisitos Previos
- Android 7.0 (API 24) o superior
- Permisos de "Acceso de uso de aplicaciones" (requerido para monitoreo)

### Pasos de Instalación

1. **Clona el repositorio**:
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd MyApplication2
   ```

2. **Abre el proyecto en Android Studio**

3. **Sincroniza las dependencias**:
   - Android Studio descargará automáticamente todas las dependencias necesarias

4. **Compila y ejecuta**:
   - Conecta tu dispositivo Android o usa un emulador
   - Haz clic en "Run" o presiona Shift+F10

### Configuración de Permisos

Después de instalar la app, necesitarás otorgar permisos especiales:

1. **Permisos de Uso de Aplicaciones**:
   - Ve a Configuración > Aplicaciones > GoldemTime
   - Busca "Permisos especiales" o "Acceso de uso de aplicaciones"
   - Activa el permiso para GoldemTime

2. **Permisos de Notificaciones** (opcional):
   - Permite que la app te notifique sobre el estado del bloqueo

## 📱 Cómo Usar la Aplicación

### 1. Crear tu Perfil
- Abre la app y ve a la pestaña "Perfil"
- Toca "Crear Perfil" y completa tu información
- Esto te permitirá personalizar tu experiencia

### 2. Configurar el Bloqueo de TikTok
- Ve a la pestaña "Bloqueo"
- Activa el bloqueo tocando el interruptor
- Configura horarios para cada día de la semana:
  - Toca "Inicio" y "Fin" para cada día
  - Selecciona las horas usando el selector
  - Toca "Guardar Configuración"

### 3. Monitorear tu Uso
- Ve a la pestaña "Estadísticas"
- Observa cuántas veces has accedido a TikTok
- Revisa tu historial de uso diario

### 4. Desarrollar Hábitos Saludables
- Ve a la pestaña "Hábitos"
- Selecciona un día de la semana
- Marca los hábitos como completados cuando los realices
- Ve tu progreso diario

### 5. Pantalla de Inicio
- La pestaña "Inicio" te da un resumen de todo
- Ve el estado actual del bloqueo de TikTok
- Accede rápidamente a las funciones principales

## 🔧 Arquitectura Técnica

### Tecnologías Utilizadas
- **Kotlin**: Lenguaje de programación principal
- **Jetpack Compose**: UI moderna y declarativa
- **Room**: Base de datos local
- **Hilt**: Inyección de dependencias
- **Navigation Compose**: Navegación entre pantallas
- **WorkManager**: Tareas en segundo plano
- **DataStore**: Almacenamiento de preferencias

### Estructura del Proyecto
```
app/src/main/java/com/goldemtime/app/
├── data/
│   ├── database/          # Configuración de Room
│   ├── entities/          # Entidades de la base de datos
│   ├── dao/              # Data Access Objects
│   └── repository/       # Repositorios
├── di/                   # Módulos de Hilt
├── navigation/           # Configuración de navegación
├── receiver/            # Broadcast Receivers
├── service/             # Servicios en segundo plano
├── ui/
│   ├── screens/         # Pantallas de la aplicación
│   ├── viewmodel/       # ViewModels
│   └── theme/           # Temas y estilos
└── MainActivity.kt      # Actividad principal
```

## 🚧 Limitaciones Actuales

### Bloqueo de Aplicaciones
- **Nota Importante**: El bloqueo real de aplicaciones requiere permisos de sistema que no están disponibles para apps normales
- La implementación actual monitorea y registra el uso, pero no puede bloquear físicamente TikTok
- Para un bloqueo real, se necesitaría:
  - Permisos de administrador de dispositivo
  - Servicios de accesibilidad
  - O una versión modificada del sistema

### Funcionalidades Futuras
- Integración con Supabase para sincronización en la nube
- Notificaciones push para recordatorios de hábitos
- Estadísticas más detalladas y gráficos
- Bloqueo real de aplicaciones (requiere permisos especiales)

## 🤝 Contribuir

Si quieres contribuir al proyecto:

1. Fork el repositorio
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -am 'Agrega nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 📞 Soporte

Si tienes problemas o preguntas:

1. Revisa la sección de configuración de permisos
2. Verifica que tu dispositivo sea compatible (Android 7.0+)
3. Abre un issue en el repositorio con detalles del problema

## 🎯 Roadmap

### Versión 1.1
- [ ] Mejoras en la UI/UX
- [ ] Más tipos de hábitos personalizables
- [ ] Exportar estadísticas

### Versión 1.2
- [ ] Integración con Supabase
- [ ] Sincronización entre dispositivos
- [ ] Notificaciones inteligentes

### Versión 2.0
- [ ] Bloqueo real de aplicaciones
- [ ] Múltiples aplicaciones bloqueables
- [ ] Modo familiar con controles parentales

---

**¡Gracias por usar GoldemTime! 🎉**

*Desarrollado con ❤️ para ayudarte a tener una vida más saludable y equilibrada.*
