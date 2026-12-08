package jr.cutrope.game.Niveles;

import jr.cutrope.Main;
import jr.cutrope.game.Partida;

public enum Listado {
    UNO{
        public Nivel crear(Main juego, Partida partida){
            return new Nivel1(juego, partida);
        }
    },
    DOS{
        public Nivel crear(Main juego, Partida partida){
            return new Nivel2(juego, partida);
        }
    },
    TRES{
        public Nivel crear(Main juego, Partida partida){
            return new Nivel3(juego, partida);
        }
    },
    CUATRO{
        public Nivel crear(Main juego, Partida partida){
            return new Nivel4(juego, partida);
        }
    },
    CINCO{
        public Nivel crear(Main juego, Partida partida){
            return new Nivel5(juego, partida);
        }
    };

    // Polimorfismo y abstracto: cada constante del enum crea su propio nivel; el mapa solo conoce el tipo Nivel.
    public abstract Nivel crear(Main juego, Partida partida);
}
