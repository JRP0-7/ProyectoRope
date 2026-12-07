package jr.cutrope.game.Niveles;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.Main;
import jr.cutrope.game.Items.Bicho;
import jr.cutrope.game.Items.Burbuja;
import jr.cutrope.game.Items.Estrella;
import jr.cutrope.game.Items.Pinchos;
import jr.cutrope.game.Partida;

public class Nivel2 extends Nivel{
    public Nivel2(Main juego, Partida partida) {
        super(juego, partida, 2);
    }

    @Override
    protected void construirItems() {
        zona.unirCaramelo(2.0f, 3.8f);
        zona.atarCuerda(1.0f, 5.2f, 10);
        zona.atarCuerda(3.0f, 5.2f, 10);
        zona.agregarItem(new Pinchos(new Vector2(2.0f, 2.6f), 1.4f, 0.25f, Pinchos.Lado.ARRIBA));
        zona.agregarItem(new Pinchos(new Vector2(0.2f, 4.0f), 0.25f, 1.6f, Pinchos.Lado.DERECHA));
        zona.agregarItem(new Estrella(new Vector2(3.0f, 3.5f)));
        zona.agregarItem(new Estrella(new Vector2(3.5f, 5.8f)));
        zona.agregarItem(new Burbuja(new Vector2(3.6f, 3.7f)));
        zona.agregarItem(new Bicho(new Vector2(3.5f, 6.9f)));
    }

    @Override
    protected int getTotalEstrellas() {
        return 2;
    }
}
