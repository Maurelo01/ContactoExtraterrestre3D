package mau.contactoextraterrestre3d.base;

import java.nio.file.Path;

public record ArchivoFuente(Path ruta, TipoLenguaje lenguaje, String contenido){}