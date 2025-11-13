package CrearManejar_ExcepcionesP;

public class fondosInsuficientes extends Exception {

    public fondosInsuficientes(String msj) {
        super(msj);
    }
}