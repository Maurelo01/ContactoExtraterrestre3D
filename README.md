# ContactoExtraterrestre3D

Compilador con múltiples lenguajes y entorno de desarrollo integrado (IDE) desarrollado en Java.

El sistema analiza proyectos compuestos por archivos en **Pig Latin** (`.pig`), **Y?** (`.y`) y **Zetariano** (`.z`), genera Código de Tres Direcciones (C3D) y produce dos salidas ejecutables: código C (GCC) y ensamblador RISC-V RV32IMFD (RARS).

## Requisitos

- Java Development Kit (JDK) 21 o superior.
- Apache Maven 3.8 o superior (solo si se compila desde código fuente).
- GCC en el `PATH` del sistema (opcional, para ejecutar código C3D desde el IDE).
- RARS (`rars.jar`, incluido en el release o descargable desde [TheThirdOne/rars](https://github.com/TheThirdOne/rars/releases)).

## Ejecución desde Release (Windows y Ubuntu)

1. Descargue y descomprima el archivo `.zip` desde la sección **Releases** del repositorio.
2. Ejecute la aplicación según su sistema operativo:
   - **Windows:** doble clic en `ContactoExtraterrestre3D.bat` o en `ContactoExtraterrestre3D.jar`.
   - **Ubuntu:** clic derecho en `ContactoExtraterrestre3D.sh` y seleccione *Ejecutar como programa*, o desde terminal:
     ```bash
     chmod +x ContactoExtraterrestre3D.sh
     ./ContactoExtraterrestre3D.sh
     ```

El paquete de release incluye `tools/rars1_6.jar`, por lo que la ejecución de código RISC-V funciona directamente sin configuración adicional.

## Compilación desde código fuente

```bash
git clone https://github.com/Maurelo01/ContactoExtraterrestre3D.git
cd ContactoExtraterrestre3D
mvn clean package
java -jar target/ContactoExtraterrestre3D.jar
