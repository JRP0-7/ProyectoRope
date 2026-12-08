package jr.cutrope.data;

import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Date;

public class Perfil implements Serializable {
    private static final long serialVersionUID = 1L;
    String user;
    String nombre;
    String pass;
    transient SecureRandom secureRandom = new SecureRandom();
    byte[] salt;
    Date fechaReg;
    Date lastDate;
    String avatar;

    public Perfil(String usuario, String name, String pass, String avatar) throws NoSuchAlgorithmException {
        this.user = usuario;
        this.nombre = name;
        salt = new byte[16];
        secureRandom.nextBytes(salt);
        // Contrasena protegida (hash): la contrasena nunca se guarda en texto: se guarda el hash SHA-256 con una sal aleatoria por usuario.
        this.pass = Autentificacion.hash(pass, salt);
        this.fechaReg = new Date();
        this.lastDate = new Date();
        this.avatar = avatar;
    }

    public boolean validPass(String pass) throws NoSuchAlgorithmException {
        return Autentificacion.hash(pass, salt).equals(this.pass);
    }
    
    public void setLastDate() {
        this.lastDate = new Date();
    }


    public String getUser() {
        return user;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaReg() {
        return fechaReg;
    }


    public Date getLastDate() {
        return lastDate;
    }


    public String getAvatar() {
        return avatar;
    }

    public byte[] getSalt() {
        return salt;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void cambiarPass(String pass) throws NoSuchAlgorithmException {
        byte[] nuevaSalt = new byte[16];
        SecureRandom random = secureRandom;
        if (random == null) {
            random = new SecureRandom();
            secureRandom = random;
        }
        random.nextBytes(nuevaSalt);
        String nuevoHash = Autentificacion.hash(pass, nuevaSalt);

        this.salt = nuevaSalt;
        this.pass = nuevoHash;
    }
    

    
}
