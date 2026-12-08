package jr.cutrope.game.Niveles;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import jr.cutrope.Main;
import jr.cutrope.UI.ScreenBase;
import jr.cutrope.core.Acciones;
import jr.cutrope.core.Cola;
import jr.cutrope.core.Cronometro;
import jr.cutrope.data.Estadisticas;
import jr.cutrope.data.Jugada;
import jr.cutrope.data.Preferencias;
import jr.cutrope.error.CreationErrorException;
import jr.cutrope.error.UserDataErrorException;
import jr.cutrope.game.*;
import jr.cutrope.io.Imagenes;
import jr.cutrope.io.Musicas;

// Herencia y abstracta (abstraccion): base de los 5 niveles: Nivel1..Nivel5 solo definen construirItems() y getTotalEstrellas() (dificultad propia).
public abstract class Nivel extends ScreenBase {

    protected enum Estado {JUGANDO, PAUSADO, GANADO, PERDIDO}

    private static final float ANCHO = 450f;
    private static final float ALTO = 800f;
    private static final int VIDAS_INICIALES = 3;

    protected final GameZone zona = new GameZone();
    protected Partida partida;
    private Corte corte;
    private Acciones<Evento> hilo;
    private int numero;
    private Cronometro reloj;

    private OrthographicCamera camara;
    private FitViewport vista;
    private ShapeRenderer pincel;

    private Estado estado;
    private int vidas;
    private int estrellas;
    private int segundosRegistrados;
    private Texture texAvatar;
    private Texture texPanel;
    private SpriteBatch lote;
    private String rutaFondoNivel;
    private Label lblPuntaje;
    // Cola: cola de eventos del juego (estrella, corte, fallo, victoria...) procesada por el hilo-eventos.
    private final Cola<Evento> eventos = new Cola<>();

    private Label lblVidas;
    private Label lblMensaje;
    private Label lblEstrellas;
    private Label lblTiempo;


    public Nivel(Main juego, Partida partida, int numero) {
        super(juego);
        this.partida = partida;
        this.numero = numero;
    }

    @Override
    protected String rutaFondo() {
        return null;
    }

