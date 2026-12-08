# Revistas Científicas UTEQ

Aplicación Android (Kotlin) que muestra **revistas, ediciones y artículos científicos**
publicados en los servicios web de la Universidad Técnica Estatal de Quevedo (UTEQ),
consumiendo una API REST con **Volley**, cargando portadas con **Glide** y listando con
**RecyclerView + CardViews (Material 3)**.

> Práctica de la guía *«API REST con Volley, Glide y RecyclerView (Kotlin)»* — UTEQ,
> Ingeniería de Software, Aplicaciones Móviles.

## Objetivo de aprendizaje

- **Consumo REST:** peticiones GET a JSON con Volley y manejo de errores.
- **Listas dinámicas:** RecyclerView con tarjetas (MaterialCardView) y adaptadores propios.
- **Lectura de documentos:** descarga de PDF con DownloadManager y visor HTML con WebView.

## Stack

| Componente | Versión | Uso |
|---|---|---|
| Kotlin (AGP) | 2.4 / AGP 9.5.1 | Lenguaje y build |
| Volley | 1.2.1 | Peticiones GET JSON |
| Glide | 4.16.0 | Portadas de revistas/ediciones |
| RecyclerView | 1.4.0 | Listas dinámicas |
| Material | 1.12.0 | Tarjetas, botones y NavigationView |
| compileSdk / targetSdk | 35 | — |
| minSdk | 23 | — |

## API REST

Base: `https://revistas.uteq.edu.ec/ws/`

| Entidad | ID | Parámetro | Endpoint | Adaptador |
|---|---|---|---|---|
| Revista | `journal_id` | — (inicio) | `journals.php` | `RevistaAdapter` |
| Edición | `issue_id` | `j_id` | `issues.php` | `IssueAdapter` |
| Artículo | `publication_id` | `i_id` | `pubs.php` | `PublicacionAdapter` |

Los identificadores **se leen del JSON del elemento pulsado y viajan por `Intent`**;
nunca se hardcodean.

## Pantallas

1. **RevistasActivity** (launcher) → `GET journals.php` → tarjetas con portada, sigla,
   nombre y descripción. Al tocar: `Intent(journal_id)`.
2. **IssuesActivity** → `GET issues.php?j_id=…` → ediciones (vol./núm./año, fecha, DOI).
   Al tocar: `Intent(issue_id)`.
3. **PubsActivity** → `GET pubs.php?i_id=…` → artículos con sección, autores, fecha y DOI;
   botones **PDF** y **HTML** (solo habilitados si existen) y resumen al tocar la tarjeta.
4. **HtmlActivity** (WebView) → carga la galerada HTML con JavaScript y acceso a archivos
   deshabilitados, sin salir del dominio `revistas.uteq.edu.ec`.

## Cajón lateral (NavigationView)

Las tres pantallas comparten `activity_lista.xml` con un `DrawerLayout` y `NavigationView`:

- **Revistas** → vuelve a la pantalla de inicio.
- **Sitio web UTEQ** → abre `https://revistas.uteq.edu.ec/` en el navegador.
- **Acerca de** → diálogo con información de la app.

El encabezado del cajón muestra la identidad institucional (verde UTEQ `#17623B`).

## Manejo de errores

- Timeout (12 s), sin conexión, HTTP 401/403/500 y JSON inválido → mensajes amigables
  en la línea de estado (`"… · Tocar para reintentar"`), que vuelve a llamar `cargar()`.
- Cancelación de peticiones por `tag` en `onDestroy()`.
- `Enlaces.seguro()` valida **HTTPS + dominio `revistas.uteq.edu.ec`** antes de descargar
  un PDF (convierte `/article/view/` → `/article/download/`) o abrir el WebView.

## Estructura

```
app/src/main/
├─ java/ec/edu/uteq/revistas/
│  ├─ Revista.kt · Issue.kt · Publicacion.kt   (modelos)
│  ├─ Api.kt · Pantalla.kt · Enlaces.kt        (compartidos)
│  ├─ RevistaAdapter.kt · IssueAdapter.kt · PublicacionAdapter.kt
│  └─ RevistasActivity.kt · IssuesActivity.kt · PubsActivity.kt · HtmlActivity.kt
└─ res/
   ├─ layout/activity_lista.xml                (compartido + NavigationView)
   ├─ layout/item_revista.xml · item_issue.xml · item_pub.xml
   ├─ layout/nav_cabecera.xml · menu/nav_menu.xml
   └─ values/styles.xml                        (Theme.RevistasUTEQ)
```

## Cómo ejecutar

1. Abrir el proyecto en Android Studio (AGP 9.5.1, Gradle 9.6).
2. Ejecutar `./gradlew assembleDebug` o pulsar ▶ en una emulador/dispositivo.
3. Empezar en **Revistas** → tocar una revista → una edición → un artículo.

## Capturas

**Pantalla 1 · Revistas** (`journals.php`) y **Pantalla 2 · Ediciones** (`issues.php?j_id=…`):

| Revistas | Ediciones |
|---|---|
| ![Revistas](docs/capturas/01_revistas.png) | ![Ediciones](docs/capturas/02_ediciones.png) |

**Pantalla 3 · Artículos** (`pubs.php?i_id=…`) con PDF/HTML y resumen al tocar la tarjeta:

| Artículos | Resumen (AlertDialog) |
|---|---|
| ![Artículos](docs/capturas/03_articulos.png) | ![Resumen](docs/capturas/05_resumen.png) |

**NavigationView** (cabecera institucional + menú) y **visor HTML** (WebView):

| Cajón lateral | HtmlActivity |
|---|---|
| ![NavigationView](docs/capturas/04_navigationview.png) | ![HTML](docs/capturas/06_html.png) |


## Tema

`Theme.RevistasUTEQ` (Material 3 sin ActionBar):

- `colorPrimary` `#17623B` (verde institucional) · `colorSecondary` `#C7A30A` (dorado)
- Barra de estado `#17623B` · barra de navegación `#F3F6F4`

---

Repositorio: https://github.com/CastroKevine2/RevistasCientificas
