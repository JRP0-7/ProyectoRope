package jr.cutrope.core;

import jr.cutrope.Main;
import jr.cutrope.UI.ScreenBase;

public class ScreenNavigator {
    // Pila: pila de navegacion: avanzar() apila la pantalla, regresar() la desapila y muestra la anterior.
    Pila<ScreenBase> vistas = new Pila<>();
    Main principal;

    public ScreenNavigator(Main principal) {
        this.principal = principal;
    }

    public void avanzar(ScreenBase vista) {
        vistas.push(vista);
        principal.setScreen(vista);
    }

    public void regresar() {
        if (vistas.measure() > 1) {
            ScreenBase aux = vistas.pop();
            principal.setScreen(vistas.peek());
            aux.dispose();
        }
    }

    public void reiniciar(ScreenBase vista) {
        principal.setScreen(vista);
        while (!vistas.estaVacia()) {
            vistas.pop().dispose();
        }
        vistas.push(vista);
    }

}
