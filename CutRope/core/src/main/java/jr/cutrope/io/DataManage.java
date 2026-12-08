package jr.cutrope.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;

public class DataManage {
    // Archivo binario (serializacion): serializacion de objetos Java (ObjectOutputStream) para perfil, preferencias, estadisticas y partidas.
    public static <T> void guardar(T object, File archivo) throws CreationErrorException{
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(object);
        } catch (IOException e) {
            throw new CreationErrorException(Texto.ERROR_GUARDAR.get() + archivo.getAbsolutePath() + ": " + e.getMessage());
        }
    }

    public static <T> void guardarSeguro(T object, File archivo) throws CreationErrorException {
        Path destino = archivo.toPath().toAbsolutePath();
        File temporal = new File(destino.toString() + ".tmp");
        try {
            guardar(object, temporal);
            Files.move(temporal.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new CreationErrorException(Texto.ERROR_GUARDAR.get() + archivo.getAbsolutePath() + ": " + e.getMessage());
        } finally {
            temporal.delete();
        }
    }



    // Archivo binario: archivo inexistente devuelve null; archivo danado lanza ArchivoCorruptoException (el juego no se cierra).
    public static <T> T leer(File archivo) throws ArchivoCorruptoException{
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
            @SuppressWarnings("unchecked")
            T objeto = (T) ois.readObject();
            return objeto;
        }
        catch(FileNotFoundException e){
            return null;
        }
        catch(IOException | ClassNotFoundException e){
            throw new ArchivoCorruptoException(Texto.ARCHIVO.get() + archivo.getAbsolutePath() + Texto.ARCHIVO_CORRUPTO.get() + e.getMessage());
        }
    }

}
