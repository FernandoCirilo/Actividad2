package fabricaDeRopa;

public class Prenda {
    private String modelo;
    private String tela;
    private float costoProduccion;
    private String genero;
    private String temporada;

    public Prenda(String modelo, String tela, float costoProduccion, String genero, String temporada){
        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.genero = genero;
        this.temporada = temporada;
    }

    public String getModelo() {return modelo;}
    public String getTela() {return tela;}
    public float getCostoProduccion() {return costoProduccion;}
    public String getGenero() {return genero;}
    public String getTemporada() {return temporada;}

    @Override
    public String toString() {
        return "Prenda{" +
                "modelo='" + modelo +
                ", tela='" + tela +
                ", costoProduccion=" + costoProduccion +
                ", genero='" + genero +
                ", temporada='" + temporada +
                '}';
    }
}
