package mau.contactoextraterrestre3d;

import javax.swing.SwingUtilities;
import mau.contactoextraterrestre3d.ui.VentanaPrincipal;

public class ContactoExtraterrestre3D {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
