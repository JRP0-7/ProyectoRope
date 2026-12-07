package jr.cutrope.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import jr.cutrope.Main;
import jr.cutrope.game.Efectos;
import jr.cutrope.io.Imagenes;

// Herencia: clase base de todas las pantallas (login, menus, config, mapa y niveles). Pone fondo, sonido de clic y liberacion de recursos.

public abstract class ScreenBase implements Screen {
    protected Main juego;
    protected Stage escenario;
    private Image fondo;

    public ScreenBase(Main juego) {
        this.juego=juego;
    }

    protected void iniciarStage(){
        escenario= new Stage(new ScreenViewport()) {
            @Override
            public void draw() {
                if (fondo != null) {
                    ajustarMargenes();
                    respaldarTextos(getRoot());
                }
                super.draw();
            }
        };
        Gdx.input.setInputProcessor(escenario);
        escenario.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (actor instanceof Button) {
                    juego.getAudio().reproducir(Efectos.CLIC);
                }
            }
        });
        ponerFondo();
    }

    protected static final Color ROJO = new Color(1f, 0.35f, 0.3f, 1f);
    protected static final Color VERDE = new Color(0.45f, 1f, 0.45f, 1f);
    protected static final Color SALMON = new Color(1f, 0.6f, 0.55f, 1f);

    private int margenAplicado;

    protected float margenSuperior() {
        String ruta = rutaFondo();
        if ("imagenes/fondo_menu.png".equals(ruta)) {
            return 0.37f;
        }
        if ("imagenes/fondo_estadisticas.png".equals(ruta)) {
            return 0.09f;
        }
        if ("imagenes/fondo_config.png".equals(ruta)) {
            return 0.17f;
        }
        return 0f;
    }

    protected float margenInferior() {
        String ruta = rutaFondo();
        if ("imagenes/fondo_menu.png".equals(ruta)) {
            return 0.06f;
        }
        if ("imagenes/fondo_estadisticas.png".equals(ruta)) {
            return 0.07f;
        }
        if ("imagenes/fondo_config.png".equals(ruta)) {
            return 0.17f;
        }
        return 0f;
    }

    private void ajustarMargenes() {
        float alto = escenario.getHeight();
        int clave = (int) alto * 31 + escenario.getRoot().getChildren().size;
        if (clave == margenAplicado) {
            return;
        }
        margenAplicado = clave;
        for (Actor actor : escenario.getRoot().getChildren()) {
            if (actor instanceof Table && !(actor instanceof Window)) {
                ((Table) actor).padTop(alto * margenSuperior()).padBottom(alto * margenInferior());
            }
        }
    }

    private void respaldarTextos(Actor actor) {
        if (actor instanceof Window) {
            return;
        }
        if (actor instanceof Label) {
            respaldar((Label) actor);
            return;
        }
        if (actor instanceof CheckBox) {
            respaldar(((CheckBox) actor).getLabel());
            return;
        }
        if (actor instanceof Button) {
            return;
        }
        if (actor instanceof Group) {
            for (Actor hijo : ((Group) actor).getChildren()) {
                respaldarTextos(hijo);
            }
        }
    }

    private void respaldar(Label etiqueta) {
        Drawable actual = etiqueta.getStyle().background;
        boolean vacio = etiqueta.getText().length() == 0;
        if (actual != null && actual != respaldoTexto) {
            return;
        }
        if (vacio) {
            if (actual != null) {
                Label.LabelStyle sin = new Label.LabelStyle(etiqueta.getStyle());
                sin.background = null;
                etiqueta.setStyle(sin);
            }
            return;
        }
        if (actual != null) {
            return;
        }
        if (respaldoTexto == null) {
            Pixmap punto = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            punto.setColor(0f, 0f, 0f, 0.6f);
            punto.fill();
            texRespaldo = new Texture(punto);
            punto.dispose();
            TextureRegionDrawable dibujo = new TextureRegionDrawable(new TextureRegion(texRespaldo));
            dibujo.setLeftWidth(6f);
            dibujo.setRightWidth(6f);
            dibujo.setTopHeight(2f);
            dibujo.setBottomHeight(2f);
            respaldoTexto = dibujo;
        }
        Label.LabelStyle estilo = new Label.LabelStyle(etiqueta.getStyle());
        estilo.background = respaldoTexto;
        etiqueta.setStyle(estilo);
    }

    private Drawable respaldoTexto;
    private Texture texRespaldo;

    protected String rutaFondo() {
        return "imagenes/fondo_menu.png";
    }

    protected void ponerFondo() {
        fondo = null;
        String ruta = rutaFondo();
        Texture textura = ruta == null ? null : Imagenes.obtener(ruta);
        if (textura == null) {
            return;
        }
        fondo = new Image(textura);
        fondo.setTouchable(Touchable.disabled);
        fondo.setSize(escenario.getWidth(), escenario.getHeight());
        escenario.getRoot().addActorAt(0, fondo);
    }

    @Override
    public void resize(int width, int height){
        escenario.getViewport().update(width, height, true);
        if (fondo != null) {
            fondo.setSize(escenario.getWidth(), escenario.getHeight());
        }
    };

    @Override
    public void pause() {};

    @Override
    public void resume(){};

    @Override
    public void hide() {
        if(this.escenario!=null){
            escenario.dispose();
            escenario=null;
            if (texRespaldo != null) {
                texRespaldo.dispose();
                texRespaldo = null;
                respaldoTexto = null;
            }
        }
    }

    @Override
    public void dispose() {

    }
}
