package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.io.Musicas;
import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.game.GameManager;
import jr.cutrope.game.Partida;

import java.text.SimpleDateFormat;
import java.util.Arrays;

public class ListadoPartidas extends ScreenBase{
    int accion =0;

    public ListadoPartidas(Main juego, int accion) {
        super(juego);
        this.accion = accion;
    }

    @Override
    protected float margenSuperior() {
        return 0.26f;
    }

    @Override
    protected float margenInferior() {
        return 0.01f;
    }

    @Override
    public void show() {
        super.iniciarStage();
        juego.getMusica().cambiar(Musicas.PARTIDAS);

        Skin skin = juego.getSkin();
        Table tablaInicio = new  Table();
        tablaInicio.setFillParent(true);


        GameManager gm;
        try {
            gm=new GameManager(juego.getPerfilActual().getUser());
        } catch (UserDataErrorException e) {
            throw new RuntimeException(e);
        }

        Label lblTItulo = new Label(Texto.LISTADO_PARTIDAS.get(), skin);
        tablaInicio.add(lblTItulo).row();

        try {
            boolean existenP = false;
            for (Partida p : gm.listarPartidas()){
                if(p == null) continue;
                existenP = true;

                String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(p.getFecha());
                String info = Texto.PARTIDA.get() + " " + p.getEspacio() + "   " + Texto.NIVEL.get() + ": " + p.getNivelAlcanzado()
                    + "\n" + Texto.PUNTOS.get() + ": " + p.getTotalPoints() + "   " + Texto.TIEMPO.get() + ": " + p.getTiempoJugado()
                    + "\n" + Texto.ESTRELLAS.get() + ": " + Arrays.toString(p.getEstrellas())
                    + "\n" + fecha;

                TextButton btnPartida = new TextButton(info, skin, "small");
                btnPartida.addListener(new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
                        if(accion == 1){
                            Dialog mensaje = new Dialog(Texto.CONFIRMAR_ELIMINACION.get(), skin){
                                @Override
                                protected void result(Object object) {
                                    if (Boolean.TRUE.equals(object)) {
                                        gm.eliminarPartida(p.getEspacio());
                                        juego.getScreenNavigator().regresar();
                                    }
                                }
                            };

                            mensaje.text(Texto.ELIMINAR_PARTIDA.get(), skin.get("black", Label.LabelStyle.class));
                            mensaje.getContentTable().pad(15);
                            mensaje.button(new TextButton(Texto.SI.get(), skin, "small"), true);
                            mensaje.button(new TextButton(Texto.NO.get(), skin, "small"), false);

                            mensaje.show(escenario);
                        }
                        else {
                            juego.getScreenNavigator().avanzar(new LevelMap(juego, p));
                        }
                    }
                });
                tablaInicio.add(btnPartida).width(300).height(108).padTop(4).row();
            }
            if(!existenP){
                tablaInicio.add(new  Label(Texto.SIN_PARTIDAS.get(), skin)).row();
            }
        } catch (ArchivoCorruptoException e) {
            tablaInicio.add(new Label(e.getMessage(), skin)).row();
        }

        TextButton btnVolver = new TextButton(Texto.VOLVER_MENU.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });

        tablaInicio.add(btnVolver).width(ANCHO_BOTON).height(ALTO_BOTON).row();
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
