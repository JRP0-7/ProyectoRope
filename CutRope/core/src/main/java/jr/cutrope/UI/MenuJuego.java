package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.data.Estadisticas;
import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.FullSpacesException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.game.GameManager;
import jr.cutrope.game.Partida;

public class MenuJuego extends ScreenBase{
    Label lblMensaje;
    TextButton btnVolver;
    TextButton btnContinuar;
    TextButton btnNewGame;
    TextButton btnEliminar;

    public MenuJuego(Main juego) {
        super(juego);
    }

    @Override
    public void show() {
        super.iniciarStage();
        juego.getMusica().cambiar(juego.getPreferencias().getMusicMenu());

        Skin skin = juego.getSkin();
        Table tablaInicio = new Table();
        tablaInicio.setFillParent(true);

        GameManager gm;
        try {
            gm = new GameManager(juego.getPerfilActual().getUser());
        } catch (UserDataErrorException e) {
            throw new RuntimeException(e);
        }

        btnNewGame = new  TextButton(Texto.NUEVA_PARTIDA.get(), skin, "small");
        btnNewGame.addListener(new  ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                try {
                    Partida partida = gm.crearPartida();
                    String usuario = juego.getPerfilActual().getUser();
                    Estadisticas est = juego.getPm().cargarEstadisticas(usuario);
                    est.nuevaPartida();
                    juego.getPm().guardarEstadisticas(usuario, est);
                    juego.getScreenNavigator().avanzar(new LevelMap(juego, partida));
                } catch (FullSpacesException e) {
                    lblMensaje.setText(Texto.ESPACIOS_LLENOS.get());
                    Dialog oferta = new Dialog(Texto.ESPACIOS_LLENOS.get(), skin) {
                        @Override
                        protected void result(Object object) {
                            if (Boolean.TRUE.equals(object)) {
                                juego.getScreenNavigator().avanzar(new ListadoPartidas(juego, 1));
                            }
                        }
                    };
                    oferta.text(Texto.OFRECER_ELIMINAR.get(), skin.get("black", Label.LabelStyle.class));
                    oferta.getContentTable().pad(15);
                    oferta.button(new TextButton(Texto.SI.get(), skin, "small"), true);
                    oferta.button(new TextButton(Texto.NO.get(), skin, "small"), false);
                    oferta.show(escenario);
                } catch (ArchivoCorruptoException | CreationErrorException e) {
                    lblMensaje.setText(e.getMessage());
                }
            }
        });

        btnContinuar = new  TextButton(Texto.CONTINUAR.get(), skin, "small");
        btnContinuar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ListadoPartidas((juego), 0));
            }
        });

        btnVolver = new  TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        btnEliminar = new   TextButton(Texto.ELIMINAR.get(), skin, "small");
        btnEliminar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new ListadoPartidas(juego, 1));
            }
        });

        lblMensaje = new Label("", skin);
        lblMensaje.setWrap(true);

        tablaInicio.add(btnNewGame).width(ANCHO_BOTON).height(ALTO_BOTON).padTop(60).colspan(2).row();
        tablaInicio.add(btnContinuar).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnEliminar).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(lblMensaje).colspan(2).height(60).width(300).row();
        escenario.addActor(tablaInicio);


    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }
}
