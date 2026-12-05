public class Main {
    public static void main(String[] args) {
        SupportHandler juniorSupport = new JuniorSupport();
        SupportHandler seniorSupport = new SeniorSupport();
        SupportHandler managerSupport = new ManagerSupport();

        juniorSupport.setNextHandler(seniorSupport).setNextHandler(managerSupport);
        Ticket ticket = new Ticket("1", 2, "Payment Failure");
        juniorSupport.handleRequest(ticket);
    }
}