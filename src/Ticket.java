public class Ticket {
    private String ticketId;
    private int ticketLevel;
    private String ticketName;

    public Ticket(String ticketId, int ticketLevel, String ticketName) {
        this.ticketId = ticketId;
        this.ticketLevel = ticketLevel;
        this.ticketName = ticketName;
    }

    public int getTicketLevel() {
        return ticketLevel;
    }

    public void setTicketLevel(int ticketLevel) {
        this.ticketLevel = ticketLevel;
    }

    public String getTicketName() {
        return ticketName;
    }

    public void setTicketName(String ticketName) {
        this.ticketName = ticketName;
    }

    @Override
    public String toString() {
        return "Ticket is: " +
                "ticketId='" + ticketId + '\'' +
                ", ticketLevel=" + ticketLevel +
                ", ticketName='" + ticketName + '\'';

    }
}
