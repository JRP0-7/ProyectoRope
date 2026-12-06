package jr.cutrope;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import jr.cutrope.UI.Login;
import jr.cutrope.core.ScreenNavigator;
import jr.cutrope.data.Perfil;
import jr.cutrope.data.Preferencias;
import jr.cutrope.data.ProfileManager;
import jr.cutrope.game.Audio;
import jr.cutrope.io.Imagenes;
import jr.cutrope.io.Texto;
import jr.cutrope.game.Musica;
import jr.cutrope.io.DataManage;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
        Skin skin = new Skin();
        ScreenNavigator pages;
        Perfil perfilActual=null;
        Preferencias preferencias = new Preferencias();
        ProfileManager pm;
        Audio audio;
        Musica musica;


    @Override
    public void create() {
        FreeTypeFontGenerator gen = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Quicksand-SemiBold.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();
        p.size = 20;
        p.characters = FreeTypeFontGenerator.DEFAULT_CHARS + "áéíóúüñÁÉÍÓÚÜÑ¿¡";

        BitmapFont fuente = gen.generateFont(p);
        skin.add("font", fuente, BitmapFont.class);

        p.size = 44;
        BitmapFont fuenteGrande = gen.generateFont(p);
        skin.add("font-big", fuenteGrande, BitmapFont.class);
        skin.addRegions(new TextureAtlas(Gdx.files.internal("glassy/skin/glassy-ui.atlas")));
        skin.load(Gdx.files.internal("glassy/skin/glassy-ui.json"));

        gen.dispose();
        pm = new ProfileManager();
        audio = new Audio();
        musica = new Musica();

        pages  = new ScreenNavigator(this);
        pages.avanzar(new Login(this));
    }


    @Override
    public void render() {
        musica.actualizar(Gdx.graphics.getDeltaTime());
        super.render();
    }

    @Override
    public void dispose() {
        skin.dispose();
        Imagenes.liberar();
        audio.liberar();
        musica.liberar();
        perfilActual = null;

    }
    public Skin getSkin(){
        return skin;
    }

    public ScreenNavigator getScreenNavigator(){
        return pages;
    }

    public Perfil getPerfilActual() {
        return perfilActual;
    }

    public void setPerfilActual(Perfil perfilActual) {
        this.perfilActual = perfilActual;
    }

    public ProfileManager getPm() {
        return pm;
    }

    public Audio getAudio() {
        return audio;
    }

    public Musica getMusica() {
        return musica;
    }

    public Preferencias getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(Preferencias preferencias) {
        this.preferencias = preferencias;
    }

    public void aplicarPreferencias(){
        Preferencias p = preferencias;
        Texto.setIdioma(p.getIdioma());
        boolean mute = p.isMute();

        musica.setVolumen(p.getVolMusica()/100f);
        musica.setSilencio(mute || !p.isMusica());

        audio.setVolumen(p.getVolEfectos()/100f);
        audio.setActivo(!mute && p.isEfectos());

    }
}
