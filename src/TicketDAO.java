import java.util.*;

public class TicketDAO {
    private Map<Integer,Ticket> tickets=new HashMap<>();
    private int nextId=1;
    public Ticket crear(String titulo,String desc,Ticket.Prioridad p,Ticket.Categoria c){
        Ticket t=new Ticket(nextId++,titulo,desc,p,c);
        tickets.put(t.getId(),t);
        return t;
    }
    public List<Ticket> listarAbiertos(){
        List<Ticket> l=new ArrayList<>();
        for(Ticket t:tickets.values()) if(t.getEstado()!=Ticket.Estado.CERRADO) l.add(t);
        l.sort(Comparator.comparingInt(Ticket::getId));
        return l;
    }
    public List<Ticket> listarTodos(){
        List<Ticket> l=new ArrayList<>(tickets.values());
        l.sort(Comparator.comparingInt(Ticket::getId));
        return l;
    }
    public Ticket buscar(int id){return tickets.get(id);}
    public boolean asignar(int id,String tecnico){
        Ticket t=tickets.get(id); if(t==null) return false;
        t.setAsignadoA(tecnico); t.setEstado(Ticket.Estado.ASIGNADO); return true;
    }
    public boolean cerrar(int id,String solucion){
        Ticket t=tickets.get(id); if(t==null) return false;
        t.setSolucion(solucion); t.setEstado(Ticket.Estado.CERRADO); return true;
    }
    public Map<Ticket.Estado,Integer> reporte(){
        Map<Ticket.Estado,Integer> m=new EnumMap<>(Ticket.Estado.class);
        for(Ticket.Estado e:Ticket.Estado.values()) m.put(e,0);
        for(Ticket t:tickets.values()) m.put(t.getEstado(), m.get(t.getEstado())+1);
        return m;
    }
}
