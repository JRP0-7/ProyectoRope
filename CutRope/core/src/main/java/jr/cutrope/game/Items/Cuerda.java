package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.joints.RevoluteJointDef;

public class Cuerda {
    private final World mundo;
    private final Vector2 ancla;
    private final Body caramelo;
    private Segmentos inicio;

    public Cuerda(World mundo, Vector2 ancla, Body caramelo, int segmentos) {
        this.mundo = mundo;
        this.ancla = new Vector2(ancla);
        this.caramelo = caramelo;
        BodyDef def = new BodyDef();
        def.position.set(ancla);
        inicio = tejer(mundo.createBody(def), segmentos);
    }

    // Recursivo/recursiva (recursividad): construye la cuerda segmento a segmento. Caso base: faltan == 0 (ultimo segmento, se une al caramelo).
    private Segmentos tejer(Body actual, int faltan) {
        if (faltan == 0) {
            unir(actual, caramelo);
            return new Segmentos(actual, null);
        }
        Vector2 posicion = new Vector2(actual.getPosition()).lerp(caramelo.getPosition(), 1f / (faltan + 1));
        Body proximo = crearCuerpo(mundo, posicion, 0.05f, 2f);
        unir(actual, proximo);
        return new Segmentos(actual, tejer(proximo, faltan - 1));
    }

    private void unir(Body a, Body b) {
        Vector2 medio = new Vector2(a.getPosition()).add(b.getPosition()).scl(0.5f);
        RevoluteJointDef union = new RevoluteJointDef();
        union.initialize(a, b, medio);
        mundo.createJoint(union);
    }

    public static Body crearCuerpo(World mundo, Vector2 posicion, float radio, float densidad) {
        BodyDef def = new BodyDef();
        def.type = BodyDef.BodyType.DynamicBody;
        def.position.set(posicion);
        def.linearDamping = 0.05f;
        Body cuerpo = mundo.createBody(def);
        CircleShape forma = new CircleShape();
        forma.setRadius(radio);
        FixtureDef fixture = new FixtureDef();
        fixture.shape = forma;
        fixture.density = densidad;
        fixture.isSensor = true;
        cuerpo.createFixture(fixture);
        forma.dispose();
        return cuerpo;
    }

    public boolean cortar(Vector2 desde, Vector2 hasta) {
        if (inicio == null || !inicio.cruza(desde, hasta, caramelo)) {
            return false;
        }
        inicio.destruir(mundo);
        inicio = null;
        return true;
    }

    public void flotar(float gravedad){
        if(inicio!=null){
            inicio.flotar(gravedad);
        }
    }

    public void dibujar(ShapeRenderer pincel) {
        if (inicio != null) {
            pincel.setColor(0.55f, 0.35f, 0.17f, 1f);
            inicio.dibujar(pincel, caramelo);
        }
        pincel.setColor(0.2f, 0.2f, 0.2f, 1f);
        pincel.circle(ancla.x * GameItems.PPM, ancla.y * GameItems.PPM, 8f);
    }
}