    @Override
    public void show() {
        iniciarStage();
        camara = new OrthographicCamera();
        vista = new FitViewport(ANCHO, ALTO, camara);
        pincel = new ShapeRenderer();
        lote = new SpriteBatch();
        rutaFondoNivel = "imagenes/fondo_nivel" + numero + ".png";

        Box2D.init();
        vidas = VIDAS_INICIALES;
        corte = new Corte(vista, zona, this);
        // Hilo (thread): hilo-eventos, reproduce el sonido y manda procesar(e) al hilo grafico con postRunnable (el dibujo solo en el hilo principal).
        hilo = new Acciones<>(eventos, e -> {
            juego.getAudio().reproducir(e.getEfecto());
            Gdx.app.postRunnable(() -> procesar(e));
        });
        hilo.setName("hilo-eventos");
        hilo.start();
        juego.getMusica().cambiar(Musicas.delNivel(numero));
        reloj= new Cronometro();
        reloj.start();
        Gdx.input.setInputProcessor(new InputMultiplexer(escenario, corte));
        construirNivel();
        construirInterfaz();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.10f, 0.28f, 0.40f, 1f);
        actualizar(delta);
        vista.apply();
        pincel.setProjectionMatrix(camara.combined);
        lote.setProjectionMatrix(camara.combined);
        Texture fondo = Imagenes.obtener(rutaFondoNivel);
        if (fondo != null) {
            lote.begin();
            lote.draw(fondo, 0, 0, ANCHO, ALTO);
            lote.end();
        }
        pincel.begin(ShapeRenderer.ShapeType.Filled);
        zona.dibujar(pincel);
        pincel.end();
        lote.begin();
        zona.dibujarImagenes(lote);
        lote.end();
        escenario.act(delta);
        escenario.getViewport().apply();
        escenario.draw();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        vista.update(width, height, true);
    }

    @Override
    // Hilo: al salir del nivel se interrumpen hilo-eventos y el cronometro (no quedan hilos sueltos).
    public void hide() {
        super.hide();
        hilo.interrupt();
        reloj.interrupt();
        pincel.dispose();
        lote.dispose();
        zona.liberar();
        if (texAvatar != null) {
            texAvatar.dispose();
        }
        if (texPanel != null) {
            texPanel.dispose();
        }
    }

    @Override
    public void dispose() {
    }

    public void flotar() {
        eventos.encolar(Evento.BURBUJA_ATRAPA);
    }

    public void reventar() {
        eventos.encolar(Evento.BURBUJA_REVENTADA);
    }

    public void sumarEstrella() {
        eventos.encolar(Evento.ESTRELLA);
    }

    public void completar() {
        eventos.encolar(Evento.VICTORIA);
    }

    public void perderVida() {
        eventos.encolar(Evento.FALLO);
    }

    public void cortarCuerda(){
        eventos.encolar(Evento.CORTAR);
    }

    protected void ganar(int estrellas) throws UserDataErrorException, CreationErrorException {
        int puntaje = calcularPuntaje();
        partida.beatLevel(numero, puntaje, estrellas);
        GameManager gm = new GameManager(juego.getPerfilActual().getUser());
        gm.guardarPartida(partida);
    }

    private int calcularPuntaje(){
        int segundos = reloj.getSegundos();
        int bono = (int) Math.max(0, 200-(segundos*5));
        int bonoV = (int) Math.max(0, 150 - (vidas*50));
        return estrellas*100+bono + bonoV;
    }

    // Abstracto/abstracta (abstraccion): metodo abstracto, cada nivel coloca sus propios objetos.
    protected abstract void construirItems();

    protected abstract int getTotalEstrellas();

    private void procesar(Evento suceso) {
        switch (suceso) {
            case ESTRELLA:
                estrellas++;
                actualizarHud();
                break;
            case VICTORIA:
                ganar();
                break;
            case FALLO:
                actualizarHud();
                break;
            case BURBUJA_ATRAPA:
                zona.flotar();
                break;
            case BURBUJA_REVENTADA:
                zona.caer();
                break;
        }
    }



    public void ganar() {
        if (estado != Estado.JUGANDO) {
            return;
        }
        estado = Estado.GANADO;
        corte.setActiva(false);
        reloj.pausar();

        try {
            partida.sumarTiempoJuego(reloj.getSegundos());
            ganar(estrellas);
        } catch (UserDataErrorException | CreationErrorException e) {
            Gdx.app.error("Nivel", e.getMessage());
        }
        int segundos = registrarJugada(true, calcularPuntaje());
        actualizarHud();
        boolean ultimo = numero >= Listado.values().length;
        String datos = Texto.NIVEL_PASADO.get() + "\n" +
            Texto.ESTRELLAS.get() + " " + estrellas + "/" + getTotalEstrellas()
            + "\n" + Texto.CORTES.get() + ": " + zona.ordenCortes()
            + "\n" + Texto.FALLOS.get() + ": " + (VIDAS_INICIALES - vidas)
            + "\n" + Texto.TIEMPO.get() + ": " + segundos + " s"
            + "\n" + Texto.PUNTAJE.get() + ": " + calcularPuntaje();
        if (ultimo) {
            datos = Texto.FELICIDADES.get() + "\n" + datos
                + "\n" + Texto.PUNTAJE_TOTAL.get() + ": " + partida.getTotalPoints()
                + "\n" + Texto.POSICION.get() + ": " + juego.getPm().posicion(juego.getPerfilActual().getUser());
        }
        Resultados(ultimo ? Texto.JUEGO_COMPLETADO.get() : Texto.EXITO.get(), datos, !ultimo);
    }

    public void perder(){
        if (estado != Estado.JUGANDO) {
            return;
        }
        vidas--;
        estado = Estado.PERDIDO;
        perderVida();
        corte.setActiva(false);
        reloj.pausar();
        actualizarHud();
        if (vidas > 0) {
            lblMensaje.setText(Texto.PULSE_REINICIAR.get());
        } else {
            registrarJugada(false, 0);
            Resultados(Texto.NIVEL_FALLIDO.get(), Texto.SIN_VIDAS.get(), false);
        }
    }

    private int segundosNuevos() {
        int total = reloj.getSegundos();
        int nuevos = total - segundosRegistrados;
        segundosRegistrados = total;
        return nuevos;
    }

    private int registrarJugada(boolean gano, int puntaje) {
        String usuario = juego.getPerfilActual().getUser();
        Estadisticas est = juego.getPm().cargarEstadisticas(usuario);
        int segundos = segundosNuevos();
        est.registrar(new Jugada(numero, gano, puntaje, estrellas, segundos));
        try {
            juego.getPm().guardarEstadisticas(usuario, est);
        } catch (CreationErrorException e) {
            Gdx.app.error("Nivel", e.getMessage());
        }
        return segundos;
    }

    private void registrarTiempo() {
        String usuario = juego.getPerfilActual().getUser();
        Estadisticas est = juego.getPm().cargarEstadisticas(usuario);
        est.sumarTiempo(segundosNuevos());
        try {
            juego.getPm().guardarEstadisticas(usuario, est);
        } catch (CreationErrorException e) {
            Gdx.app.error("Nivel", e.getMessage());
        }
    }

    // Hilo y pausa: al pausar se detienen el cronometro y el corte; la logica no avanza mientras estado != JUGANDO.
    private void pausar() {
        if (estado != Estado.JUGANDO) {
            return;
        }
        estado = Estado.PAUSADO;
        reloj.pausar();
        corte.setActiva(false);
        mostrarPausa();
    }

    private void reanudar() {
        estado = Estado.JUGANDO;
        reloj.reanudar();
        corte.setActiva(true);
    }

    private void Resultados(String titulo, String datos, boolean hayMas) {
        Skin skin = juego.getSkin();
        Dialog mensaje = new Dialog(titulo, skin) {
            @Override
            protected void result(Object object) {
                switch ((Integer) object) {
                    case 1:
                        juego.getScreenNavigator().regresar();
                        juego.getScreenNavigator().avanzar(Listado.values()[numero].crear(juego, partida));
                        break;
                    case 2:
                        reinicar();
                        break;
                    case 3:
                        juego.getScreenNavigator().regresar();
                        break;
                }
            }
        };
        mensaje.text(datos, skin.get("black", Label.LabelStyle.class));
        mensaje.getContentTable().pad(15);
        if (hayMas) {
            mensaje.button(new TextButton(Texto.SIGUIENTE.get(), skin, "small"), 1);
        }
        mensaje.button(new TextButton(Texto.REINTENTAR.get(), skin, "small"), 2);
        mensaje.button(new TextButton(Texto.MAPA.get(), skin, "small"), 3);
        mensaje.show(escenario);
    }

    private void mostrarAudio() {
        Skin skin = juego.getSkin();
        Preferencias p = juego.getPreferencias();
        Slider sldMusica = new Slider(0, 100, 1, false, skin);
        sldMusica.setValue(p.getVolMusica());
        Slider sldEfectos = new Slider(0, 100, 1, false, skin);
        sldEfectos.setValue(p.getVolEfectos());
        CheckBox chkMute = new CheckBox(" " + Texto.SILENCIAR.get(), skin);
        chkMute.getLabel().setColor(Color.BLACK);
        chkMute.setChecked(p.isMute());
        ChangeListener cambio = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                p.setVolMusica((int) sldMusica.getValue());
                p.setVolEfectos((int) sldEfectos.getValue());
                p.setMute(chkMute.isChecked());
                juego.aplicarPreferencias();
            }
        };
        sldMusica.addListener(cambio);
        sldEfectos.addListener(cambio);
        chkMute.addListener(cambio);

        Dialog dialogo = new Dialog(Texto.AJUSTAR_AUDIO.get(), skin) {
            @Override
            protected void result(Object object) {
                try {
                    juego.getPm().guardarPreferencias(juego.getPerfilActual().getUser(), p);
                } catch (CreationErrorException e) {
                    Gdx.app.error("Nivel", e.getMessage());
                }
                mostrarPausa();
            }
        };
        Label.LabelStyle negro = skin.get("black", Label.LabelStyle.class);
        Table contenido = dialogo.getContentTable();
        contenido.pad(15);
        contenido.add(new Label(Texto.VOL_MUSICA.get(), negro)).left().pad(6);
        contenido.add(sldMusica).width(200).row();
        contenido.add(new Label(Texto.VOL_EFECTOS.get(), negro)).left().pad(6);
        contenido.add(sldEfectos).width(200).row();
        contenido.add(chkMute).colspan(2).left().pad(6).row();
        dialogo.button(new TextButton(Texto.VOLVER.get(), skin, "small"), 1);
        dialogo.show(escenario);
    }

    private void mostrarPausa() {
        Skin skin = juego.getSkin();
        Dialog menu = new Dialog(Texto.PAUSA.get(), skin) {
            @Override
            protected void result(Object object) {
                switch ((Integer) object) {
                    case 1:
                        reanudar();
                        break;
                    case 2:
                        estado = Estado.JUGANDO;
                        reinicar();
                        break;
                    case 3:
                        guardarYSalir();
                        break;
                    case 4:
                        mostrarAudio();
                        break;
                }
            }
        };
        menu.getContentTable().pad(15);
        menu.getButtonTable().defaults().width(200).height(46).pad(4);
        menu.button(new TextButton(Texto.REANUDAR.get(), skin, "small"), 1);
        menu.getButtonTable().row();
        menu.button(new TextButton(Texto.REINICIAR.get(), skin, "small"), 2);
        menu.getButtonTable().row();
        menu.button(new TextButton(Texto.AJUSTAR_AUDIO.get(), skin, "small"), 4);
        menu.getButtonTable().row();
        menu.button(new TextButton(Texto.GUARDAR_SALIR.get(), skin, "small"), 3);
        menu.show(escenario);
    }

    private void construirNivel() {
        while (eventos.desencolar() != null) {}
        zona.iniciar();
        reloj.reanudar();
        estado = Estado.JUGANDO;
        estrellas = 0;
        corte.soltar();
        corte.setActiva(true);
        construirItems();
    }

    private void construirInterfaz() {
        Skin skin = juego.getSkin();
        Label lblNivel = new Label(Texto.NIVEL.get() + " " + numero, skin);
        lblPuntaje = new Label("", skin);
        lblEstrellas = new Label("", skin);
        lblVidas = new Label("", skin);
        lblMensaje = new Label("", skin, "big");
        lblTiempo = new Label("", skin);
        lblMensaje.setAlignment(Align.center);
        actualizarHud();

        TextButton btnReiniciar = new TextButton(Texto.REINICIAR.get(), skin, "small");
        btnReiniciar.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                reinicar();
            }
        });

        TextButton btnVolver = new TextButton(Texto.VOLVER.get(), skin, "small");
        btnVolver.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                juego.getScreenNavigator().regresar();
            }
        });
        TextButton btnPausa = new TextButton(Texto.PAUSA.get(), skin, "small");
        btnPausa.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                pausar();
            }
        });

        Table botones = new Table();
        botones.add(btnReiniciar).width(120).height(46).pad(6);
        botones.add(btnPausa).width(120).height(46).pad(6);
        botones.add(btnVolver).width(120).height(46).pad(6);

        Pixmap punto = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        punto.setColor(0f, 0f, 0f, 0.6f);
        punto.fill();
        texPanel = new Texture(punto);
        punto.dispose();

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.top();
        texAvatar = new Texture(juego.getPerfilActual().getAvatar());
        Table jugador = new Table();
        jugador.add(new Image(texAvatar)).size(34).padRight(8);
        jugador.add(new Label(juego.getPerfilActual().getNombre(), skin));

        Table panel = new Table();
        panel.setBackground(new TextureRegionDrawable(new TextureRegion(texPanel)));
        panel.pad(8, 10, 8, 10);
        panel.add(jugador).left().expandX();
        panel.add(lblTiempo).center().expandX();
        panel.add(lblPuntaje).right().expandX();
        panel.row();
        panel.add(lblNivel).left().expandX().padTop(6);
        panel.add(lblEstrellas).center().expandX().padTop(6);
        panel.add(lblVidas).right().expandX().padTop(6);
        tabla.add(panel).growX().row();
        tabla.add(lblMensaje).expand().row();
        tabla.add(botones).padBottom(10);
        escenario.addActor(tabla);
    }

    private void actualizarHud() {
        lblEstrellas.setText(Texto.ESTRELLAS.get() + " " + estrellas + "/" + getTotalEstrellas());
        lblVidas.setText(Texto.VIDAS.get() + " " + vidas + "  " + Texto.FALLOS.get() + " " + (VIDAS_INICIALES - vidas));
        lblPuntaje.setText(Texto.PUNTAJE.get() + " " + partida.getTotalPoints());
    }

    private void actualizar(float delta) {
        if (estado != Estado.JUGANDO) {
            return;
        }
        zona.revisarItem(this);
        if (zona.verificarVictoria()) {
            completar();
        }
        zona.actualizar(delta);
        Vector2 p = zona.getCaramelo().getPosicion();
        lblTiempo.setText(Texto.TIEMPO.get() + " " + reloj.getSegundos() + " s");
        if (p.y < -0.6f || p.y > 8.6f || p.x < -0.6f || p.x > 5.1f) {
            perder();
        }

    }

    private void reinicar() {
        if (estado == Estado.JUGANDO) {
            perder();
            if (vidas == 0) {
                return;
            }
        } else if (vidas == 0) {
            vidas = VIDAS_INICIALES;
        }
        construirNivel();
        lblMensaje.setText("");
        actualizarHud();
    }

    private void guardarYSalir() {
        registrarTiempo();
        partida.sumarTiempoJuego(reloj.getSegundos());
        try {
            GameManager gm = new GameManager(juego.getPerfilActual().getUser());
            gm.guardarPartida(partida);
        } catch (UserDataErrorException | CreationErrorException e) {
            Gdx.app.error("Nivel", e.getMessage());
        }
        juego.getScreenNavigator().regresar();
    }
}
