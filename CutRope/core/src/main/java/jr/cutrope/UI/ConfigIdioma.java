package jr.cutrope.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.data.Preferencias;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.io.Idiomas;
import jr.cutrope.io.Texto;

public class ConfigIdioma extends ScreenBase {
    private SelectBox<Idiomas> selIdioma;
    private Label lblDato;

    public ConfigIdioma(Main juego) {
        super(juego);
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_config.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        construir();
    }

    private void construir() {
        escenario.clear();
        ponerFondo();
        Skin skin = juego.getSkin();
        Preferencias p = juego.getPreferencias();
        String usuario = juego.getPerfilActual().getUser();

        Label lblTitulo = new Label(Texto.IDIOMA.get(), skin, "big");

        selIdioma = new SelectBox<>(skin);
        selIdioma.setItems(Idiomas.values());
        selIdioma.setSelected(p.getIdioma());
        selIdioma.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setIdioma(selIdioma.getSelected());
                juego.aplicarPreferencias();
                construir();
            }
        });

        lblDato = new Label("", skin);

        TextButton btnGuardar = new TextButton(Texto.GUARDAR.get(), skin, "small");
        btnGuardar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                try {
                    juego.getPm().guardarPreferencias(usuario, p);
                } catch (CreationErrorException e) {
                    lblDato.setColor(ROJO);
                    lblDato.setText(e.getMessage());
                    return;
                }
                lblDato.setColor(VERDE);
                lblDato.setText(Texto.GUARDADO.get());
            }
        });

        TextButton btnVolver = new TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.add(lblTitulo).padBottom(24).row();
        tabla.add(selIdioma).width(240).pad(8).row();
        tabla.add(lblDato).padTop(8).row();
        tabla.add(btnGuardar).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(16).row();
        tabla.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(8).row();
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
