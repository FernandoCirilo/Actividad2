package fabricaDeRopa;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
        Prenda prenda1 = new Prenda("Casual", "Algodón", 100.0f, "Masculino", "Invierno");
        Lote lote1 = new Lote(1, 20, LocalDate.of(2026,11,5), prenda1);
        Lote lote2 = new Lote(2, 30, LocalDate.of(2026, 11,20), prenda1);

        System.out.println(prenda1);

        float precioVentaPieza = lote1.getCalcularPrecioVentaPieza();
        System.out.println("Precio de venta por la prenda1");
        System.out.println(precioVentaPieza);

        float costoProduccion = lote1.getCalcularCostoProduccionLote();
        System.out.println("Costo de produccion del lote1 que contiene la prenda1");
        System.out.println(costoProduccion);

        float gananciaVentaLote = lote1.getCalcularGananciaVentaLote();
        System.out.println("Ganancia de la venta del lote1");
        System.out.println(gananciaVentaLote);

        System.out.println();
        System.out.println(prenda1);

        float precioVentaPieza2 = lote2.getCalcularPrecioVentaPieza();
        System.out.println("Precio de venta por la prenda1");
        System.out.println(precioVentaPieza2);

        float costoProduccion2 = lote2.getCalcularCostoProduccionLote();
        System.out.println("Costo de produccion del lote1 que contiene la prenda1");
        System.out.println(costoProduccion2);

        float gananciaVentaLote2 = lote2.getCalcularGananciaVentaLote();
        System.out.println("Ganancia de la venta del lote2");
        System.out.println(gananciaVentaLote2);
    }
}