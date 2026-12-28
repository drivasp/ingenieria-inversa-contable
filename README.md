# Aplicación contable

Aplicación de escritorio en Java que calcula el subtotal, el descuento, el IVA y el total de una factura. El código se recuperó de `AplicacionContable.jar` con JD-GUI y se corrigió el cálculo del IVA, que ahora es el 15 % de la base imponible (subtotal menos descuento).

## Abrir en Apache NetBeans

1. File > Open Project y elegir la carpeta del repositorio.
2. Clic derecho en el proyecto > Clean and Build.
3. Clic derecho en el proyecto > Run.

Es un proyecto Maven sin librerías externas. La primera compilación necesita internet para descargar los plugins de Maven.

## Ejecutar el .jar

```
java -jar jar_corregido/AplicacionContable.jar
```

## Carpetas

- `src`: código fuente corregido
- `jar_corregido`: `.jar` corregido
- `original`: `.jar` original y código recuperado con JD-GUI
- `capturas`: capturas de pantalla del procedimiento
