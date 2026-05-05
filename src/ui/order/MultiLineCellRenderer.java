package ui.order;

import javax.swing.*;
import java.awt.*;

class MultiLineCellRenderer extends JTextArea implements javax.swing.table.TableCellRenderer {
    public MultiLineCellRenderer() {
        setLineWrap(true);
        setWrapStyleWord(true);
        setOpaque(true);
        setForeground(Color.WHITE);
    }

    @Override
    public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
                                                            boolean isSelected, boolean hasFocus,
                                                            int row, int column) {
        setText(value == null ? "" : value.toString());

        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            setForeground(Color.WHITE);
        }

        int width = table.getColumnModel().getColumn(column).getWidth() - 8;
        setSize(width, Short.MAX_VALUE);
        int preferredHeight = getPreferredSize().height;

        if (table.getRowHeight(row) != preferredHeight) {
            table.setRowHeight(row, preferredHeight);
        }
        return this;
    }
}