package jr.cutrope.io;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;

import java.util.HashMap;
import java.util.Map;

public class Imagenes {
    private static final Map<String, Texture> cache = new HashMap<>();

    public static Texture obtener(String ruta) {
        if (cache.containsKey(ruta)) {
            return cache.get(ruta);
        }
        Texture textura = null;
        FileHandle archivo = Gdx.files.internal(ruta);
        if (archivo.exists()) {
            try {
                textura = new Texture(archivo);
                textura.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            } catch (GdxRuntimeException e) {
                Gdx.app.error("Imagenes", e.getMessage());
            }
        }
        cache.put(ruta, textura);
        return textura;
    }

    public static void liberar() {
        for (Texture textura : cache.values()) {
            if (textura != null) {
                textura.dispose();
            }
        }
        cache.clear();
    }
}
