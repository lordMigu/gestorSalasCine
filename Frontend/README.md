# Frontend - Sistema de Gestión de Cines Viamatica

Aplicación web desarrollada con Angular 17 para la gestión de películas, salas de cine y asignaciones. Interfaz moderna con diseño responsivo sin dependencias de frameworks CSS externos.

## 📋 Requisitos Previos

- **Node.js**: Versión 18.x o superior
- **npm**: Versión 9.x o superior (incluido con Node.js)
- **Angular CLI**: Se instalará automáticamente como dependencia del proyecto

## 🚀 Instalación

1. Navegar al directorio del proyecto:
```bash
cd Frontend/viamatica-front
```

2. Instalar dependencias:
```bash
npm install
```

## ▶️ Cómo Levantar el Proyecto

### Modo Desarrollo

Para iniciar el servidor de desarrollo:

```bash
npm start
```

O alternativamente:

```bash
ng serve
```

La aplicación estará disponible en: **http://localhost:4200**

El servidor de desarrollo incluye:
- Recarga automática al detectar cambios en los archivos
- Source maps para debugging
- Hot module replacement

### Modo Producción

Para compilar la aplicación para producción:

```bash
npm run build
```

Los archivos compilados se generarán en la carpeta `dist/viamatica-front/`.

## 🗂️ Estructura del Proyecto

```
viamatica-front/
├── src/
│   ├── app/
│   │   ├── auth/                    # Módulo de autenticación
│   │   │   ├── guards/              # Guards de autenticación
│   │   │   │   ├── auth.guard.ts    # Protege rutas que requieren autenticación
│   │   │   │   └── guest.guard.ts   # Redirige al dashboard si ya está autenticado
│   │   │   └── login/               # Componente de login
│   │   ├── dashboard/               # Módulo del dashboard principal
│   │   ├── maintenance/             # Módulo de mantenimiento
│   │   │   ├── peliculas/           # Gestión de películas
│   │   │   ├── salas/               # Gestión de salas
│   │   │   └── asignaciones/        # Asignación de películas a salas
│   │   ├── services/                # Servicios HTTP
│   │   │   ├── pelicula.service.ts
│   │   │   ├── sala.service.ts
│   │   │   └── asignacion.service.ts
│   │   ├── shared/                  # Componentes compartidos
│   │   │   ├── navbar/              # Barra de navegación
│   │   │   └── footer/               # Pie de página
│   │   └── app-routing.module.ts    # Configuración de rutas principal
│   ├── assets/                      # Recursos estáticos
│   ├── styles.css                   # Estilos globales (CSS moderno)
│   └── index.html                   # HTML principal
├── angular.json                     # Configuración de Angular
└── package.json                     # Dependencias del proyecto
```

## 🛣️ Rutas Disponibles

### Rutas Públicas

| Ruta | Descripción | Guard |
|------|-------------|-------|
| `/` | Redirige a `/auth/login` o `/dashboard` según autenticación | - |
| `/auth/login` | Página de inicio de sesión | `GuestGuard` |

### Rutas Protegidas (Requieren Autenticación)

| Ruta | Descripción | Guard |
|------|-------------|-------|
| `/dashboard` | Panel de control con indicadores | `AuthGuard` |
| `/mantenimiento/peliculas` | Gestión de películas (CRUD) | `AuthGuard` |
| `/mantenimiento/salas` | Gestión de salas de cine (CRUD) | `AuthGuard` |
| `/mantenimiento/asignaciones` | Asignar películas a salas | `AuthGuard` |

### Comportamiento de Redirección

- **Usuario no autenticado** intenta acceder a ruta protegida → Redirige a `/auth/login`
- **Usuario autenticado** intenta acceder a `/auth/login` → Redirige a `/dashboard`
- **Ruta no encontrada** (`**`) → Redirige a `/auth/login`

## 🔐 Sistema de Autenticación

### Credenciales por Defecto

- **Usuario**: `admin`
- **Contraseña**: `1234`

### Funcionamiento

1. El sistema utiliza `localStorage` para almacenar el token de autenticación
2. Al iniciar sesión, se guarda el token en `localStorage` con la clave `'token'`
3. Los guards verifican la existencia del token para permitir o denegar el acceso
4. Al cerrar sesión, se elimina el token del `localStorage`

### Guards Implementados

- **AuthGuard**: Protege rutas que requieren autenticación. Si no hay token, redirige al login.
- **GuestGuard**: Previene que usuarios autenticados accedan al login. Si hay token, redirige al dashboard.

