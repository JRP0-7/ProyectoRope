package jr.cutrope.game.Niveles;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.Main;
import jr.cutrope.game.Items.*;
import jr.cutrope.game.Partida;

public class Nivel5 extends Nivel {
    public Nivel5(Main juego, Partida partida) {
        super(juego, partida, 5);
    }

    @Override
    protected void construirItems() {
        zona.unirCaramelo(0.65f, 1.24f);
        zona.atarCuerda(0.49f, 0.66f, 8);
        zona.armarResorte(0.9f, 2.1f);
        zona.agregarItem(new Burbuja(new Vector2(3.1f, 5.6f)));
        zona.agregarItem(new PinchoMovil(new Vector2(2.6f, 3.8f), 1.1f, 0.25f, Pinchos.Lado.ARRIBA, 2.6f, 3.9f, 0.8f));
        zona.agregarItem(new PinchoMovil(new Vector2(3.9f, 2.7f), 1.0f, 0.25f, Pinchos.Lado.ARRIBA, 1.5f, 3.9f, -0.6f));
        zona.agregarItem(new Estrella(new Vector2(1.77f, 4.16f)));
        zona.agregarItem(new Estrella(new Vector2(2.32f, 5.02f)));
        zona.agregarItem(new Estrella(new Vector2(2.86f, 6.7f)));
        zona.agregarItem(new Bicho(new Vector2(2.9f, 1.6f)));
    }

    @Override
    protected int getTotalEstrellas() {
        return 3;
    }
}
