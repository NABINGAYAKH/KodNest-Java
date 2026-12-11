package OOPs.Level1;

class MovieTicket {
    String movieName;
    String customerName;
    int numberOfTicket;
    double ticketPrice;

    void calculateTotal() {
        double total = numberOfTicket * ticketPrice;
        System.out.println("Total ticket amount: " + total);
    }

    void movieDetails() {
        System.out.println("Movie name: " + movieName);
        System.out.println("Movie customer name: " + customerName);
        System.out.println("Number of ticket: " + numberOfTicket);
        System.out.println("Ticket price: " + ticketPrice);
    }
}

public class Program7 {
    public static void main(String[] args) {
        MovieTicket m = new MovieTicket();
        m.movieName = "KGF2";
        m.customerName = "Arjun";
        m.numberOfTicket = 1;
        m.ticketPrice = 180.00;

        m.movieDetails();
        m.calculateTotal();
    }

}
