package jr.cutrope.UI;

import jr.cutrope.io.Idiomas;
import jr.cutrope.io.Texto;
import java.security.NoSuchAlgorithmException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import jr.cutrope.Main;
import jr.cutrope.data.Perfil;
import jr.cutrope.error.ArchivoCorruptoException;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.UserDataErrorException;

public class Login extends ScreenBase {
    private Skin skin;

    public Login(Main juego) {
        super(juego);
    }


    @Override
    public void show() {
        super.iniciarStage();

        skin = juego.getSkin();
        Table tablaInicio = new Table();
        tablaInicio.setFillParent(true);

        Label titulo = new Label("Login", skin);
        Label lblDato = new Label("", skin);
        lblDato.setWrap(true);
        lblDato.setAlignment(Align.center);

        Label lblUsuario = new Label(Texto.USUARIO.get(), skin);
        TextField txtUsuario = new TextField("", skin);

        Label lblPass = new Label(Texto.CONTRASENA.get(), skin);
        TextField txtPassword = new TextField("", skin);
        txtPassword.setPasswordCharacter('*');
        txtPassword.setPasswordMode(true);

        CheckBox chkPass = new CheckBox(Texto.VER_CONTRASENA.get(), skin);
        chkPass.setChecked(false);
        chkPass.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean estaMarcado = chkPass.isChecked();
                txtPassword.setPasswordMode(!estaMarcado);
            }
        });

        TextButton btnIngresar = new TextButton(Texto.INGRESAR.get(), skin, "small");
        btnIngresar.setSize(220, 50);
        btnIngresar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String user = txtUsuario.getText();
                String pass = txtPassword.getText();
                if (user.isEmpty() || pass.isEmpty()) {
                    lblDato.setText(Texto.CAMPOS_VACIOS.get());
                    lblDato.setColor(ROJO);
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
                        lblDato.setColor(ROJO);
                        return;
                    } catch (UserDataErrorException | ArchivoCorruptoException | CreationErrorException e) {
                        lblDato.setText(e.getMessage());
                        lblDato.setColor(ROJO);
                        return;
                    }

                // juego.getScreenNavigator().avanzar(new jr.cutrope.game.Nivel1(juego));
            }
        });
        TextButton btnCrearC = new TextButton(Texto.CREAR_CUENTA.get(), skin, "small");
        btnCrearC.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().avanzar(new Registro(juego));
            }
        });
        btnCrearC.setSize(220, 50);
        TextButton btnSalir = new TextButton(Texto.SALIR.get(), skin, "small");
        btnSalir.setSize(220, 50);
        btnSalir.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Gdx.app.exit();
            }
        });

        tablaInicio.add(titulo).colspan(2).row();
        tablaInicio.add(lblDato).width(300).height(60).colspan(2).row();

        tablaInicio.add(lblUsuario);
        tablaInicio.add(txtUsuario).row();

        tablaInicio.add(lblPass);
        tablaInicio.add(txtPassword).row();

        tablaInicio.add(chkPass).colspan(2).row();

        tablaInicio.add(btnIngresar).width(220).height(50).colspan(2).row();
        tablaInicio.add(btnCrearC).width(220).height(50).colspan(2).row();
        tablaInicio.add(btnSalir).width(220).height(50).colspan(2).row();

        SelectBox<Idiomas> selIdioma = new SelectBox<>(skin);
        selIdioma.setItems(Idiomas.values());
        selIdioma.setSelected(juego.getPreferencias().getIdioma());
        selIdioma.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getPreferencias().setIdioma(selIdioma.getSelected());
                juego.aplicarPreferencias();
                juego.getScreenNavigator().reiniciar(new Login(juego));
            }
        });
        tablaInicio.add(selIdioma).width(220).colspan(2).padTop(14).row();

        Label lblCreditos = new Label(Texto.CREDITOS.get(), skin);
        lblCreditos.setWrap(true);
        lblCreditos.setAlignment(Align.center);
        lblCreditos.setFontScale(0.7f);
        tablaInicio.add(lblCreditos).width(380).colspan(2).padTop(18).row();

        escenario.addActor(tablaInicio);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
        // ScreenUtils.clear(0, 0, 0, 0);

    }
}
