package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.io.Musicas;
import jr.cutrope.data.EntradaRanking;

import java.util.ArrayList;

public class VerRanking extends ScreenBase {
    private static final int MAXIMO = 10;

    public VerRanking(Main juego) {
        super(juego);
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_estadisticas.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        juego.getMusica().cambiar(Musicas.RANKING);
        Skin skin = juego.getSkin();
        String actual = juego.getPerfilActual().getUser();
        ArrayList<EntradaRanking> top = juego.getPm().ranking(MAXIMO);

        Label lblTitulo = new Label(Texto.RANKING.get(), skin, "big");

        Table lista = new Table();
        if (top.isEmpty()) {
            lista.add(new Label(Texto.SIN_RANKING.get(), skin)).pad(6).row();
        }
        for (int i = 0; i < top.size(); i++) {
            EntradaRanking e = top.get(i);
            Color color = e.getUsuario().equals(actual) ? VERDE : Color.WHITE;
            Label pos = new Label((i + 1) + ".", skin);
            Label nombre = new Label(e.getUsuario(), skin);
            Label puntos = new Label(e.getPuntaje() + " pts", skin);
            pos.setColor(color);
            nombre.setColor(color);
            puntos.setColor(color);
            lista.add(pos).right().padRight(12).pad(4);
            lista.add(nombre).left().width(200).pad(4);
            lista.add(puntos).right().pad(4).row();
        }

        TextButton btnVolver = new TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.add(lblTitulo).padBottom(20).row();
        tabla.add(lista).row();
        tabla.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(20).row();
        escenario.addActor(tabla);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }
}
