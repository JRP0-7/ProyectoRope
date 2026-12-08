package jr.cutrope.game;

import jr.cutrope.io.Texto;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;
import jr.cutrope.core.Pila;
import jr.cutrope.game.Items.Caramelo;
import jr.cutrope.game.Items.Cuerda;
import jr.cutrope.game.Items.GameItems;
import jr.cutrope.game.Items.Resortera;
import jr.cutrope.game.Niveles.Nivel;

public class GameZone extends GameBase{
    private static final float PASO = 1 / 60f;
    private World mundo;
    private final Array<GameItems> items = new Array<>();
    private final Array<Cuerda> cuerdas= new Array<>();
    // Pila: historial de cortes del nivel; se usa en el resumen de victoria (ordenCortes).
    private final Pila<Integer> cortes = new Pila<>();
    private Caramelo candy;
    private Body cuerpoDulce;
    private float acumulador;

    @Override
    public void iniciar(){
        if (mundo != null) {
            mundo.dispose();
        }
        mundo = new World(new Vector2(0, -9.8f), true);
        acumulador = 0;
        items.clear();
        while (!cortes.estaVacia()) {
            cortes.pop();
        }
        cuerdas.clear();
    }

    public void liberar(){
        if (mundo != null) {
            mundo.dispose();
            mundo = null;
        }
    }

    public void unirCaramelo(float x, float y){
        cuerpoDulce = Cuerda.crearCuerpo(mundo, new Vector2(x,y), 0.15f, 1f);
        candy = new Caramelo(cuerpoDulce);
    }

    public void atarCuerda(float x, float y, int fragmentos){
        cuerdas.add(new Cuerda(mundo, new Vector2(x,y), cuerpoDulce, fragmentos));
    }

    public void armarResorte(float x, float y){
        agregarItem(new Resortera(mundo, new Vector2(x, y), cuerpoDulce));
    }

    public void agregarItem(GameItems item){
        items.add(item);
    };

    @Override
    public void actualizar(float delta){
        acumulador += Math.min(delta, 0.05f);
        while(acumulador >=PASO){
            mundo.step(PASO, 30, 12);
            // Polimorfismo: se recorre una lista de GameItems; cada objeto ejecuta su propio actualizar().
            for(GameItems item : items){
                item.actualizar(PASO);
            }
            acumulador -= PASO;
        }
    }

    public void revisarItem(Nivel nivel){
        for(GameItems item : items){
            item.observar(candy.getPosicion());
            if (item.tocar(candy.getPosicion())) {
                item.alTocar(nivel);
            }
        }
    }

    public boolean cortar(Vector2 desde, Vector2 hasta){
        boolean cortado = false;
        for (int i = 0; i < cuerdas.size; i++) {
            if (cuerdas.get(i).cortar(desde, hasta)) {
                cortes.push(i + 1);
                cortado = true;
            }
        }
        return cortado;
    }

    public void pulsar(Vector2 punto, Nivel nivel){
        for (GameItems item: items){
            item.darClick(punto, nivel);
        }
    }

    public void dibujarImagenes(SpriteBatch lote) {
        for (GameItems gi : items) {
            gi.dibujarImagen(lote);
        }
        candy.dibujarImagen(lote);
    }

    @Override
    public void dibujar(ShapeRenderer pincel){
        for (Cuerda cuerda : cuerdas) {
            cuerda.dibujar(pincel);
        }
        // Polimorfismo: dibujar() de cada subclase se invoca a traves de la clase base.
        for(GameItems gi : items){
            gi.dibujar(pincel);
        }
        candy.dibujar(pincel);
    }

    public void flotar() {
        cuerpoDulce.setLinearVelocity(0, 0);
        cuerpoDulce.setGravityScale(-0.4f);
        cuerpoDulce.setLinearDamping(1.5f);
        for (Cuerda cuerda : cuerdas) {
            cuerda.flotar(-0.4f);
        }
    }

    public void caer(){
        cuerpoDulce.setGravityScale(1f);
        cuerpoDulce.setLinearDamping(0.05f);
        for (Cuerda cuerda : cuerdas) {
            cuerda.flotar(1f);
        }
    }

    public Caramelo getCaramelo(){
        return candy;
    }

    public int totalCortes() {
        return cortes.measure();
    }

    public String ordenCortes() {
        if (cortes.estaVacia()) {
            return Texto.NINGUNO.get();
        }
        Pila<Integer> aux = new Pila<>();
        while (!cortes.estaVacia()) {
            aux.push(cortes.pop());
        }
        String texto = "";
        while (!aux.estaVacia()) {
            int corte = aux.pop();
            texto += corte + " ";
            cortes.push(corte);
        }
        return texto.trim().replace(" ", " > ");
    }

    @Override
    public boolean verificarVictoria() {
        for (GameItems item : items) {
            if (item.esMeta() && item.tocar(candy.getPosicion())) {
                return true;
            }
        }
        return false;
    }
}
