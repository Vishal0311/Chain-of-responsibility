public class ManagerSupport extends AbstractSupportHandler{


    @Override
    public void handleRequest(Ticket ticket) {
        if(canHandle(ticket.getTicketLevel())){
            System.out.println("Manager is handling your ticket.");
            System.out.println(ticket.toString());
        }
        else{
            forward(ticket);
        }
    }
    public boolean canHandle(int ticketId){
        if(ticketId==5){
            System.out.println("Ticket level too high for manager");
            return false;
        }
        return ticketId==3;
    }
}
