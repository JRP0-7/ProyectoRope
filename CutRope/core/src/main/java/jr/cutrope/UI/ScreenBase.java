package jr.cutrope.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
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
                    if (usarTextoOscuro()) {
                        pintarTextos(getRoot());
                    }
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

    protected static final float ANCHO_BOTON = 260f;
    protected static final float ALTO_BOTON = 44f;
    protected static final float ANCHO_BOTON_PAR = 170f;
    protected static final Color ROJO = new Color(0.68f, 0.10f, 0.07f, 1f);
    protected static final Color VERDE = new Color(0.13f, 0.40f, 0.08f, 1f);
    protected static final Color SALMON = new Color(0.62f, 0.22f, 0.12f, 1f);

    private int margenAplicado;

    protected boolean usarTextoOscuro() {
        return true;
    }

    protected float margenSuperior() {
        String ruta = rutaFondo();
        if ("imagenes/fondo_menu.png".equals(ruta)) {
            return 0.35f;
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
            return 0.16f;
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

    private void pintarTextos(Actor actor) {
        if (actor instanceof Window) {
            return;
        }
        if (actor instanceof Label) {
            pintar((Label) actor);
            return;
        }
        if (actor instanceof CheckBox) {
            CheckBox casilla = (CheckBox) actor;
            if (!Tema.CAFE.equals(casilla.getStyle().fontColor)) {
                CheckBox.CheckBoxStyle estilo = new CheckBox.CheckBoxStyle(casilla.getStyle());
                estilo.fontColor = Tema.CAFE;
                casilla.setStyle(estilo);
            }
            return;
        }
        if (actor instanceof Button || actor instanceof SelectBox || actor instanceof TextField) {
            return;
        }
        if (actor instanceof Group) {
            for (Actor hijo : ((Group) actor).getChildren()) {
                pintarTextos(hijo);
            }
        }
    }

    private void pintar(Label etiqueta) {
        Color color = Color.WHITE.equals(etiqueta.getColor()) ? Tema.CAFE : Color.WHITE;
        if (!color.equals(etiqueta.getStyle().fontColor)) {
            Label.LabelStyle estilo = new Label.LabelStyle(etiqueta.getStyle());
            estilo.fontColor = color;
            etiqueta.setStyle(estilo);
        }
    }

    protected String rutaFondo() {
        return "imagenes/fondo_menu.png";
    }

    protected void ponerFondo() {
        fondo = null;
        margenAplicado = 0;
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
        }
    }

    @Override
    public void dispose() {

    }
}
