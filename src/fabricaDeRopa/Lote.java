package fabricaDeRopa;
import java.time.LocalDate;

public class Lote {
    private int numeroLote;
    private int numeroPieza;
    private LocalDate fechaFabricacion;
    private Prenda prendaLote;

    public Lote(int numeroLote, int numeroPieza, LocalDate fechaFabricacion, Prenda prendaLote) {
        this.numeroLote = numeroLote;
        this.numeroPieza = numeroPieza;
        this.fechaFabricacion = fechaFabricacion;
        this.prendaLote = prendaLote;
    }

    public Prenda getPrendaLote() {return prendaLote;}
    public int getNumeroLote() {return numeroLote;}
    public int getNumeroPieza() {return numeroPieza;}
    public LocalDate getFechaFabricacion() {return fechaFabricacion;}


    public float getCalcularCostoProduccionLote(){
        float productoLote=0;
        productoLote = numeroPieza * prendaLote.getCostoProduccion();
        return productoLote;
    }

    public float getCalcularPrecioVentaPieza(){
        float costoProduccion = 0;
        costoProduccion = prendaLote.getCostoProduccion() * 1.15f;
        //System.out.print("Precio de venta por una prenda: ");
        return costoProduccion;
    }

    public float getCalcularGananciaVentaLote(){
        float gananciaVenta = 0;
        float precioPrendaLote = prendaLote.getCostoProduccion() * 0.05f;
        gananciaVenta = precioPrendaLote * numeroPieza;
        return gananciaVenta;
    }
}
