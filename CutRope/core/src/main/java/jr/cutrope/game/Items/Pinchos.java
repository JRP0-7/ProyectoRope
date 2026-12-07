package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.Niveles.Nivel;

public class Pinchos extends GameItems{

    public enum Lado {ARRIBA, ABAJO, IZQUIERDA, DERECHA}

    protected final float ancho, alto;
    protected final Lado lado;

    public Pinchos(Vector2 posicion, float ancho, float alto, Lado lado) {
        super(posicion, 0f);
        this.ancho = ancho;
        this.alto = alto;
        this.lado = lado;
    }

    @Override
    public boolean tocar(Vector2 caramelo) {
        float dx = Math.max(Math.abs(caramelo.x - posicion.x) - ancho / 2, 0);
        float dy = Math.max(Math.abs(caramelo.y - posicion.y) - alto / 2, 0);
        return dx * dx + dy * dy < 0.15f * 0.15f;
    }

    @Override
    public void alTocar(Nivel nivel) {
        nivel.perderVida();
    }

    private void triangulo(ShapeRenderer pincel, float ax, float ay, float bx, float by, float cx, float cy) {
        float mx = (ax + bx + cx) / 3;
        float my = (ay + by + cy) / 3;
        float k = 1.3f;
        pincel.setColor(0.08f, 0.05f, 0.08f, 1f);
        pincel.triangle(mx + (ax - mx) * k, my + (ay - my) * k, mx + (bx - mx) * k, my + (by - my) * k, mx + (cx - mx) * k, my + (cy - my) * k);
        pincel.setColor(0.93f, 0.18f, 0.16f, 1f);
        pincel.triangle(ax, ay, bx, by, cx, cy);
        pincel.setColor(1f, 0.62f, 0.55f, 1f);
        pincel.triangle(ax, ay, (ax + cx) / 2, (ay + cy) / 2, mx, my);
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        float w = ancho * PPM;
        float h = alto * PPM;
        float izq = posicion.x * PPM - w / 2;
        float aba = posicion.y * PPM - h / 2;
        pincel.setColor(0.97f, 0.97f, 0.97f, 1f);
        pincel.rect(izq - 2, aba - 2, w + 4, h + 4);
        pincel.setColor(0.17f, 0.15f, 0.22f, 1f);
        pincel.rect(izq, aba, w, h);
        boolean horizontal = lado == Lado.ARRIBA || lado == Lado.ABAJO;
        float largo = horizontal ? w : h;
        float largoPunta = 18f;
        for (float i = 0; i + 22 <= largo; i += 22) {
            if (horizontal) {
                float base = lado == Lado.ARRIBA ? aba + h : aba;
                float punta = lado == Lado.ARRIBA ? base + largoPunta : base - largoPunta;
                triangulo(pincel, izq + i, base, izq + i + 22, base, izq + i + 11, punta);
            } else {
                float base = lado == Lado.DERECHA ? izq + w : izq;
                float punta = lado == Lado.DERECHA ? base + largoPunta : base - largoPunta;
                triangulo(pincel, base, aba + i, base, aba + i + 22, punta, aba + i + 11);
            }
        }
    }
}
