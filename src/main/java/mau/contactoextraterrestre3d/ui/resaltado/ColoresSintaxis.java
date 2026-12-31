package mau.contactoextraterrestre3d.ui.resaltado;

import java.awt.Color;
import java.util.EnumMap;
import java.util.Map;
import javax.swing.text.AttributeSet;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

public final class ColoresSintaxis
{
    public static final Color FONDO_EDITOR = Color.WHITE;
    public static final Color CURSOR_EDITOR = new Color(46, 52, 64);

    private final Map<GrupoSintaxis, AttributeSet> estilos = new EnumMap<>(GrupoSintaxis.class);

    public ColoresSintaxis()
    {
        registrar(GrupoSintaxis.COMENTARIO, new Color(128, 128, 128), false, false, false, null); // Gris
        registrar(GrupoSintaxis.PALABRA_RESERVADA, new Color(255, 165, 0), true, false, false, null); // Naranja
        registrar(GrupoSintaxis.TIPO_PRIMITIVO, new Color(62, 180, 137), false, false, false, null); // Verde Menta
        registrar(GrupoSintaxis.TIPO_USUARIO, new Color(139, 69, 19), false, false, false, null); // Café 
        registrar(GrupoSintaxis.LITERAL_BOOLEANO_NULO, new Color(200, 162, 200), false, false, false, null); // Lila
        registrar(GrupoSintaxis.NUMERO, new Color(0, 0, 255), false, false, false, null); // Azul
        registrar(GrupoSintaxis.CADENA_CARACTER, new Color(46, 125, 50), false, false, false, null); // vERDE
        registrar(GrupoSintaxis.OPERADOR, new Color(255, 222, 33), false, false, false, null); // Amarillo
        registrar(GrupoSintaxis.SIMBOLO_DELIMITADOR, new Color(128, 0, 128), false, false, false, null);  // Morado
        registrar(GrupoSintaxis.FUNCION, new Color(136, 192, 208), false, false, false, null); // Azul Glaciar
        registrar(GrupoSintaxis.IDENTIFICADOR, new Color(0, 0, 0), false, false, false, null); // Negro
        registrar(GrupoSintaxis.SECCION_DIRECTIVA, new Color(64, 224, 208), true, false, false, null); // Turquesa 
        registrar(GrupoSintaxis.ANOTACION, new Color(128, 128, 0), true, false, false, null); // Verde olivo
        registrar(GrupoSintaxis.ERROR_LEXICO, new Color(255, 0, 0), true, false, false, null); // Rojo
    }

    public AttributeSet estiloDe(GrupoSintaxis grupo)
    {
        return estilos.getOrDefault(grupo, estiloBase());
    }

    public AttributeSet estiloBase()
    {
        return estilos.get(GrupoSintaxis.IDENTIFICADOR);
    }

    private void registrar(GrupoSintaxis grupo, Color texto, boolean negrita, boolean cursiva, boolean subrayado, Color fondo)
    {
        SimpleAttributeSet attr = new SimpleAttributeSet();
        StyleConstants.setForeground(attr, texto);
        StyleConstants.setBold(attr, negrita);
        StyleConstants.setItalic(attr, cursiva);
        StyleConstants.setUnderline(attr, subrayado);
        if (fondo != null) StyleConstants.setBackground(attr, fondo);
        estilos.put(grupo, attr.copyAttributes());
    }
}