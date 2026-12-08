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

## Capturas de evidencia

Todas las imágenes se capturaron en la emulador API 37 con **datos reales** del servicio
`https://revistas.uteq.edu.ec/ws/`.

### 1. Pantalla de inicio · Revistas (`GET journals.php`)

![Pantalla de revistas: 3 revistas con portada, sigla, nombre y descripción](docs/capturas/01_revistas.png)

*Estado: «3 revistas · Tocar para actualizar» — tarjetas con portada cargada por Glide.*

### 2. Ediciones · Volúmenes y números (`GET issues.php?j_id=…`)

![Pantalla de ediciones: 20 ediciones con volumen, número, año, fecha y DOI](docs/capturas/02_ediciones.png)

*Estado: «20 ediciones · Tocar para actualizar» — el `journal_id` se pasó desde la tarjeta pulsada.*

### 3. Artículos científicos (`GET pubs.php?i_id=…`)

![Pantalla de artículos: sección, título, autores, fecha, DOI y botones PDF/HTML](docs/capturas/03_articulos.png)

*Estado: «11 artículos · Tocar para actualizar» — autores concatenados desde el arreglo `authors`.*

### 4. Navegación lateral · NavigationView

![Cajón lateral con cabecera "Revistas Científicas · Universidad Técnica Estatal de Quevedo" y opciones Revistas, Sitio web UTEQ y Acerca de](docs/capturas/04_navigationview.png)

*Botón hamburguesa en el encabezado: cabecera institucional + menú en las tres pantallas.*

### 5. Resumen del artículo · AlertDialog al tocar la tarjeta

![Diálogo con el título y el resumen completo del artículo científico](docs/capturas/05_resumen.png)

*Resumen (abstract) completo del artículo, cargado desde el campo `abstract`.*

### 6. Visor HTML · `HtmlActivity` (WebView)

![WebView mostrando la página HTML real del artículo de la revista UTEQ](docs/capturas/06_html.png)

*Galerada HTML cargada desde `UrlViewGalley`, sin JavaScript y sin salir del dominio UTEQ.*

### 7. Menú "Acerca de" · NavigationView

![Diálogo Acerca de con la descripción de la aplicación](docs/capturas/07_acerca_de.png)

*Opción `Acerca de` del cajón lateral.*

### Verificación adicional (no fotografiada)

- **Descarga PDF:** probada en la emulador → `DownloadManager` guardó
  `articulo_1796694725516.pdf` (3.1 MB) en
  `/sdcard/Android/data/ec.edu.uteq.revistas/files/Download/`.
- **Compilación:** `gradlew assembleDebug` → `BUILD SUCCESSFUL`.


## Tema

`Theme.RevistasUTEQ` (Material 3 sin ActionBar):

- `colorPrimary` `#17623B` (verde institucional) · `colorSecondary` `#C7A30A` (dorado)
- Barra de estado `#17623B` · barra de navegación `#F3F6F4`

---

Repositorio: https://github.com/CastroKevine2/RevistasCientificas
