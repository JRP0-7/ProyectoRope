package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import jr.cutrope.error.CreationErrorException;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import jr.cutrope.Main;

public class ConfigAvatar extends ScreenBase {
    private static final int TOTAL = 7;
    private static final int POR_FILA = 4;
    private static final float APAGADO = 0.35f;

    private final Texture[] texturas = new Texture[TOTAL];
    private final Image[] galeria = new Image[TOTAL];
    private Texture texActual;
    private Image vista;
    private Label lblDato;
    private TextButton btnGuardar;
    private TextButton btnVolver;
    private int elegido = -1;

    public ConfigAvatar(Main juego) {
        super(juego);
    }

    public static String ruta(int indice) {
        return "avatares/avatar" + (indice + 1) + ".png";
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_config.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        Skin skin = juego.getSkin();
        String actual = juego.getPerfilActual().getAvatar();

        Label lblTitulo = new Label(Texto.AVATAR.get(), skin, "big");

        texActual = new Texture(actual);
        vista = new Image(texActual);

        Table rejilla = new Table();
        for (int i = 0; i < TOTAL; i++) {
            texturas[i] = new Texture(ruta(i));
            galeria[i] = new Image(texturas[i]);
            if (ruta(i).equals(actual)) {
                elegido = i;
            }
            galeria[i].setColor(1, 1, 1, i == elegido ? 1f : APAGADO);
            final int idx = i;
            galeria[i].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    resaltar(idx);
                }
            });
            rejilla.add(galeria[i]).size(72).pad(8);
            if ((i + 1) % POR_FILA == 0) {
                rejilla.row();
            }
        }

        lblDato = new Label("", skin);
        btnGuardar = new TextButton(Texto.CONFIRMAR_AVATAR.get(), skin, "small");
        btnGuardar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                confirmar();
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
        tabla.add(lblTitulo).padBottom(16).row();
        tabla.add(new Label(Texto.VISTA_PREVIA.get(), skin)).row();
        tabla.add(vista).size(120).pad(10).row();
        tabla.add(rejilla).padTop(10).row();
        tabla.add(lblDato).padTop(8).row();
        tabla.add(btnGuardar).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(12).row();
        tabla.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(8).row();
        escenario.addActor(tabla);
    }

    private void resaltar(int indice) {
        elegido = indice;
        for (int i = 0; i < TOTAL; i++) {
            galeria[i].setColor(1, 1, 1, i == elegido ? 1f : APAGADO);
        }
        vista.setDrawable(galeria[indice].getDrawable());
        lblDato.setText("");
    }

    private void confirmar() {
        if (elegido == -1) {
            lblDato.setColor(ROJO);
            lblDato.setText(Texto.ELIGE_AVATAR.get());
            return;
        }
        juego.getPerfilActual().setAvatar(ruta(elegido));
        try {
            juego.getPm().guardarPerfil(juego.getPerfilActual());
        } catch (CreationErrorException e) {
            lblDato.setColor(ROJO);
            lblDato.setText(e.getMessage());
            return;
        }
        lblDato.setColor(VERDE);
        lblDato.setText(Texto.AVATAR_GUARDADO.get());
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }

    @Override
    public void hide() {
        super.hide();
        if (texActual != null) {
            texActual.dispose();
        }
        for (Texture t : texturas) {
            if (t != null) {
                t.dispose();
            }
        }
    }
}
