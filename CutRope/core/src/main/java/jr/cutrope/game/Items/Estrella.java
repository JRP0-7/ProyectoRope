package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.Niveles.Nivel;

public class Estrella extends GameItems{
    private boolean tomada;

    public Estrella(Vector2 posicion) {
        super(posicion, 0.35f);
    }

    public boolean getTomada() {
        return tomada;
    }

    public void tomar(){
        tomada = true;
    }

    @Override
    public void alTocar(Nivel nivel) {
        if(!tomada){
            tomar();
            nivel.sumarEstrella();
        }
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        if (tomada) {
            return;
        }
        float cx = posicion.x * PPM;
        float cy = posicion.y * PPM;
        for (int pasada = 0; pasada < 3; pasada++) {
            float escala = pasada == 0 ? 1.45f : pasada == 1 ? 1.25f : 1f;
            if (pasada == 0) {
                pincel.setColor(0.08f, 0.05f, 0.08f, 1f);
            } else if (pasada == 1) {
                pincel.setColor(1f, 1f, 1f, 1f);
            } else {
                pincel.setColor(1f, 0.82f, 0.2f, 1f);
            }
            for (int i = 0; i < 10; i++) {
                float r1 = (i % 2 == 0 ? 16f : 7f) * escala;
                float r2 = (i % 2 == 0 ? 7f : 16f) * escala;
                double a1 = Math.PI / 2 + i * Math.PI / 5;
                double a2 = Math.PI / 2 + (i + 1) * Math.PI / 5;
                pincel.triangle(cx, cy,
                    cx + r1 * (float) Math.cos(a1), cy + r1 * (float) Math.sin(a1),
                    cx + r2 * (float) Math.cos(a2), cy + r2 * (float) Math.sin(a2));
            }
        }
    }
}
