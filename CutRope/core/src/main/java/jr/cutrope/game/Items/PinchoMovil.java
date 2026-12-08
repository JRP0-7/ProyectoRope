package jr.cutrope.game.Items;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.GameZone;

// Herencia (jerarquia): segundo nivel de herencia: GameItems > Pinchos > PinchoMovil.
public class PinchoMovil extends Pinchos{
    private final float minX;
    private final float maxX;
    private float velocidad;

    public PinchoMovil(Vector2 posicion, float ancho, float alto, Lado lado,
                       float minX, float maxX, float velocidad) {
        super(posicion, ancho, alto, lado);
        this.minX = minX;
        this.maxX = maxX;
        this.velocidad = velocidad;
    }

    @Override
    public void actualizar(float delta) {
        posicion.x += velocidad*delta;
        if(posicion.x < minX){
            posicion.x = minX;
            velocidad = Math.abs(velocidad);
        } else if (posicion.x > maxX) {
            posicion.x = maxX;
            velocidad = -Math.abs(velocidad);
        }
    }
}
