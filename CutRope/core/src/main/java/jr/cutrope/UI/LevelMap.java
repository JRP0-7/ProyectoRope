package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.game.Niveles.*;
import jr.cutrope.game.EstadoLevel;
import jr.cutrope.game.Partida;

public class LevelMap extends ScreenBase{
    private static final float[][] CENTROS = {
        {0.296f, 0.284f},
        {0.706f, 0.404f},
        {0.303f, 0.529f},
        {0.706f, 0.670f},
        {0.306f, 0.800f}
    };
    private static final float ANCHO_NIVEL = 130f;
    private static final float ALTO_NIVEL = 80f;
    private static final float ANCHO_VOLVER = 200f;

    private Partida partida;
    private final TextButton[] botones = new TextButton[CENTROS.length];
    private TextButton btnVolver;

    public LevelMap(Main juego, Partida partida) {
        super(juego);
        this.partida = partida;
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_mapa.png";
    }

    @Override
    public void show() {
        super.iniciarStage();

        Skin skin = juego.getSkin();
        juego.getMusica().cambiar(juego.getPreferencias().getMusicGame());

        for (int i = 0; i < CENTROS.length; i++) {
            EstadoLevel estado = partida.getEstado()[i];
            String texto = Texto.NIVEL.get() + " " + (i+1);
            if(estado == EstadoLevel.COMPLETADO){
                texto+="\n" + Texto.ESTRELLAS.get() + ": " + partida.getEstrellas()[i];
            }

            TextButton btnNivel = new TextButton(texto, skin, "small");
            final int nivel = i;
            btnNivel.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    juego.getScreenNavigator().avanzar(Listado.values()[nivel].crear(juego, partida));
                }
            });
            if(estado == EstadoLevel.BLOQUEADO){
                btnNivel.setDisabled(true);
                btnNivel.setColor(Color.GRAY);
            }
            btnNivel.setSize(ANCHO_NIVEL, ALTO_NIVEL);
            botones[i] = btnNivel;
            escenario.addActor(btnNivel);
        }

        btnVolver = new TextButton(Texto.VOLVER_MENU.get(), skin, "secundario");
        btnVolver.setWidth(ANCHO_VOLVER);
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });
        escenario.addActor(btnVolver);

        posicionar();
    }

    private void posicionar() {
        float ancho = escenario.getWidth();
        float alto = escenario.getHeight();
        for (int i = 0; i < botones.length; i++) {
            botones[i].setPosition(CENTROS[i][0] * ancho - ANCHO_NIVEL / 2, CENTROS[i][1] * alto - ALTO_NIVEL / 2);
        }
        btnVolver.setPosition(ancho / 2 - ANCHO_VOLVER / 2, 12);
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        posicionar();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }
}
