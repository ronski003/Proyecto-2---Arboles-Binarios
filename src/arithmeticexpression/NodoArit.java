package arithmeticexpression;

public class NodoArit {
    private String valor;
    private NodoArit hijoIzq;
    private NodoArit hijoDer;

    public NodoArit(){
        this.valor = "";
        this.hijoIzq = null;
        this.hijoDer = null;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public NodoArit getHijoizq() {
        return hijoIzq;
    }

    public void setHijoizq(NodoArit hijoIzq) {
        this.hijoIzq = hijoIzq;
    }

    public NodoArit getHijoder() {
        return hijoDer;
    }

    public void setHijoder(NodoArit hijoDer) {
        this.hijoDer = hijoDer;
    }

    
    
    
    
}
}
