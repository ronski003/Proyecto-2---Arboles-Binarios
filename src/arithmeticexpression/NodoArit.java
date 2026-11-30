package arithmeticexpression;
/**
 * @author Montiel Montejano Francisco Javier, Ochoa Ventura Luis Roberto y Gutierrez Contreras Angel Uriel
 * NodoArit
 */
public class NodoArit {
    private String valor;
    private NodoArit hijoIzq;
    private NodoArit hijoDer;
/**
 * Constructor
 */
    public NodoArit(){
        this.valor = "";
        this.hijoIzq = null;
        this.hijoDer = null;
    }
/**
 * getter
 * @return valor
 */
    public String getValor() {
        return valor;
    }
/**
 * setter
 * @param valor valor
 */
    public void setValor(String valor) {
        this.valor = valor;
    }
/**
 * getter
 * @return nodo hijo izquierdo
 */
    public NodoArit getHijoizq() {
        return hijoIzq;
    }
/**
 * setter hijo
 * @param hijoIzq recibe el hijo
 */
    public void setHijoizq(NodoArit hijoIzq) {
        this.hijoIzq = hijoIzq;
    }
/**
 * getter nodo hijoDer
 * @return retorna el hijo derecho
 */
    public NodoArit getHijoder() {
        return hijoDer;
    }
/**
 * setter
 * @param hijoDer recibe el hijo derecho
 */
    public void setHijoder(NodoArit hijoDer) {
        this.hijoDer = hijoDer;
    }  
}

