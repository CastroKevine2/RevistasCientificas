# Reglas de R8/ProGuard del módulo app.
# La aplicación de entrega usa el build de depuración, por lo que aquí solo se
# guardan las reglas mínimas que se necesitarían al minificar.

# Glide
-dontwarn com.bumptech.glide.**
-keep public class * implements com.bumptech.glide.module.GlideModule

# kotlinx.serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**
-keepclassmembers class com.example.androidlistview.modelos.** {
    *** Companion;
}
-keepclasseswithmembers class com.example.androidlistview.modelos.** {
    kotlinx.serialization.KSerializer serializer(...);
}
