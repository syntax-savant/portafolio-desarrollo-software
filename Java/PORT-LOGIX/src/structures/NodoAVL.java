
package structures;

import model.AgenteAduanero;


public class NodoAVL {
    AgenteAduanero agente;
    int altura;
    NodoAVL izquierdo, derecho;

    public NodoAVL(AgenteAduanero agente) {
        this.agente = agente;
        this.altura = 1;
    }
}
