package jr.cutrope.game.Niveles;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.Main;
import jr.cutrope.game.Items.*;
import jr.cutrope.game.Partida;

public class Nivel1 extends Nivel {

    public Nivel1(Main juego, Partida partida) {
        super(juego, partida, 1);
    }

    @Override
    protected void construirItems() {
        zona.unirCaramelo(2.9f, 5.3f);
        zona.atarCuerda(2.25f, 7.4f, 10);
        zona.agregarItem(new Estrella(new Vector2(2.25f, 3.6f)));
        zona.agregarItem(new Bicho(new Vector2(2.25f, 1.2f)));
    }

    @Override
    protected int getTotalEstrellas() {
        return 1;
    }
}
