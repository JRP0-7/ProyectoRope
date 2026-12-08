package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import jr.cutrope.Main;
import jr.cutrope.data.Preferencias;
import jr.cutrope.io.Musicas;

public class MenuPrincipal extends ScreenBase{
    private Texture texAvatar;

    public MenuPrincipal(Main juego){
        super(juego);
    }

    @Override
    public void show() {
        super.iniciarStage();

        Skin skin= juego.getSkin();
        texAvatar = new Texture(juego.getPerfilActual().getAvatar());
        juego.getMusica().cambiar(juego.getPreferencias().getMusicMenu());


        Table tablaInicio= new Table();
        tablaInicio.setFillParent(true);

        Label  lblUsuario = new Label(juego.getPerfilActual().getUser(), skin);
        lblUsuario.setWrap(true);
        lblUsuario.setAlignment(Align.center);

        Image fotoPerfil = new Image(texAvatar);

        TextButton btnJugar = new  TextButton(Texto.JUGAR.get(), skin, "small");
        btnJugar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new MenuJuego(juego));
            }
        });


        TextButton btnEstadisticas = new TextButton(Texto.ESTADISTICAS.get(), skin, "small");
        btnEstadisticas.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new VerEstadisticas(juego));
            }
        });

        TextButton btnRanking = new TextButton(Texto.RANKING.get(), skin, "small");
        btnRanking.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new VerRanking(juego));
            }
        });

        TextButton btnConfiguracion = new TextButton(Texto.CONFIGURACION.get(), skin, "small");
        btnConfiguracion.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new Configuracion(juego));
            }
        });


        TextButton btnCerrar = new TextButton(Texto.CERRAR_SESION.get(), skin, "small");
        btnCerrar.addListener(new ChangeListener(){
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.setPerfilActual(null);
                juego.setPreferencias(new Preferencias());
                juego.aplicarPreferencias();
                juego.getScreenNavigator().reiniciar(new Login(juego));
            }
        });

        TextButton btnSalir = new  TextButton(Texto.SALIR.get(), skin, "secundario");
        btnSalir.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Gdx.app.exit();
            }
        });

        tablaInicio.add(lblUsuario).width(ANCHO_BOTON).colspan(2).row();
        tablaInicio.add(fotoPerfil).height(60).width(60).colspan(2).row();
        tablaInicio.add(btnJugar).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnEstadisticas).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnRanking).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnConfiguracion).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnCerrar).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();
        tablaInicio.add(btnSalir).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).row();

        escenario.addActor(tablaInicio);

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0,0,0,0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }

    @Override
    public void hide() {
        super.hide();
        if(texAvatar!=null) texAvatar.dispose();
    }
}
