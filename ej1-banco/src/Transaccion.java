/**
 * Context: representa una transacción en curso.
 * Mantiene una referencia a la estrategia (OperacionBancaria) y permite
 * cambiarla en cualquier momento antes de confirmar.
 */
public class Transaccion {
    private OperacionBancaria operacion;
    private double importe;
    private boolean confirmada;

    public Transaccion(OperacionBancaria operacion, double importe) {
        this.operacion = operacion;
        this.importe = importe;
    }

    /** Cambia el tipo de operación. Solo es posible antes de confirmar. */
    public void setOperacion(OperacionBancaria operacion) {
        if (confirmada) {
            throw new IllegalStateException("La transacción ya fue confirmada");
        }
        System.out.println("  Se cambia la operación de " + this.operacion.getNombre() + " a " + operacion.getNombre());
        this.operacion = operacion;
    }

    public void setImporte(double importe) {
        if (confirmada) {
            throw new IllegalStateException("La transacción ya fue confirmada");
        }
        this.importe = importe;
    }

    /** Confirma la transacción delegando la ejecución en la estrategia elegida. */
    public boolean confirmar() {
        if (confirmada) {
            throw new IllegalStateException("La transacción ya fue confirmada");
        }
        confirmada = operacion.ejecutar(importe);
        return confirmada;
    }

    public OperacionBancaria getOperacion() { return operacion; }
    public boolean isConfirmada() { return confirmada; }
}
