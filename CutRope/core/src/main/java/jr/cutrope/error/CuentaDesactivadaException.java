package jr.cutrope.error;

// EXCEPCIÓN PROPIA: indica que se intentó acceder a una cuenta desactivada.
public class CuentaDesactivadaException extends Exception{
    public CuentaDesactivadaException(String msj){
        super(msj);
    }
}
