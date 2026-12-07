package jr.cutrope.game.Niveles;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.Main;
import jr.cutrope.game.Items.Bicho;
import jr.cutrope.game.Items.Estrella;
import jr.cutrope.game.Items.Pinchos;
import jr.cutrope.game.Partida;

public class Nivel3 extends Nivel{

    public Nivel3(Main juego, Partida partida) {
        super(juego, partida, 3);
    }

    @Override
    protected void construirItems() {
        zona.unirCaramelo(1.2f, 5.0f);
        zona.atarCuerda(0.5f, 6.6f, 10);
        zona.atarCuerda(1.9f, 6.6f, 10);
        zona.atarCuerda(3.0f, 6.9f, 10);
        zona.agregarItem(new Pinchos(new Vector2(1.25f, 2.4f), 2.5f, 0.25f, Pinchos.Lado.ARRIBA));
        zona.agregarItem(new Pinchos(new Vector2(4.0f, 2.4f), 1f, 0.25f, Pinchos.Lado.ARRIBA));
        zona.agregarItem(new Estrella(new Vector2(2.3f, 4.5f)));
        zona.agregarItem(new Estrella(new Vector2(3.4f, 4.2f)));
        zona.agregarItem(new Estrella(new Vector2(4.0f, 4.9f)));
        zona.agregarItem(new Bicho(new Vector2(3.0f, 1.5f)));
    }

    @Override
    protected int getTotalEstrellas() {
        return 3;
    }
}
