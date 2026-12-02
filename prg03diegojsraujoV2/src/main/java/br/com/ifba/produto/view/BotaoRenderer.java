package br.com.ifba.produto.view;

import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class BotaoRenderer extends JButton implements TableCellRenderer {

    public BotaoRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable tabela,
            Object valor,
            boolean selecionado,
            boolean foco,
            int linha,
            int coluna) {

        setText(valor == null ? "" : valor.toString());
        return this;
    }
}