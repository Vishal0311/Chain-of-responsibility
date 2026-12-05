public interface SupportHandler {
    SupportHandler setNextHandler(SupportHandler handler);
    void handleRequest(Ticket ticket);
}
