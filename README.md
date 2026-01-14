# Proyecto3RickAndMorty

## Introducción

Proyecto3RickAndMorty es una aplicación Android desarrollada como proyecto académico.  
La aplicación permite a los usuarios consultar episodios de la serie *Rick and Morty*, marcarlos como vistos y llevar un seguimiento del progreso mediante estadísticas, incorporando autenticación y persistencia de datos.

---

## Características principales

- **Autenticación de usuarios**
    - Registro y login mediante Firebase Authentication.
- **Listado de episodios**
    - Obtención de episodios desde la API pública de Rick and Morty.
    - Visualización mediante RecyclerView.
- **Detalle de episodio**
    - Información del episodio (nombre, código y fecha de emisión).
    - Listado de personajes asociados.
- **Marcado como visto**
    - Posibilidad de marcar episodios como vistos.
    - Persistencia del estado mediante Firebase Firestore.
- **Filtros**
    - Filtro para mostrar únicamente los episodios vistos.
- **Ajustes**
    - Cambio de idioma (español / inglés).
    - Cambio de tema (claro / oscuro).
- **Estadísticas**
    - Número total de episodios.
    - Episodios vistos y porcentaje de progreso.
- **Menú lateral**
    - Navegación mediante Navigation Drawer.

---

## Tecnologías utilizadas

- **Lenguaje:** Kotlin
- **Arquitectura:** Activities + Fragments
- **UI:**
    - RecyclerView
    - Material Components
    - Navigation Drawer
- **Persistencia:**
    - Firebase Firestore
    - SharedPreferences
- **Autenticación:**
    - Firebase Authentication
- **Red:**
    - Retrofit
    - API REST de Rick and Morty
- **Otras herramientas:**
    - ViewBinding
    - Android Studio
    - Git & GitHub

---

## Instrucciones de uso

### 1. Clonar el repositorio

```bash
git clone https://github.com/francocerullo2/Proyecto3RickAndMorty.git
