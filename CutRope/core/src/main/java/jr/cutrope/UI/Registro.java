package jr.cutrope.UI;

import jr.cutrope.io.Musicas;
import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import jr.cutrope.Main;
import jr.cutrope.core.validatePassword;

public class Registro extends ScreenBase{

    public Registro(Main juego) {
        super(juego);
    }


    @Override
    protected String rutaFondo() {
        return "imagenes/fondo_registro.png";
    }

    @Override
    public void show() {
        super.iniciarStage();

        Skin skin = juego.getSkin();
        Table tablaInicio = new Table();
        tablaInicio.setFillParent(true);

        juego.getMusica().cambiar(Musicas.LOGIN);

        Label titulo = new Label(Texto.REGISTRO.get(), skin);
        Label lblTieneSize = new Label(Texto.TIENE_TAMANO.get(), skin);
        lblTieneSize.setColor(ROJO);
        Label lblTieneMayus = new Label(Texto.TIENE_MAYUS.get(), skin);
        lblTieneMayus.setColor(ROJO);
        Label lblTieneMinus = new  Label(Texto.TIENE_MINUS.get(), skin);
        lblTieneMinus.setColor(ROJO);
        Label lblTieneDigito = new Label(Texto.TIENE_DIGITO.get(), skin);
        lblTieneDigito.setColor(ROJO);
        Label lblTieneSigno = new Label(Texto.TIENE_SIGNO.get(), skin);
        lblTieneSigno.setColor(ROJO);
        Label lblSonIguales = new Label(Texto.SON_IGUALES.get(), skin);
        lblSonIguales.setColor(ROJO);

        Label lblNombre = new Label(Texto.NOMBRE_COMPLETO.get(), skin);
        TextField txtNombre = new TextField("", skin);

        Label lblUsuario = new  Label(Texto.USUARIO.get(), skin);
        TextField txtUsuario = new TextField("", skin);

        Label lblPassword = new  Label(Texto.CONTRASENA.get(), skin);
        TextField txtPassword = new TextField("", skin);
        txtPassword.setPasswordCharacter('*');
        txtPassword.setPasswordMode(true);

        Label lblPasswordConfirm = new Label(Texto.REPETIR_CONTRASENA.get(), skin);
        TextField txtPasswordConfirm = new TextField("", skin);
        txtPasswordConfirm.setPasswordCharacter('*');
        txtPasswordConfirm.setPasswordMode(true);

        Label lblError = new Label("", skin);
        lblError.setWrap(true);
        lblError.setAlignment(Align.center);

        txtPassword.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String passw = txtPassword.getText();

                lblTieneSize.setColor(validatePassword.validSize(passw) ? VERDE : ROJO);

                lblTieneMinus.setColor(validatePassword.hasMinus(passw) ? VERDE : ROJO);

                lblTieneMayus.setColor(validatePassword.hasMayus(passw) ? VERDE : ROJO);

                lblTieneDigito.setColor(validatePassword.hasDigit(passw) ? VERDE : ROJO);

                lblTieneSigno.setColor(validatePassword.hasSymbol(passw) ? VERDE : ROJO);

                boolean iguales =!txtPassword.getText().isEmpty()
                    && txtPasswordConfirm.getText().equals(txtPassword.getText());
                lblSonIguales.setColor(iguales ? VERDE : ROJO);

            }
        });

        CheckBox chkVerContra = new CheckBox(Texto.VER_CONTRASENA.get(), skin);
        chkVerContra.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean estaMarcado = chkVerContra.isChecked();
                txtPassword.setPasswordMode(!estaMarcado);
            }
        });

        txtPasswordConfirm.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean iguales = !txtPassword.getText().isEmpty()
                    && txtPasswordConfirm.getText().equals(txtPassword.getText());
                lblSonIguales.setColor(iguales ? VERDE : ROJO);
            }
        });


        CheckBox chkVerConfirmacion = new CheckBox(Texto.VER_CONFIRMACION.get(), skin);
        chkVerConfirmacion.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean estaMarcado = chkVerConfirmacion.isChecked();
                txtPasswordConfirm.setPasswordMode(!estaMarcado);
            }
        });

        TextButton btnRegistrar = new TextButton(Texto.REGISTRAR.get(), skin, "small");
        btnRegistrar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                lblError.setText("");
                String nombre = txtNombre.getText().trim();
                String user = txtUsuario.getText().trim();
                String pass = txtPassword.getText().trim();
                String passConfirm = txtPasswordConfirm.getText().trim();
                if(nombre.isEmpty() || user.isEmpty() || pass.isEmpty() || passConfirm.isEmpty()){
                    return;
                }
                if(!pass.equals(passConfirm)){
                    lblError.setText(Texto.NO_COINCIDEN.get());
                    return;
                }
                if(!validatePassword.validSize(pass) || !validatePassword.hasMinus(pass) || !validatePassword.hasMayus(pass) || !validatePassword.hasDigit(pass) || !validatePassword.hasSymbol(pass)){
                    return;
                }
                try {
                    juego.getPm().crearArchivo(nombre, user, pass);
                    juego.getScreenNavigator().regresar();
                } catch (Exception e) {
                    lblError.setText(e.getMessage());
                    lblError.setColor(ROJO);
                    return;
                }
            }
        });

        TextButton btnVolver = new TextButton(Texto.VOLVER.get(), skin, "secundario");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });




    tablaInicio.add(titulo).colspan(2).row();
    tablaInicio.add(lblNombre);
    tablaInicio.add(txtNombre).row();
    tablaInicio.add(lblUsuario);
    tablaInicio.add(txtUsuario).row();
    tablaInicio.add(lblPassword);
    tablaInicio.add(txtPassword).row();
    tablaInicio.add(chkVerContra).colspan(2).row();
    tablaInicio.add(lblPasswordConfirm);
    tablaInicio.add(txtPasswordConfirm).row();
    tablaInicio.add(chkVerConfirmacion).colspan(2).row();
    tablaInicio.add(lblTieneSize);
    tablaInicio.add(lblTieneMayus).row();
    tablaInicio.add(lblTieneMinus);
    tablaInicio.add(lblTieneDigito).row();
    tablaInicio.add(lblTieneSigno);
    tablaInicio.add(lblSonIguales).row();
    tablaInicio.add(lblError).width(300).height(60).colspan(2).row();

    Table filaBotones = new Table();
    filaBotones.add(btnRegistrar).width(ANCHO_BOTON_PAR).height(ALTO_BOTON).padRight(10);
    filaBotones.add(btnVolver).width(ANCHO_BOTON_PAR).height(ALTO_BOTON);
    tablaInicio.add(filaBotones).colspan(2).row();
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
