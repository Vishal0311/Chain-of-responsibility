public class SeniorSupport extends AbstractSupportHandler{


    @Override
    public void handleRequest(Ticket ticket) {
        if(canHandle(ticket.getTicketLevel())){
            System.out.println("Senior support is handling your ticket.");
            System.out.println(ticket.toString());
        }
        else{
            forward(ticket);
        }
    }
    public boolean canHandle(int ticketId){
        return ticketId==2;
    }
}
