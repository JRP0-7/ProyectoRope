package jr.cutrope.game.Niveles;

import com.badlogic.gdx.math.Vector2;
import jr.cutrope.Main;
import jr.cutrope.game.Items.*;
import jr.cutrope.game.Partida;

public class Nivel4 extends Nivel{
    public Nivel4(Main juego, Partida partida) {
        super(juego, partida, 4);
    }

    @Override
    protected void construirItems() {
        zona.unirCaramelo(1.0f, 5.0f);
        zona.atarCuerda(0.3f, 6.6f, 10);
        zona.atarCuerda(1.7f, 6.6f, 10);
        zona.agregarItem(new Pinchos(new Vector2(2.25f, 7.95f), 4.5f, 0.2f, Pinchos.Lado.ABAJO));
        zona.agregarItem(new Pinchos(new Vector2(2.25f, 0.1f), 4.5f, 0.2f, Pinchos.Lado.ARRIBA));
        zona.agregarItem(new PinchoMovil(new Vector2(0.8f, 3.0f), 1.0f, 0.25f, Pinchos.Lado.ARRIBA, 0.6f, 3.9f, 0.9f));
        zona.agregarItem(new Burbuja(new Vector2(2.2f, 4.95f)));
        zona.agregarItem(new Estrella(new Vector2(2.2f, 5.7f)));
        zona.agregarItem(new Estrella(new Vector2(2.2f, 6.5f)));
        zona.agregarItem(new Estrella(new Vector2(2.2f, 7.2f)));
        zona.agregarItem(new Bicho(new Vector2(2.7f, 1.5f)));
    }

    @Override
    protected int getTotalEstrellas() {
        return 3;
    }
}
