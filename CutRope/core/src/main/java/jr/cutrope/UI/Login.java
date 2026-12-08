package jr.cutrope.UI;

import jr.cutrope.io.Idiomas;
import jr.cutrope.io.Musicas;
import jr.cutrope.io.Texto;
import java.security.NoSuchAlgorithmException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import jr.cutrope.Main;
import jr.cutrope.data.Perfil;
import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.io.Imagenes;

public class Login extends ScreenBase {
    private Skin skin;
    private Group lienzo;

    public Login(Main juego) {
        super(juego);
    }


    @Override
    protected boolean usarTextoOscuro() {
        return false;
    }

    @Override
    public void show() {
        super.iniciarStage();
        skin = juego.getSkin();
        juego.getMusica().cambiar(Musicas.LOGIN);

        Label titulo = Tema.titulo(skin, "Cut the Rope");
        titulo.setAlignment(Align.center);
        titulo.setBounds(0, 686, 450, 56);

        Image bicho = new Image(Imagenes.obtener("imagenes/personaje.png"));
        bicho.setScaling(Scaling.fit);
        bicho.setBounds(180, 567, 90, 90);

        Label lblDato = Tema.etiqueta(skin, "", Tema.ERROR);
        lblDato.setWrap(true);
        lblDato.setAlignment(Align.center);
        lblDato.setFontScale(0.85f);

        TextField txtUsuario = Tema.campo(skin);

        TextField txtPassword = Tema.campo(skin);
        txtPassword.setPasswordCharacter('*');
        txtPassword.setPasswordMode(true);

        Button btnOjo = new Button(Tema.dibujo("ojo_cerrado"), Tema.dibujo("ojo_cerrado"), Tema.dibujo("ojo"));
        btnOjo.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                txtPassword.setPasswordMode(!btnOjo.isChecked());
            }
        });

        TextButton btnIngresar = Tema.boton(skin, Texto.INGRESAR.get(), "boton_principal", Tema.CREMA);
        btnIngresar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String user = txtUsuario.getText();
                String pass = txtPassword.getText();
                if (user.isEmpty() || pass.isEmpty()) {
                    lblDato.setText(Texto.CAMPOS_VACIOS.get());
                    lblDato.setColor(Color.WHITE);
                    return;
                }
                    Perfil player;
                    try {
                        player = juego.getPm().login(user, pass);
                        juego.setPerfilActual(player);
                        juego.setPreferencias(juego.getPm().cargarPreferencias(player.getUser()));
                        juego.aplicarPreferencias();
                        juego.getScreenNavigator().avanzar(new MenuPrincipal(juego));
                    } catch (NoSuchAlgorithmException e) {
                        lblDato.setText(Texto.ERROR_SISTEMA.get());
                        lblDato.setColor(Color.WHITE);
                        return;
                    } catch (UserDataErrorException | ArchivoCorruptoException | CreationErrorException e) {
                        lblDato.setText(e.getMessage());
                        lblDato.setColor(Color.WHITE);
                        return;
                    }
            }
        });
        TextButton btnCrearC = Tema.boton(skin, Texto.CREAR_CUENTA.get(), "boton_secundario", Tema.CAFE);
        btnCrearC.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new Registro(juego));
            }
        });

        Table formulario = new Table();
        formulario.setBounds(80, 150, 290, 382);
        formulario.top();
        formulario.add(Tema.etiqueta(skin, Texto.USUARIO.get(), Tema.CAFE)).left().padTop(22).padLeft(6).row();
        formulario.add(txtUsuario).size(254, 44).padTop(2).row();
        formulario.add(Tema.etiqueta(skin, Texto.CONTRASENA.get(), Tema.CAFE)).left().padTop(12).padLeft(6).row();
        Table filaPassword = new Table();
        filaPassword.add(txtPassword).size(206, 44);
        filaPassword.add(btnOjo).size(44, 44).padLeft(4);
        formulario.add(filaPassword).padTop(2).row();
        formulario.add(lblDato).width(254).height(56).row();
        formulario.add(btnIngresar).size(250, 60).row();
        formulario.add(btnCrearC).size(220, 46).padTop(12).row();

        Button btnSalir = Tema.icono("salir");
        btnSalir.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Gdx.app.exit();
            }
        });
        btnSalir.setBounds(121, 82, 56, 56);

        Idiomas actual = juego.getPreferencias().getIdioma();
        Button btnIdioma = Tema.icono("boton_idioma");
        btnIdioma.add(new Image(Tema.dibujo("globo"))).size(30, 30).padBottom(4);
        btnIdioma.add(Tema.etiqueta(skin, actual.name(), Tema.CREMA)).padLeft(8).padBottom(4);
        btnIdioma.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Idiomas[] idiomas = Idiomas.values();
                juego.getPreferencias().setIdioma(idiomas[(actual.ordinal() + 1) % idiomas.length]);
                juego.aplicarPreferencias();
                juego.getScreenNavigator().reiniciar(new Login(juego));
            }
        });
        btnIdioma.setBounds(225, 82, 104, 56);

        Label lblCreditos = Tema.etiqueta(skin, Texto.CREDITOS.get(), Tema.CREMA);
        lblCreditos.setWrap(true);
        lblCreditos.setAlignment(Align.center);
        lblCreditos.setFontScale(0.6f);
        Container<Label> creditos = new Container<>(lblCreditos);
        creditos.width(400);
        creditos.setBackground(skin.newDrawable(Tema.dibujo("campo"), 0f, 0f, 0f, 0.6f));
        creditos.setBounds(15, 8, 420, 38);

        lienzo = new Group();
        lienzo.addActor(titulo);
        lienzo.addActor(bicho);
        lienzo.addActor(formulario);
        lienzo.addActor(btnSalir);
        lienzo.addActor(btnIdioma);
        lienzo.addActor(creditos);
        escenario.addActor(lienzo);
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        lienzo.setScale(escenario.getWidth() / 450f, escenario.getHeight() / 800f);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }
}
