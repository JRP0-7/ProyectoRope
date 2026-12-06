package jr.cutrope.error;

// EXCEPCIÓN PROPIA: indica que se intentó registrar un usuario ya existente.
public class UsuarioDuplicadoException extends Exception{
    public UsuarioDuplicadoException(String msj){
        super(msj);
    }
}