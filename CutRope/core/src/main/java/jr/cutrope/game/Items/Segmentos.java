package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

public class Segmentos {
    private final Body cuerpo;
    private final Segmentos siguiente;


    public Segmentos(Body cuerpo, Segmentos siguiente) {
        this.cuerpo = cuerpo;
        this.siguiente = siguiente;
    }

    private Vector2 extremo(Body fin){
        return siguiente == null ? fin.getPosition() : siguiente.cuerpo.getPosition();
    }

    // Recursivo/recursiva (recursividad): detecta si el corte cruza algun segmento conectado. Caso base: no hay siguiente.
    boolean cruza(Vector2 desde, Vector2 hasta, Body fin){
        if (Intersector.intersectSegments(desde, hasta, cuerpo.getPosition(), extremo(fin), null)) {
            return true;
        }
        return siguiente != null && siguiente.cruza(desde, hasta, fin);
    }

    void dibujar(ShapeRenderer pincel, Body fin){
        Vector2 a= cuerpo.getPosition();
        Vector2 b= extremo(fin);
        float p = GameItems.PPM;
        pincel.rectLine(a.x * p, a.y * p, b.x*p, b.y*p, 4f);
        if(siguiente != null){
            siguiente.dibujar(pincel, fin);
        }
    }

    // Recursivo/recursiva (recursividad): propaga la gravedad de burbuja por toda la cadena de segmentos.
    void flotar(float gravedad){
        cuerpo.setGravityScale(gravedad);
        cuerpo.setLinearDamping(1.5f);
        cuerpo.setAwake(true);
        if(siguiente != null){
            siguiente.flotar(gravedad);
        }
    }

    // Recursivo/recursiva (recursividad): propagacion del corte, destruye los segmentos conectados desde el ultimo hasta el primero.
    void destruir(World mundo){
        if(siguiente!=null){
            siguiente.destruir(mundo);
        }
        mundo.destroyBody(cuerpo);
    }
}