## 🎯 Funcionalidades

### 1. Dashboard (`/dashboard`)

Panel de control que muestra:
- **Total de Salas**: Contador de todas las salas registradas
- **Salas Disponibles**: Contador de salas con estado 'ABIERTO'
- **Total de Películas**: Contador de todas las películas activas

Los datos se cargan automáticamente al acceder al dashboard.

### 2. Gestión de Películas (`/mantenimiento/peliculas`)

Operaciones CRUD completas:
- **Listar**: Visualización de todas las películas en una tabla
- **Crear**: Formulario modal para agregar nuevas películas
  - Campos: Nombre, Duración (en minutos)
- **Editar**: Modificación de películas existentes
- **Eliminar**: Eliminación con confirmación

### 3. Gestión de Salas (`/mantenimiento/salas`)

Operaciones CRUD completas:
- **Listar**: Visualización de todas las salas con su estado
- **Crear**: Formulario modal para agregar nuevas salas
  - Campos: Nombre, Estado (ABIERTO/CERRADO)
- **Editar**: Modificación de salas existentes
- **Eliminar**: Eliminación con confirmación

### 4. Asignaciones (`/mantenimiento/asignaciones`)

Asignación de películas a salas de cine:
- **Selección de Sala**: Dropdown con todas las salas disponibles
- **Selección de Película**: Dropdown con todas las películas disponibles
- **Fechas**: Selección de fecha de inicio y fecha fin
- **Validación**: Verifica que la fecha de inicio sea menor a la fecha fin

## 🔧 Configuración del Backend

Los servicios están configurados para conectarse al backend Spring Boot en:

- **URL Base**: `http://localhost:8080`
- **Endpoints**:
  - Películas: `http://localhost:8080/peliculas`
  - Salas: `http://localhost:8080/salas`
  - Asignaciones: `http://localhost:8080/peliculas/asignar`

### Cambiar la URL del Backend

Si el backend está en un puerto diferente o en otro servidor, edita los archivos de servicio:

- `src/app/services/pelicula.service.ts`
- `src/app/services/sala.service.ts`
- `src/app/services/asignacion.service.ts`

Y modifica la propiedad `apiUrl` en cada servicio.

## 🎨 Diseño y Estilos

El proyecto utiliza **CSS moderno** sin dependencias de frameworks externos:

- **Variables CSS** para colores y estilos consistentes
- **Flexbox y Grid** para layouts responsivos
- **Componentes reutilizables**: Cards, botones, formularios, modales, tablas
- **Diseño responsivo** con media queries
- **Animaciones suaves** para mejor UX

### Colores Principales

- **Primary**: `#6366f1` (Índigo)
- **Success**: `#10b981` (Verde)
- **Warning**: `#f59e0b` (Ámbar)
- **Danger**: `#ef4444` (Rojo)
- **Dark**: `#1f2937` (Gris oscuro)

## 📦 Tecnologías Utilizadas

- **Angular**: 17.3.0
- **TypeScript**: 5.4.2
- **RxJS**: 7.8.0
- **Angular Router**: Para navegación y lazy loading
- **Angular Forms**: Para formularios reactivos
- **Angular HttpClient**: Para peticiones HTTP al backend

## 🧪 Scripts Disponibles

```bash
# Servidor de desarrollo
npm start

# Compilar para producción
npm run build

# Compilar en modo watch (desarrollo)
npm run watch

# Ejecutar tests
npm test
```

## 📝 Notas Adicionales

- El proyecto utiliza **Lazy Loading** para optimizar la carga inicial
- Los módulos de autenticación, dashboard y mantenimiento se cargan bajo demanda
- El sistema de autenticación es simple y utiliza localStorage (no es producción-ready)
- Para producción, se recomienda implementar JWT tokens y refresh tokens

## 🐛 Troubleshooting

### El servidor no inicia
- Verifica que el puerto 4200 esté disponible
- Ejecuta `npm install` para asegurar que todas las dependencias estén instaladas

### No se conecta al backend
- Verifica que el backend Spring Boot esté corriendo en `http://localhost:8080`
- Revisa la consola del navegador para errores de CORS
- Asegúrate de que el backend tenga configurado CORS para permitir peticiones desde `http://localhost:4200`

### Error de autenticación
- Verifica que las credenciales sean correctas (admin/1234)
- Revisa la consola del navegador para errores
- Limpia el localStorage del navegador si hay problemas con el token

