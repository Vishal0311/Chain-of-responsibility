public abstract class AbstractSupportHandler implements SupportHandler {
    protected SupportHandler nextHandler;

    public SupportHandler setNextHandler(SupportHandler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public void forward(Ticket ticket){
        if(nextHandler!=null){
            nextHandler.handleRequest(ticket);
        }
        else{
            System.out.println("No handler found");
        }
    }


}

