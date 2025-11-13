package Valor_Max_Y_Min;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {

        Max_And_Min MAM = new Max_And_Min();

        String opciones[] = {"Ver tabla de tipos primitivos", "Salir"};
        int opcion;

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "**Elige la opcion que "
                    + "se presenta**", "INICIO", -1, 1, null, opciones,
                    opciones[0]);
            switch (opcion) {
                case 0:
                    MAM.MaxMinValores();
                    /*MAM.MaxMinByte();
                    MAM.MaxMinShort();
                    MAM.MaxMinInt();
                    MAM.MaxMinLong();
                    MAM.MaxMinFloat();
                    MAM.MaxMinDouble();*/   
                    break;
                case 1:
                    JOptionPane.showMessageDialog(null,
                            "**Saliendo Del Programa.**", "SALIDA", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}
