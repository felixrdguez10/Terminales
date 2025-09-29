package iestr.frm.terminal;

public enum Tarifa {
    BARATA("mono",0.06f),
    MEDIA("rata",0.12f),
    CARA("bisonte",0.3f);
      final float coste;
    public final String nombre;

    Tarifa( String nombre,float coste) {
        this.coste = coste;
        this.nombre = nombre;
    }

    public float getCoste() {
        return coste;
    }
}

