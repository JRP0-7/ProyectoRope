package jr.cutrope.UI;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import jr.cutrope.io.Imagenes;

public final class Tema {
    public static final Color CAFE = new Color(0.30f, 0.17f, 0.09f, 1f);
    public static final Color CREMA = new Color(1f, 0.96f, 0.86f, 1f);
    public static final Color ERROR = new Color(0.68f, 0.10f, 0.07f, 1f);
    private static final Color PRESIONADO = new Color(0.78f, 0.78f, 0.78f, 1f);

    private Tema() {
    }

    public static void aplicar(Skin skin) {
        estiloBoton(skin, "default", "boton_principal", CREMA);
        estiloBoton(skin, "small", "boton_principal", CREMA);
        TextButton.TextButtonStyle secundario = new TextButton.TextButtonStyle(skin.get("small", TextButton.TextButtonStyle.class));
        secundario.up = parche("boton_secundario", 20, 20, 18, 20);
        secundario.down = ((NinePatchDrawable) secundario.up).tint(PRESIONADO);
        secundario.fontColor = CAFE;
        skin.add("secundario", secundario);

        TextField.TextFieldStyle campo = skin.get(TextField.TextFieldStyle.class);
        NinePatchDrawable fondoCampo = parche("campo", 14, 14, 14, 14);
        fondoCampo.setTopHeight(6);
        fondoCampo.setBottomHeight(6);
        campo.background = fondoCampo;
        campo.fontColor = CAFE;

        SelectBox.SelectBoxStyle selector = skin.get(SelectBox.SelectBoxStyle.class);
        NinePatchDrawable fondoSelector = parche("selector", 14, 44, 14, 14);
        fondoSelector.setLeftWidth(10);
        fondoSelector.setRightWidth(34);
        selector.background = fondoSelector;
        selector.fontColor = CAFE;
        selector.listStyle = new List.ListStyle(skin.getFont("font"), CREMA, CAFE, parche("boton_principal", 20, 20, 18, 20));
        selector.listStyle.background = parche("campo", 14, 14, 14, 14);
        selector.scrollStyle = new ScrollPane.ScrollPaneStyle();
    }

    private static void estiloBoton(Skin skin, String nombre, String fondo, Color color) {
        TextButton.TextButtonStyle estilo = skin.get(nombre, TextButton.TextButtonStyle.class);
        NinePatchDrawable arriba = parche(fondo, 20, 20, 18, 20);
        estilo.up = arriba;
        estilo.down = arriba.tint(PRESIONADO);
        estilo.fontColor = color;
    }

    private static NinePatchDrawable parche(String nombre, int izquierda, int derecha, int arriba, int abajo) {
        NinePatch parche = new NinePatch(Imagenes.obtener("ui/" + nombre + ".png"), izquierda, derecha, arriba, abajo);
        NinePatchDrawable dibujo = new NinePatchDrawable(parche);
        dibujo.setMinHeight(0);
        dibujo.setMinWidth(0);
        return dibujo;
    }

    public static TextureRegionDrawable dibujo(String nombre) {
        return new TextureRegionDrawable(new TextureRegion(Imagenes.obtener("ui/" + nombre + ".png")));
    }

    private static Drawable presionado(String nombre) {
        return dibujo(nombre).tint(PRESIONADO);
    }

    public static Label etiqueta(Skin skin, String texto, Color color) {
        Label.LabelStyle estilo = new Label.LabelStyle(skin.getFont("font"), color);
        return new Label(texto, estilo);
    }

    public static Label titulo(Skin skin, String texto) {
        Label.LabelStyle estilo = new Label.LabelStyle(skin.getFont("font-big"), CAFE);
        return new Label(texto, estilo);
    }

    public static TextButton boton(Skin skin, String texto, String fondo, Color color) {
        TextButton.TextButtonStyle estilo = new TextButton.TextButtonStyle();
        estilo.font = skin.getFont("font");
        estilo.fontColor = color;
        estilo.up = dibujo(fondo);
        estilo.down = presionado(fondo);
        TextButton boton = new TextButton(texto, estilo);
        boton.getLabelCell().padBottom(5);
        return boton;
    }

    public static Button icono(String nombre) {
        return new Button(dibujo(nombre), presionado(nombre));
    }

    public static TextField campo(Skin skin) {
        TextField.TextFieldStyle estilo = new TextField.TextFieldStyle(skin.get(TextField.TextFieldStyle.class));
        TextureRegionDrawable fondo = dibujo("campo");
        fondo.setLeftWidth(14);
        fondo.setRightWidth(14);
        estilo.background = fondo;
        estilo.fontColor = CAFE;
        return new TextField("", estilo);
    }
}
