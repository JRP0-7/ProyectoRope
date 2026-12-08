package jr.cutrope.data;

import jr.cutrope.io.Texto;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.error.UsuarioDuplicadoException;
import jr.cutrope.io.DataManage;

public class ProfileManager{
    private File file = null;
    private FileInputStream input=null;
    private FileOutputStream output=null;
    private static File root = new File(System.getProperty("user.home") + "/CutRope/Perfiles");

    public ProfileManager() {
        if(!root.exists()){
            root.mkdirs();
        }
    }

    public static boolean userValido(String user){
        if(user == null || user.isEmpty()){
            return false;
        }

        for(char c : user.toCharArray()){
            if(!Character.isLetterOrDigit(c) && c != '_' && c != '-'){
                return false;
            }
        }
        return true;
    }

    public static boolean nombreValido(String nombre){
        if(nombre == null || nombre.isEmpty() || nombre.trim().isEmpty()){
            return false;
        }

        for(char c : nombre.toCharArray()){
            if(!Character.isAlphabetic(c) && c != ' '){
                return false;
            }
        }
        return true;
    }

    public void crearPlayer(String user, String pass) throws UsuarioDuplicadoException{
        user = user == null ? "" : user.trim();

        if(!userValido(user)){
            throw new UsuarioDuplicadoException(Texto.USUARIO_NOMBRE_INVALIDO.get());
        }




    }

    public void crearRoot(){
        root.mkdirs();
    }

    public static File getRoot() {
        return root;
    }

    public void crearArchivo(String nombre, String user, String pass) throws UsuarioDuplicadoException, NoSuchAlgorithmException, CreationErrorException, UserDataErrorException{
        if(!userValido(user)){
            throw new UserDataErrorException(Texto.USUARIO_NOMBRE_INVALIDO.get());
        }
        if(!nombreValido(nombre)){
            throw new UserDataErrorException(Texto.NOMBRE_PROHIBIDO.get());
        }


        File userFolder = new File(root.getAbsolutePath() + "/" + user);
        Perfil usuario = new Perfil(user, nombre, pass, "default.png");
        Preferencias preferencias = new Preferencias();

        if(userFolder.exists()){
            throw new UsuarioDuplicadoException(Texto.USUARIO_EXISTE.get());
        }else{
            userFolder.mkdirs();
        }



        File perfilData = new File(userFolder.getAbsolutePath() + "/perfil.dat");
        File preferData = new File(userFolder.getAbsolutePath() + "/preferencias.dat");
        try {
            DataManage.guardar(usuario, perfilData);
            DataManage.guardar(preferencias, preferData);
        } catch (CreationErrorException e) {
            borrar(userFolder);
            throw new CreationErrorException(Texto.ERROR_CREAR_PERFIL.get() + e.getMessage());
        }
    }

    public Perfil login(String user, String pass) throws UserDataErrorException, ArchivoCorruptoException, NoSuchAlgorithmException, CreationErrorException{
        if(!userValido(user)){
            throw new UserDataErrorException(Texto.USUARIO_NOMBRE_INVALIDO.get());
        }

        File userFolder = new File(root.getAbsolutePath() + "/" + user);
        if(!userFolder.exists()){
            throw new UserDataErrorException(Texto.USUARIO_NO_EXISTE.get());
        }

        File perfilData = new File(userFolder.getAbsolutePath() + "/perfil.dat");
        Perfil usuario = DataManage.leer(perfilData);
        if(usuario == null){
            throw new ArchivoCorruptoException(Texto.PERFIL_CORRUPTO.get());
        }

        if(!usuario.validPass(pass)){
            throw new UserDataErrorException(Texto.CONTRASENA_INCORRECTA.get());
        }
        usuario.setLastDate();
        try {
            DataManage.guardar(usuario, perfilData);
        } catch (CreationErrorException e) {
            throw new CreationErrorException(Texto.ERROR_FECHA.get() + e.getMessage());
        }
        return usuario;
    }

    // Recursivo/recursiva (recursividad): borra una carpeta y todo su contenido. Caso base: el elemento es un archivo (o carpeta vacia).
    public static boolean borrar(File elemento) {
        if (elemento.isDirectory()) {
            File[] hijos = elemento.listFiles();
            if (hijos != null) {
                for (File hijo : hijos) {
                    borrar(hijo);
                }
            }
        }
        return elemento.delete();
    }

    public Preferencias cargarPreferencias(String user) {
        File f = new File(root, user + "/preferencias.dat");
        try {
            Preferencias preferencias = DataManage.leer(f);
            return preferencias == null ? new Preferencias() : preferencias;
        } catch (ArchivoCorruptoException e) {
            return new Preferencias();
        }
    }

    public void guardarPreferencias(String user, Preferencias preferencias) throws CreationErrorException {
        DataManage.guardar(preferencias, new File(root, user+"/preferencias.dat"));
    }

    public Estadisticas cargarEstadisticas(String user) {
        try {
            Estadisticas est = DataManage.leer(new File(root, user + "/estadisticas.dat"));
            return est == null ? new Estadisticas() : est;
        } catch (ArchivoCorruptoException e) {
            return new Estadisticas();
        }
    }

    public void guardarEstadisticas(String user, Estadisticas est) throws CreationErrorException {
        DataManage.guardarSeguro(est, new File(root, user + "/estadisticas.dat"));
    }

    // Ranking: recorre las carpetas de todos los usuarios, ordena por puntaje y devuelve los mejores.
    public ArrayList<EntradaRanking> ranking(int maximo) {
        ArrayList<EntradaRanking> todos = new ArrayList<>();
        recorrer(root, todos);
        Collections.sort(todos, new Comparator<EntradaRanking>() {
            @Override
            public int compare(EntradaRanking a, EntradaRanking b) {
                return Integer.compare(b.getPuntaje(), a.getPuntaje());
            }
        });
        if (todos.size() > maximo) {
            return new ArrayList<>(todos.subList(0, maximo));
        }
        return todos;
    }

    public int posicion(String user) {
        ArrayList<EntradaRanking> todos = ranking(Integer.MAX_VALUE);
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getUsuario().equals(user)) {
                return i + 1;
            }
        }
        return 0;
    }

    // Recursivo/recursiva (recursividad): recorre todas las carpetas buscando estadisticas.dat para el ranking. Caso base: carpeta sin hijos.
    private void recorrer(File carpeta, ArrayList<EntradaRanking> acumulado) {
        File[] hijos = carpeta.listFiles();
        if (hijos == null) {
            return;
        }
        for (File hijo : hijos) {
            if (!hijo.isDirectory()) {
                continue;
            }
            File archivo = new File(hijo, "estadisticas.dat");
            if (archivo.isFile()) {
                try {
                    Estadisticas est = DataManage.leer(archivo);
                    if (est != null) {
                        acumulado.add(new EntradaRanking(hijo.getName(), est.getPuntajeGeneral()));
                    }
                } catch (ArchivoCorruptoException e) {
                }
            }
            recorrer(hijo, acumulado);
        }
    }

    public void guardarPerfil(Perfil perfil) throws CreationErrorException {
        DataManage.guardarSeguro(perfil, new File(root, perfil.getUser() + "/perfil.dat"));
    }



}
