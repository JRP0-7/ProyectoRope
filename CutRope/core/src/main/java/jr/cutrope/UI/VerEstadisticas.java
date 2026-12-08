package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.io.Musicas;
import jr.cutrope.data.Estadisticas;
import jr.cutrope.data.Jugada;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class VerEstadisticas extends ScreenBase {
    public VerEstadisticas(Main juego) {
        super(juego);
    }

    private String duracion(long segundos) {
        return (segundos / 60) + " min " + (segundos % 60) + " s";
    }

    private void fila(Table tabla, Skin skin, String nombre, String valor) {
        tabla.add(new Label(nombre, skin)).right().pad(4).padRight(12);
        tabla.add(new Label(valor, skin)).left().row();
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
        Estadisticas est = juego.getPm().cargarEstadisticas(juego.getPerfilActual().getUser());
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM HH:mm");

        Label lblTitulo = new Label(Texto.ESTADISTICAS.get(), skin, "big");

        Table datos = new Table();
        fila(datos, skin, Texto.PARTIDAS_JUGADAS.get(), String.valueOf(est.getPartidasJugadas()));
        fila(datos, skin, Texto.NIVELES_COMPLETADOS.get(), String.valueOf(est.getNivelesCompletados()));
        fila(datos, skin, Texto.TIEMPO_TOTAL.get(), duracion(est.getTiempoTotal()));
        fila(datos, skin, Texto.PUNTAJE_GENERAL.get(), String.valueOf(est.getPuntajeGeneral()));
        for (int n = 1; n <= Estadisticas.NIVELES; n++) {
            fila(datos, skin, Texto.PROMEDIO_NIVEL.get() + " " + n,
                est.getPromedio(n) == 0 ? "-" : duracion(est.getPromedio(n)));
        }

        Table lista = new Table();
        ArrayList<Jugada> jugadas = est.getHistorial();
        if (jugadas.isEmpty()) {
            lista.add(new Label(Texto.SIN_JUGADAS.get(), skin)).pad(6).row();
        }
        for (Jugada j : jugadas) {
            Label linea = new Label(formato.format(j.getFecha())
                + "  " + Texto.NIVEL.get() + " " + j.getNivel()
                + "  " + (j.isGano() ? Texto.GANADO.get() : Texto.PERDIDO.get())
                + "  " + j.getPuntaje() + " pts  " + j.getSegundos() + " s", skin);
            linea.setFontScale(0.8f);
            linea.setColor(j.isGano() ? VERDE : SALMON);
            lista.add(linea).left().pad(3).row();
        }
        ScrollPane historial = new ScrollPane(lista, skin);
        historial.setFadeScrollBars(false);

        TextButton btnVolver = new TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.add(lblTitulo).padBottom(14).row();
        tabla.add(datos).row();
        tabla.add(new Label(Texto.HISTORIAL.get(), skin)).padTop(14).row();
        tabla.add(historial).width(370).height(180).row();
        tabla.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(14).row();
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
