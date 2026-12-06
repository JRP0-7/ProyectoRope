package jr.cutrope.error;

// EXCEPCIÓN PROPIA: indica que un archivo no puede leerse por daño o formato inválido.
public class ArchivoCorruptoException extends Exception{
    public ArchivoCorruptoException(String msj){
        super(msj);
    }
}