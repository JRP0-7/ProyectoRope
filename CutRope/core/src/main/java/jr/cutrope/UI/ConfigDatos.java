package jr.cutrope.UI;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import jr.cutrope.Main;
import jr.cutrope.core.validatePassword;
import jr.cutrope.data.Perfil;
import jr.cutrope.data.Preferencias;
import jr.cutrope.data.ProfileManager;
import jr.cutrope.error.CreationErrorException;

import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;

public class ConfigDatos extends ScreenBase {
    private TextField txtNombre;
    private Label lblNombre;
    private TextButton btnNombre;

    private TextField txtActual;
    private TextField txtNueva;
    private TextField txtConfirmar;
    private Label lblPass;
    private TextButton btnPass;

    private TextButton btnVolver;

    public ConfigDatos(Main juego) {
        super(juego);
    }

    private TextField campoPassword(Skin skin) {
        TextField campo = new TextField("", skin);
        campo.setPasswordMode(true);
        campo.setPasswordCharacter('*');
        return campo;
    }

    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_ajustes.png";
    }

    @Override
    public void show() {
        super.iniciarStage();
        Skin skin = juego.getSkin();
        Perfil perfil = juego.getPerfilActual();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        Label lblTitulo = new Label(Texto.DATOS_PERSONALES.get(), skin, "big");

        txtNombre = new TextField(perfil.getNombre(), skin);
        lblNombre = new Label("", skin);
        lblNombre.setWrap(true);
        lblNombre.setAlignment(Align.center);
        btnNombre = new TextButton(Texto.GUARDAR_NOMBRE.get(), skin, "small");
        btnNombre.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String nuevo = txtNombre.getText().trim();
                if (!ProfileManager.nombreValido(nuevo)) {
                    lblNombre.setColor(ROJO);
                    lblNombre.setText(Texto.NOMBRE_INVALIDO.get());
                    return;
                }
                String anterior = perfil.getNombre();
                perfil.setNombre(nuevo);
                try {
                    juego.getPm().guardarPerfil(perfil);
                } catch (CreationErrorException e) {
                    perfil.setNombre(anterior);
                    lblNombre.setColor(ROJO);
                    lblNombre.setText(e.getMessage());
                    return;
                }
                lblNombre.setColor(VERDE);
                lblNombre.setText(Texto.NOMBRE_GUARDADO.get());
            }
        });

        txtActual = campoPassword(skin);
        txtNueva = campoPassword(skin);
        txtConfirmar = campoPassword(skin);
        lblPass = new Label("", skin);
        lblPass.setWrap(true);
        lblPass.setAlignment(Align.center);
        btnPass = new TextButton(Texto.CAMBIAR_CONTRASENA.get(), skin, "small");
        btnPass.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                cambiarPassword();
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
        tabla.add(lblTitulo).colspan(2).padBottom(20).row();

        tabla.add(new Label(Texto.USUARIO.get(), skin)).right().pad(5).padRight(10);
        tabla.add(new Label(perfil.getUser(), skin)).left().row();
        tabla.add(new Label(Texto.REGISTRO.get(), skin)).right().pad(5).padRight(10);
        tabla.add(new Label(formato.format(perfil.getFechaReg()), skin)).left().row();
        tabla.add(new Label(Texto.ULTIMA_SESION.get(), skin)).right().pad(5).padRight(10);
        tabla.add(new Label(formato.format(perfil.getLastDate()), skin)).left().row();

        tabla.add(new Label(Texto.NOMBRE_COMPLETO.get(), skin)).right().pad(5).padRight(10).padTop(18);
        tabla.add(txtNombre).width(165).left().padTop(18).row();
        tabla.add(lblNombre).colspan(2).width(320).row();
        tabla.add(btnNombre).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).padTop(6).row();

        tabla.add(new Label(Texto.CONTRASENA_ACTUAL.get(), skin)).right().pad(5).padRight(10).padTop(22);
        tabla.add(txtActual).width(165).left().padTop(22).row();
        tabla.add(new Label(Texto.CONTRASENA_NUEVA.get(), skin)).right().pad(5).padRight(10);
        tabla.add(txtNueva).width(165).left().row();
        tabla.add(new Label(Texto.REPETIR_NUEVA.get(), skin)).right().pad(5).padRight(10);
        tabla.add(txtConfirmar).width(165).left().row();
        tabla.add(lblPass).colspan(2).width(320).row();
        tabla.add(btnPass).width(ANCHO_BOTON).height(ALTO_BOTON).colspan(2).padTop(6).row();

        TextButton btnCuenta = new TextButton(Texto.ELIMINAR_CUENTA.get(), skin, "small");
        btnCuenta.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                confirmarEliminarCuenta(Texto.CONFIRMAR_CUENTA.get(), true);
            }
        });
        Table fila = new Table();
        fila.add(btnVolver).width(ANCHO_BOTON_PAR).height(ALTO_BOTON).padRight(10);
        fila.add(btnCuenta).width(ANCHO_BOTON_PAR).height(ALTO_BOTON);
        tabla.add(fila).colspan(2).padTop(22).row();
        escenario.addActor(tabla);
    }

    private void confirmarEliminarCuenta(String pregunta, boolean primera) {
        Skin skin = juego.getSkin();
        Dialog dialogo = new Dialog(Texto.ELIMINAR_CUENTA.get(), skin) {
            @Override
            protected void result(Object object) {
                if (!Boolean.TRUE.equals(object)) {
                    return;
                }
                if (primera) {
                    confirmarEliminarCuenta(Texto.CONFIRMAR_CUENTA_FINAL.get(), false);
                } else {
                    eliminarCuenta();
                }
            }
        };
        dialogo.text(pregunta, skin.get("black", Label.LabelStyle.class));
        dialogo.getContentTable().pad(15);
        dialogo.button(new TextButton(Texto.SI.get(), skin, "small"), true);
        dialogo.button(new TextButton(Texto.NO.get(), skin, "small"), false);
        dialogo.show(escenario);
    }

    private void eliminarCuenta() {
        File carpeta = new File(ProfileManager.getRoot(), juego.getPerfilActual().getUser());
        if (!ProfileManager.borrar(carpeta)) {
            mostrarErrorPassword(Texto.ERROR_ELIMINAR_CUENTA.get());
            return;
        }
        juego.setPerfilActual(null);
        juego.setPreferencias(new Preferencias());
        juego.aplicarPreferencias();
        juego.getScreenNavigator().reiniciar(new Login(juego));
    }

    private void cambiarPassword() {
        Perfil perfil = juego.getPerfilActual();
        String actual = txtActual.getText();
        String nueva = txtNueva.getText();
        String confirmar = txtConfirmar.getText();

        if (actual.isEmpty() || nueva.isEmpty() || confirmar.isEmpty()) {
            mostrarErrorPassword(Texto.COMPLETA_CAMPOS.get());
            return;
        }
        if (!nueva.equals(confirmar)) {
            mostrarErrorPassword(Texto.NUEVAS_NO_COINCIDEN.get());
            return;
        }
        if (!validatePassword.validSize(nueva)
                || !validatePassword.hasMayus(nueva)
                || !validatePassword.hasMinus(nueva)
                || !validatePassword.hasDigit(nueva)
                || !validatePassword.hasSymbol(nueva)) {
            mostrarErrorPassword(Texto.REQUISITOS_CONTRASENA.get());
            return;
        }

        try {
            if (!perfil.validPass(actual)) {
                mostrarErrorPassword(Texto.CONTRASENA_ACTUAL_MAL.get());
                return;
            }
        } catch (NoSuchAlgorithmException e) {
            mostrarErrorPassword(Texto.NO_VERIFICAR.get() + e.getMessage());
            return;
        }

        try {
            perfil.cambiarPass(nueva);
        } catch (NoSuchAlgorithmException e) {
            mostrarErrorPassword(Texto.NO_ACTUALIZAR.get() + e.getMessage());
            return;
        }

        try {
            juego.getPm().guardarPerfil(perfil);
        } catch (CreationErrorException e) {
            try {
                perfil.cambiarPass(actual);
            } catch (NoSuchAlgorithmException rollbackError) {
                mostrarErrorPassword(Texto.NO_RESTAURAR.get()
                        + rollbackError.getMessage());
                return;
            }
            mostrarErrorPassword(Texto.NO_GUARDO_PASS.get() + e.getMessage());
            return;
        }

        txtActual.setText("");
        txtNueva.setText("");
        txtConfirmar.setText("");
        lblPass.setColor(VERDE);
        lblPass.setText(Texto.CONTRASENA_GUARDADA.get());
    }

    private void mostrarErrorPassword(String mensaje) {
        lblPass.setColor(ROJO);
        lblPass.setText(mensaje);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        escenario.act(delta);
        escenario.draw();
    }
}
