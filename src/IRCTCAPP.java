import java.util.List;
import java.util.Scanner;

public class IRCTCAPP {

    private final Scanner sc = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        new IRCTCAPP().start();//start method call
    }

    //App starting method
    public void start()
    {
        System.out.println("\n----------Welcome to IRCTC APP-------------");
      if(!userService.isLoggedIn())
      {
          System.out.println("1. Register & Login:");
//          System.out.println("2. Login:");
          System.out.println("2. Exit:");
          System.out.println("Enter Choice:");
          int choice = sc.nextInt();

          switch(choice)
          {
              case 1 -> registerAndLogin();
//              case 2 -> login();
              case 2 -> exitApp();
              default -> System.out.println("Invalid Choice.");
          }
      }
      else {
         showUserMenu();
      }
    }

    //register method
    public void registerAndLogin()
    {
        System.out.println("Enter username: ");
        String username = sc.next();
        System.out.println("Enter password: ");
        String password = sc.next();

        System.out.println("Enter Full Name: ");
        sc.nextLine();
        String fullName = sc.nextLine();

        System.out.println("Enter contact: ");
        String contact = sc.next();

        userService.registerUser(username,password,fullName,contact);
        userService.loginUser(username,password);

        showUserMenu();
    }

    //login method
    public void login(){
        System.out.println("Enter username: ");
        String username = sc.next();
        System.out.println("Enter password: ");
        String password = sc.next();
        userService.loginUser(username,password);
    }

    //showUserMenu method
    public void showUserMenu()
    {
        while(userService.isLoggedIn())
        {
            System.out.println("\n-------- User Menu --------- ");
            System.out.println("1. Search Trains:");
            System.out.println("2. Book Ticket:");
            System.out.println("3. View My Tickets:");
            System.out.println("4. Cancel Tickets:");
            System.out.println("5. View All Trains:");
            System.out.println("6. Logout:");
            System.out.println("Enter Choice");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyticket();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listAllTrains();
                case 6 -> userService.logOutUser();
                default -> System.out.println("Invalid Choice.");


            }
        }
    }

    public void searchTrain()
    {
        System.out.println("Enter source station:");
        String source = sc.next();
        System.out.println("Enter destination station:");
        String destination = sc.next();

        List<Train> trains = bookingService.searchTrain(source,destination);
        if(trains.isEmpty())
        {
            System.out.println("No Trains Found between "+source + " and "+destination);
            return;
        }
        System.out.println("Trains Found:");
        for(Train train:trains){
            System.out.println(train);
        }

        System.out.println("Do you want to book ticket ? (yes/no):");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter Train ID to book:");
            int trainID = sc.nextInt();
            System.out.println("Enter number of seats to book:");
            int seats = sc.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainID,seats);
            if(ticket!=null)
            {
                System.out.println("Booking successful!");
                System.out.println(ticket);
            }
        }
        else{
            System.out.println("Returning to user menu.....");
        }
    }

    //method for book ticket
    public void bookTicket(){
        System.out.println("Enter source station:");
        String source = sc.next();
        System.out.println("Enter destination station:");
        String destination = sc.next();
        List<Train> trains = bookingService.searchTrain(source,destination);
        if(trains.isEmpty())
        {
            System.out.println("No Trains available for booking");
            return;
        }
        System.out.println("Available Trains:");
        for(Train train:trains){
            System.out.println(train);
        }

        System.out.println("Enter Train ID to book:");
        int trainID = sc.nextInt();
        System.out.println("Enter number of seats to book:");
        int seats = sc.nextInt();

        Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainID,seats);
        if(ticket!=null)
        {
            System.out.println("Booking successful!");
            System.out.println(ticket);
        }

    }

    //method->view my ticket
    public void viewMyticket()
    {
        List<Ticket> ticketByUser = bookingService.getTicketByUser(userService.getCurrentUser());
        if(ticketByUser.isEmpty())
        {
            System.out.println("No Ticket Booked Yet");
        }
        else{
            System.out.println("Your Tickets:");
            for(Ticket ticket:ticketByUser){
                System.out.println(ticket);
            }
        }
    }

    //method-> cancel ticket
    public void cancelTicket()
    {
        System.out.println("Enter Ticket ID to cancel:");
        int ticketID = sc.nextInt();
        bookingService.cancelTicket(ticketID,userService.getCurrentUser());
    }

    //exitApp method
    public void exitApp()
    {
        System.out.println("Thank you for using IRCTC App.");
        System.exit(0);
    }

}
