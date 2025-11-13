package Archivos_Binarios;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {
        String archivo = "Datos.bin";
        
        //Agregar valores nuevos
        Double nuevo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese "
                + "algun valor: "));
        Datos.agregarValorArchivo(archivo, nuevo);
        
        //Leer y mostrar los valores
        Datos datosLeidos = Datos.leerArchivo(archivo);
        if(datosLeidos != null){
            StringBuilder SB = new StringBuilder("Valores almacenados: \n");
            for(double val : datosLeidos.getValores()){
                SB.append(val).append("\n");
            }
            JOptionPane.showMessageDialog(null, SB.toString(), "VALORES", 1);
        }
    }
}