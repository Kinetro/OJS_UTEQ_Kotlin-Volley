# OJS UTEQ - Revistas Científicas

Aplicación móvil desarrollada en Android con Kotlin y Volley para navegar el sistema de revistas científicas de la Universidad Técnica Estatal de Quevedo.

## Funcionalidades

- Listado de revistas científicas disponibles
- Visualización de volúmenes por cada revista
- Listado de artículos por volumen con acceso a PDF y HTML vía DOI

## Tecnologías

- Kotlin
- Volley (peticiones HTTP)
- Glide (carga de imágenes)
- RecyclerView + Material Design

## Configuración

- Requiere Android SDK 37
- Permiso de internet incluido automáticamente
- Conexión a internet requerida

## Estructura del Proyecto

- `models/` - Journal.kt, Issue.kt, Pub.kt
- `adapters/` - JournalAdapter.kt, IssueAdapter.kt, PubAdapter.kt
- `MainActivity.kt` - Listado de revistas
- `IssuesActivity.kt` - Volúmenes de una revista
- `PubsActivity.kt` - Artículos de una edición

## Capturas

### Listado de Revistas Científicas
<img src="Capturas/Screenshot_20260612_163202.png" width="300">

### Listado de Volúmenes
<img src="Capturas/Screenshot_20260612_163220.png" width="300">

### Listado de Artículos
<img src="Capturas/Screenshot_20260612_163232.png" width="300">
