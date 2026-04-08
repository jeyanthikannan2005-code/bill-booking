
public class MovieBooking extends Person implements Booking
{
    String movieName;
    int tickets;
    double price;
    MovieBooking(String name,String movieName,int tickets,double price)
    {
        super(name);
        this.movieName=movieName;
        this.tickets=tickets;
        this.price=price;
    }

    @Override
    public void bookTicket() {
        System.out.println("THE TICKET IS BOOKED SUCCESSFULLY");
    }

    @Override
    public void showBill() {
        double total=tickets*price;
        System.out.println("\n--- BILL ---");
        System.out.println("Name: " + name);
        System.out.println("Movie: " + movieName);
        System.out.println("Tickets: " + tickets);
        System.out.println("Price per ticket: " + price);
        System.out.println("Total: " + total);
    }
}
