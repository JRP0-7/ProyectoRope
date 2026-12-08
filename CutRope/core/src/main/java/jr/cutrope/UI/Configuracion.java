package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import jr.cutrope.Main;
import jr.cutrope.io.Musicas;

public class Configuracion extends ScreenBase {
    private TextButton btnDatos;
    private TextButton btnAvatar;
    private TextButton btnAudio;
    private TextButton btnIdioma;
    private TextButton btnVolver;

    public Configuracion(Main juego) {
        super(juego);
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_config.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        juego.getMusica().cambiar(Musicas.CONFIG);
        Skin skin = juego.getSkin();

        Label lblTitulo = new Label(Texto.CONFIGURACION.get(), skin, "big");

        btnDatos = new TextButton(Texto.DATOS_PERSONALES.get(), skin, "small");
        btnDatos.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ConfigDatos(juego));
            }
        });
        btnAvatar = new TextButton(Texto.AVATAR.get(), skin, "small");
        btnAvatar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ConfigAvatar(juego));
            }
        });
        btnAudio = new TextButton(Texto.AUDIO.get(), skin, "small");
        btnAudio.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ConfigAudio(juego));
            }
        });
        btnIdioma = new TextButton(Texto.IDIOMA.get(), skin, "small");
        btnIdioma.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ConfigIdioma(juego));
            }
        });
        btnVolver = new TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.add(lblTitulo).padBottom(30).row();
        tabla.add(btnDatos).width(ANCHO_BOTON).height(ALTO_BOTON).pad(6).row();
        tabla.add(btnAvatar).width(ANCHO_BOTON).height(ALTO_BOTON).pad(6).row();
        tabla.add(btnAudio).width(ANCHO_BOTON).height(ALTO_BOTON).pad(6).row();
        tabla.add(btnIdioma).width(ANCHO_BOTON).height(ALTO_BOTON).pad(6).row();
        tabla.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(24).row();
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
