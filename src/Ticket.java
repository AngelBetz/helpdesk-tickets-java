public class Ticket {
    public enum Prioridad { BAJA, MEDIA, ALTA, CRITICA }
    public enum Categoria { REDES, HARDWARE, SOFTWARE, CUENTAS, OTRO }
    public enum Estado { ABIERTO, ASIGNADO, EN_PROCESO, CERRADO }

    private int id;
    private String titulo;
    private String descripcion;
    private Prioridad prioridad;
    private Categoria categoria;
    private Estado estado;
    private String asignadoA;
    private String solucion;

    public Ticket(int id, String titulo, String descripcion, Prioridad prioridad, Categoria categoria) {
        this.id=id; this.titulo=titulo; this.descripcion=descripcion;
        this.prioridad=prioridad; this.categoria=categoria;
        this.estado=Estado.ABIERTO;
    }
    public int getId(){return id;}
    public String getTitulo(){return titulo;}
    public String getDescripcion(){return descripcion;}
    public Prioridad getPrioridad(){return prioridad;}
    public Categoria getCategoria(){return categoria;}
    public Estado getEstado(){return estado;}
    public void setEstado(Estado e){this.estado=e;}
    public String getAsignadoA(){return asignadoA;}
    public void setAsignadoA(String a){this.asignadoA=a;}
    public String getSolucion(){return solucion;}
    public void setSolucion(String s){this.solucion=s;}
    public String toString(){
        return String.format("#%d [%s] %s | %s/%s | Asignado: %s", id, estado, titulo, categoria, prioridad, asignadoA==null?"Sin asignar":asignadoA);
    }
}
