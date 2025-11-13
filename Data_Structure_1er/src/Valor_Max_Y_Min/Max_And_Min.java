package Valor_Max_Y_Min;

import javax.swing.*;

public class Max_And_Min {

    void MaxMinValores() {
        String text;
        Byte bt = new Byte("100");
        Short srt = new Short("200");
        int it = Integer.parseInt("300");
        Long lg = new Long("400");
        Float ft = new Float("500");
        Double db = new Double("400");

        text = "Variable de tipo Byte ocupa --> " + bt.BYTES + " bytes"
                + "\nValor Maximo ---> " + bt.MAX_VALUE
                + "\nValor Minimo ---> " + bt.MIN_VALUE
                + "\ntamaño en bits ---> " + bt.SIZE
                + "\nCompilador reconocido tipo --> " + bt.TYPE
                + "\n---------------------------------"
                + "\nVariable de tipo Short ocupa --> " + srt.BYTES + " bytes"
                + "\nValor Maximo ---> " + srt.MAX_VALUE
                + "\nValor Minimo ---> " + srt.MIN_VALUE
                + "\ntamaño en bits ---> " + srt.SIZE
                + "\nCompilador reconocido tipo --> " + srt.TYPE
                + "\n---------------------------------"
                + "\nVariable de tipo Integer ocupa --> " + Integer.BYTES + " bytes"
                + "\nValor Maximo ---> " + Integer.MAX_VALUE
                + "\nValor Minimo ---> " + Integer.MIN_VALUE
                + "\ntamaño en bits ---> " + Integer.SIZE
                + "\nCompilador reconocido tipo --> " + Integer.TYPE
                + "\n---------------------------------"
                + "\nVariable de tipo Long ocupa --> " + lg.BYTES + " bytes"
                + "\nValor Maximo ---> " + lg.MAX_VALUE
                + "\nValor Minimo ---> " + lg.MIN_VALUE
                + "\ntamaño en bits ---> " + lg.SIZE
                + "\nCompilador reconocido tipo --> " + lg.TYPE
                + "\n---------------------------------"
                + "\nVariable de tipo Float ocupa --> " + ft.BYTES + " bytes"
                + "\nValor Maximo ---> " + ft.MAX_VALUE
                + "\nValor Minimo ---> " + ft.MIN_VALUE
                + "\ntamaño en bits ---> " + ft.SIZE
                + "\nCompilador reconocido tipo --> " + ft.TYPE + "\t"
                + "\n---------------------------------"
                + "\nVariable de tipo Double ocupa --> " + db.BYTES + " bytes"
                + "\nValor Maximo ---> " + db.MAX_VALUE
                + "\nValor Minimo ---> " + db.MIN_VALUE
                + "\ntamaño en bits ---> " + db.SIZE
                + "\nCompilador reconocido tipo --> " + db.TYPE;

        JOptionPane.showMessageDialog(null, text, "TABLA DE VARIABLES", 1);
    }
    /*
    void MaxMinByte() {
        String text;
        Byte bt = new Byte("100");
        text = "Variable de tipo Byte ocupa --> " + bt.BYTES + " bytes"
                + "\nValor Maximo ---> " + bt.MAX_VALUE
                + "\nValor Minimo ---> " + bt.MIN_VALUE
                + "\ntamaño en bits ---> " + bt.SIZE
                + "\nCompilador reconocido tipo --> " + bt.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE BYTE", 1);
    }

    void MaxMinShort() {
        String text;
        Short srt = new Short("200");
        text = "Variable de tipo Short ocupa --> " + srt.BYTES + " bytes"
                + "\nValor Maximo ---> " + srt.MAX_VALUE
                + "\nValor Minimo ---> " + srt.MIN_VALUE
                + "\ntamaño en bits ---> " + srt.SIZE
                + "\nCompilador reconocido tipo --> " + srt.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE SHORT", 1);
    }

    void MaxMinInt() {
        String text;
        int it = Integer.parseInt("300");
        text = "Variable de tipo Integer ocupa --> " + Integer.BYTES + " bytes"
                + "\nValor Maximo ---> " + Integer.MAX_VALUE
                + "\nValor Minimo ---> " + Integer.MIN_VALUE
                + "\ntamaño en bits ---> " + Integer.SIZE
                + "\nCompilador reconocido tipo --> " + Integer.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE INTEGER", 1);
    }

    void MaxMinLong() {
        String text;
        Long lg = new Long("400");
        text = "Variable de tipo Long ocupa --> " + lg.BYTES + " bytes"
                + "\nValor Maximo ---> " + lg.MAX_VALUE
                + "\nValor Minimo ---> " + lg.MIN_VALUE
                + "\ntamaño en bits ---> " + lg.SIZE
                + "\nCompilador reconocido tipo --> " + lg.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE LONG", 1);
    }

    void MaxMinFloat() {
        String text;
        Float ft = new Float("500");
        text = "Variable de tipo Float ocupa --> " + ft.BYTES + " bytes"
                + "\nValor Maximo ---> " + ft.MAX_VALUE
                + "\nValor Minimo ---> " + ft.MIN_VALUE
                + "\ntamaño en bits ---> " + ft.SIZE
                + "\nCompilador reconocido tipo --> " + ft.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE FLOAT", 1);
    }

    void MaxMinDouble() {
        String text;
        Double db = new Double("400");
        text = "Variable de tipo Double ocupa --> " + db.BYTES + " bytes"
                + "\nValor Maximo ---> " + db.MAX_VALUE
                + "\nValor Minimo ---> " + db.MIN_VALUE
                + "\ntamaño en bits ---> " + db.SIZE
                + "\nCompilador reconocido tipo --> " + db.TYPE;

        JOptionPane.showMessageDialog(null, text, "VARIABLE DOUBLE", 1);
    }*/
}
