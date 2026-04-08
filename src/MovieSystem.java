import java.util.Scanner;
public class MovieSystem {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        MovieBooking mb = null;
        int choice;

        do
        {
            System.out.println("\n--- MOVIE BOOKING SYSTEM ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Bill");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Movie Name: ");
                    String movie = sc.nextLine();

                    System.out.print("Enter Number of Tickets: ");
                    int tickets = sc.nextInt();

                    System.out.print("Enter Price per Ticket: ");
                    double price = sc.nextDouble();

                    mb = new MovieBooking(name, movie, tickets, price);
                    mb.bookTicket();
                    break;
                }

                case 2:
                {
                    if(mb != null)
                        mb.showBill();
                    else
                        System.out.println("No booking yet!");
                    break;
                }

                case 3:
                {
                    System.out.println("Thank you!");
                    break;
                }

                default:
                {
                    System.out.println("Invalid choice!");
                }
            }

        } while(choice != 3);
        
    }
}
