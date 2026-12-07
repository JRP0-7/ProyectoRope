package jr.cutrope.io;

public enum Idiomas {
    ES("Español"),
    EN("English");

    private final String nombre;

    Idiomas(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

