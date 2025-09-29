package iestr.frm.terminal;

public class Movil extends Terminal {
    Tarifa nombre;
    private float coste;
    private int tiempoDeConversacion;


    public Movil(String numero, Tarifa nombre) {
        super(numero);
        this.nombre = nombre;
    }


    @Override
    public void llama(Terminal t, int segundosDeLlamada) {
        super.llama(t, segundosDeLlamada);

        coste+=(segundosDeLlamada/60f)*nombre.coste;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Nº ");
        sb.append(getNumero()).append(" - ");
        sb.append(getTiempoDeConversacion()).append("s de conversación - tarificados ");
        sb.append(String.format("%.2f",coste)).append(" euros");
        return sb.toString();
    }
}
