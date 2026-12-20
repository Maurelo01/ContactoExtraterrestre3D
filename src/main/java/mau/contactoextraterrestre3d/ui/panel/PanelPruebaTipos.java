package mau.contactoextraterrestre3d.ui.panel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.semantico.tabla.ConsultaTablaTipos;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.verificacion.ReglasTipos;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAsignacion;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoOperacion;

public class PanelPruebaTipos extends javax.swing.JPanel
{
    private static final String OP_ASIGNACION = "= (Asignacion: Izq -> Der)";

    private final JComboBox<ItemTipo> comboIzq = new JComboBox<>();
    private final JComboBox<Object> comboOp = new JComboBox<>();
    private final JComboBox<ItemTipo> comboDer = new JComboBox<>();
    private final JTextArea areaResultado = new JTextArea(5, 60);
    private ReglasTipos reglasTipos;
    
    public PanelPruebaTipos()
    {
        super(new BorderLayout(6, 6));

        comboOp.addItem(OP_ASIGNACION);
        for (OpeBinario op : OpeBinario.values())
        {
            comboOp.addItem(op);
        }

        JButton btnEvaluar = new JButton("Evaluar regla");
        btnEvaluar.addActionListener(e -> evaluar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controles.add(new JLabel("Izq / Origen:"));
        controles.add(comboIzq);
        controles.add(new JLabel("Operador:"));
        controles.add(comboOp);
        controles.add(new JLabel("Der / Destino:"));
        controles.add(comboDer);
        controles.add(btnEvaluar);

        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        add(controles, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);
    }

    public void actualizarTipos(ConsultaTablaTipos tablaTipos)
    {
        this.reglasTipos = new ReglasTipos(tablaTipos);
        comboIzq.removeAllItems();
        comboDer.removeAllItems();
        for (EntradaTipo tipo : tablaTipos.listarTipos())
        {
            ItemTipo item = new ItemTipo(tipo);
            comboIzq.addItem(item);
            comboDer.addItem(item);
        }
        areaResultado.setText("Tipos cargados (" + tablaTipos.listarTipos().size() + "). Selecciona dos tipos y presiona 'Evaluar regla'.");
    }

    public void limpiar()
    {
        this.reglasTipos = null;
        comboIzq.removeAllItems();
        comboDer.removeAllItems();
        areaResultado.setText("");
    }

    private void evaluar()
    {
        if (reglasTipos == null) return;
        ItemTipo izq = (ItemTipo) comboIzq.getSelectedItem();
        ItemTipo der = (ItemTipo) comboDer.getSelectedItem();
        Object op = comboOp.getSelectedItem();
        if (izq == null || der == null || op == null) return;

        StringBuilder sb = new StringBuilder();
        if (OP_ASIGNACION.equals(op))
        {
            ResultadoAsignacion res = reglasTipos.evaluarAsignacion(izq.tipo(), der.tipo());
            sb.append("Evaluacion: ").append(der.tipo().nombre()).append(" = ").append(izq.tipo().nombre()).append('\n');
            sb.append("Compatible: ").append(res.compatible()).append('\n');
            if (res.requiereConversion())
            {
                sb.append("Conversion: ").append(res.conversion().name()).append(" (").append(res.conversion().etiqueta()).append(")\n");
            }
            if (!res.compatible())
            {
                sb.append("Error: ").append(res.mensajeError()).append('\n');
            }
        }
        else if (op instanceof OpeBinario binario)
        {
            ResultadoOperacion res = reglasTipos.evaluarBinaria(binario, izq.tipo(), der.tipo());
            sb.append("Evaluacion: ").append(izq.tipo().nombre()).append(' ').append(binario).append(' ').append(der.tipo().nombre()).append('\n');
            sb.append("Valida: ").append(res.valida()).append('\n');
            sb.append("Tipo resultado: ").append(res.tipoResultado().nombre()).append('\n');
            if (res.conversionIzquierda() != null)
            {
                sb.append("Conversion Izq: ").append(res.conversionIzquierda().etiqueta()).append('\n');
            }
            if (res.conversionDerecha() != null)
            {
                sb.append("Conversion Der: ").append(res.conversionDerecha().etiqueta()).append('\n');
            }
            if (!res.valida())
            {
                sb.append("Error: ").append(res.mensajeError()).append('\n');
            }
        }
        areaResultado.setText(sb.toString());
    }

    private record ItemTipo(EntradaTipo tipo)
    {
        @Override
        public String toString()
        {
            return tipo.nombre();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
