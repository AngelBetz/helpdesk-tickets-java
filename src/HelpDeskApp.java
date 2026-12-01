import java.util.*;

public class HelpDeskApp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        TicketDAO dao=new TicketDAO();
        System.out.println("=== Help Desk Tickets ===");
        System.out.println("Proyecto: Luis Angel Benitez Guadarrama - UVEG TI");
        while(true){
            System.out.println("\n1. Crear ticket\n2. Listar abiertos\n3. Asignar ticket\n4. Cerrar ticket\n5. Reporte\n0. Salir");
            System.out.print("Opcion: ");
            String op=sc.nextLine().trim();
            if(op.equals("1")){
                System.out.print("Titulo: "); String titulo=sc.nextLine();
                System.out.print("Descripcion: "); String desc=sc.nextLine();
                System.out.print("Prioridad (BAJA/MEDIA/ALTA/CRITICA): "); String pr=sc.nextLine().trim().toUpperCase();
                System.out.print("Categoria (REDES/HARDWARE/SOFTWARE/CUENTAS/OTRO): "); String cat=sc.nextLine().trim().toUpperCase();
                try{
                    Ticket t=dao.crear(titulo,desc,Ticket.Prioridad.valueOf(pr),Ticket.Categoria.valueOf(cat));
                    System.out.println("Ticket creado: "+t);
                }catch(Exception e){ System.out.println("Datos invalidos, usa valores exactos."); }
            }else if(op.equals("2")){
                var lista=dao.listarAbiertos();
                if(lista.isEmpty()) System.out.println("No hay tickets abiertos.");
                else lista.forEach(System.out::println);
            }else if(op.equals("3")){
                System.out.print("ID ticket: "); int id=Integer.parseInt(sc.nextLine());
                System.out.print("Tecnico: "); String tec=sc.nextLine();
                System.out.println(dao.asignar(id,tec)?"Asignado.":"Ticket no encontrado.");
            }else if(op.equals("4")){
                System.out.print("ID ticket: "); int id=Integer.parseInt(sc.nextLine());
                System.out.print("Solucion: "); String sol=sc.nextLine();
                System.out.println(dao.cerrar(id,sol)?"Ticket cerrado.":"Ticket no encontrado.");
            }else if(op.equals("5")){
                System.out.println("Reporte por estado: "+dao.reporte());
            }else if(op.equals("0")){
                System.out.println("Saliendo..."); break;
            }else{
                System.out.println("Opcion invalida.");
            }
        }
        sc.close();
    }
}
