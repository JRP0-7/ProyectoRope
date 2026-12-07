package jr.cutrope.game;

import jr.cutrope.io.Texto;
import jr.cutrope.data.ProfileManager;
import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.FullSpacesException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.io.DataManage;

import java.io.File;

public class GameManager {
    private Partida par;
    private File carpeta;

    public GameManager(String user) throws UserDataErrorException {
        if (!ProfileManager.userValido(user)) {
            throw new UserDataErrorException(Texto.NO_EXISTE_USUARIO.get());
        }
        carpeta = new File(ProfileManager.getRoot(), user + "/Partidas");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }

    private File archivo(int espacio) {
        return new File(carpeta, "partida" + espacio + ".dat");
    }

    public Partida[] listarPartidas() throws ArchivoCorruptoException {
        Partida[] lista = new Partida[3];
        for (int i = 0; i < 3; i++) {
            try {
                lista[i] = DataManage.leer(archivo(i + 1));
            } catch (ArchivoCorruptoException e) {
                lista[i] = null;
            }
        }

        return lista;
    }

    public Partida crearPartida() throws ArchivoCorruptoException, CreationErrorException {
        Partida[] lista = listarPartidas();
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                Partida part = new Partida(i + 1);
                DataManage.guardar(part, archivo(i + 1));
                return part;
            }
        }
        throw new FullSpacesException(Texto.SIN_ESPACIOS.get());

    }

    public boolean eliminarPartida(int espacio) {
        return archivo(espacio).delete();

    }

    public void guardarPartida(Partida partida) throws CreationErrorException {
        partida.actualizarDate();
        DataManage.guardar(partida, archivo(partida.getEspacio()));
    }
}
