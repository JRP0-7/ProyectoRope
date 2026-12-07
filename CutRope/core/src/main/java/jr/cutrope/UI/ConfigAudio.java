package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import jr.cutrope.Main;
import jr.cutrope.data.Preferencias;
import jr.cutrope.data.ProfileManager;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.io.Musicas;

public class ConfigAudio extends ScreenBase {
    private Slider sldMusica;
    private Slider sldEfectos;
    private CheckBox chkMusica;
    private CheckBox chkEfectos;
    private CheckBox chkMute;
    private SelectBox<Musicas> selMenu;
    private SelectBox<Musicas> selMapa;
    private TextButton btnGuardar;
    private TextButton btnCancelar;
    private Label lblDato;

    public ConfigAudio(Main juego) {
        super(juego);
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_config.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        Skin skin = juego.getSkin();
        Preferencias p = juego.getPreferencias();
        String usuario = juego.getPerfilActual().getUser();

        Label lblTitulo = new Label(Texto.AUDIO.get(), skin, "big");

        sldMusica = new Slider(0, 100, 1, false, skin);
        sldMusica.setValue(p.getVolMusica());
        sldMusica.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setVolMusica((int ) sldMusica.getValue());
                juego.aplicarPreferencias();
            }
        });
        sldEfectos = new Slider(0, 100, 1, false, skin);
        sldEfectos.setValue(p.getVolEfectos());
        sldEfectos.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setVolEfectos((int ) sldEfectos.getValue());
                juego.aplicarPreferencias();
            }
        });

        chkMusica = new CheckBox(" " + Texto.MUSICA.get(), skin);
        chkMusica.setChecked(p.isMusica());
        chkMusica.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setMusica(chkMusica.isChecked());
                juego.aplicarPreferencias();
            }
        });

        chkEfectos = new CheckBox(" " + Texto.EFECTOS.get(), skin);
        chkEfectos.setChecked(p.isEfectos());
        chkEfectos.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setEfectos(chkEfectos.isChecked());
                juego.aplicarPreferencias();
            }
        });

        chkMute = new CheckBox(" " + Texto.SILENCIAR.get(), skin);
        chkMute.setChecked(p.isMute());
        chkMute.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setMute(chkMute.isChecked());
                juego.aplicarPreferencias();
            }
        });

        selMenu = new SelectBox<>(skin);
        selMenu.setItems(Musicas.MENU1, Musicas.MENU2, Musicas.MENU3, Musicas.MENU4);
        selMenu.setSelected(p.getMusicMenu());
        selMenu.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setMusicMenu(selMenu.getSelected());
                juego.getMusica().cambiar(selMenu.getSelected());
            }
        });

        selMapa = new SelectBox<>(skin);
        selMapa.setItems(Musicas.GAME1, Musicas.GAME2, Musicas.GAME3, Musicas.GAME4);
        selMapa.setSelected(p.getMusicGame());
        selMapa.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setMusicGame(selMapa.getSelected());
                juego.getMusica().cambiar(selMapa.getSelected());
            }
        });

        btnGuardar = new TextButton(Texto.GUARDAR.get(), skin, "small");
        btnGuardar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                try {
                    juego.getPm().guardarPreferencias(usuario, p);
                    lblDato.setColor(VERDE);
                    lblDato.setText(Texto.GUARDADO.get());
                } catch (CreationErrorException e) {
                    lblDato.setText(e.getMessage());
                    return;
                }
                juego.getMusica().cambiar(p.getMusicMenu());
            }
        });
        btnCancelar = new TextButton(Texto.CANCELAR.get(), skin, "small");
        btnCancelar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.setPreferencias(juego.getPm().cargarPreferencias(usuario));
                juego.aplicarPreferencias();
                juego.getMusica().cambiar(juego.getPreferencias().getMusicMenu());
                juego.getScreenNavigator().regresar();
            }
        });
        lblDato = new Label("", skin);

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.add(lblTitulo).colspan(2).padBottom(24).row();

        tabla.add(new Label(Texto.VOL_MUSICA.get(), skin)).right().padRight(16).pad(8);
        tabla.add(sldMusica).width(220).left().row();
        tabla.add(new Label(Texto.VOL_EFECTOS.get(), skin)).right().padRight(16).pad(8);
        tabla.add(sldEfectos).width(220).left().row();

        tabla.add(chkMusica).left().colspan(2).padLeft(60).pad(6).row();
        tabla.add(chkEfectos).left().colspan(2).padLeft(60).pad(6).row();
        tabla.add(chkMute).left().colspan(2).padLeft(60).pad(6).row();

        tabla.add(new Label(Texto.MUSICA_MENU.get(), skin)).right().padRight(16).pad(8).padTop(18);
        tabla.add(selMenu).width(220).left().padTop(18).row();
        tabla.add(new Label(Texto.MUSICA_MAPA.get(), skin)).right().padRight(16).pad(8);
        tabla.add(selMapa).width(220).left().row();

        tabla.add(lblDato).colspan(2).padTop(10).row();
        tabla.add(btnGuardar).colspan(2).width(240).height(50).padTop(16).row();
        tabla.add(btnCancelar).colspan(2).width(240).height(50).padTop(8).row();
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
