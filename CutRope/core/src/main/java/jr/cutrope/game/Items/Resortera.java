package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.joints.DistanceJointDef;
import jr.cutrope.game.Niveles.Nivel;

public class Resortera extends GameItems{
    private final World mundo;
    private final Body caramelo;
    private Joint union;

    public Resortera(World mundo, Vector2 pivote, Body caramelo) {
        super(pivote, 0f);
        this.mundo = mundo;
        this.caramelo = caramelo;
        BodyDef def = new BodyDef();
        def.position.set(pivote);
        Body base = mundo.createBody(def);
        DistanceJointDef resorte = new DistanceJointDef();
        resorte.initialize(base, caramelo, pivote, caramelo.getPosition());
        resorte.length = 0.05f;
        resorte.frequencyHz = 2.6f;
        resorte.dampingRatio = 0.1f;
        union = mundo.createJoint(resorte);
    }

    @Override
    public void observar(Vector2 candy) {
        if(union != null && posicion.dst(candy)<0.35f) {
            mundo.destroyJoint(union);
            union = null;
        }
    }

    @Override
    public boolean tocar(Vector2 candy) {
        return false;
    }

    @Override
    public void alTocar(Nivel nivel) {
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        float x = posicion.x * PPM;
        float y = posicion.y * PPM;
        pincel.setColor(0.45f, 0.28f, 0.12f, 1f);
        pincel.rectLine(x, y, x - 14, y + 34, 8f);
        pincel.rectLine(x, y, x + 14, y + 34, 8f);
        if (union != null) {
            Vector2 c = caramelo.getPosition();
            pincel.setColor(0.8f, 0.2f, 0.2f, 1f);
            pincel.rectLine(x, y, c.x * PPM, c.y * PPM, 5f);
        }
    }
}
