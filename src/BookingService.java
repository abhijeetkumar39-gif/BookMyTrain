import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    private List<Train> trainList = new ArrayList<>();

    private List<Ticket> ticketList = new ArrayList<>();

    //method 1.
    public BookingService()
    {
        trainList.add(new Train(101,"Rajdhani Express","Delhi","Nagpur",100));
        trainList.add(new Train(102,"Garib-Rath Express","Agra","Nagpur",105));
        trainList.add(new Train(103,"Vande-Bharat Express","Kanpur","Nagpur",90));
        trainList.add(new Train(104,"Duranto Express","Patna","Nagpur",70));
        trainList.add(new Train(105,"South-Bihar Express","Bilaspur","Patna",85));
        trainList.add(new Train(106,"Gondia-Barauni","Uslapur","Barauni",90));
    }

    //method 2.
    public List<Train> searchTrain(String source,String destination)
    {
        List<Train> res = new ArrayList<>();
        for(Train train:trainList)
        {
            if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination))
            {
                res.add(train);
            }
        }
        return res;
    }

    //method 3.
    public Ticket bookTicket(User user,int trainId,int seatCount)
    {
        for(Train train:trainList)
        {
            if(train.getTrainId()==trainId)
            {
                Ticket ticket = new Ticket(user,train,seatCount);
                ticketList.add(ticket);
                return ticket;
            }
            else{
                System.out.println("No enough seats available");
                return null;
            }
        }
        System.out.println("Train ID not fount");
        return null;
    }

    //method 4.
    public List<Ticket> getTicketByUser(User user)
    {
        List<Ticket> res = new ArrayList<>();
        for(Ticket ticket :ticketList)
        {
            if(ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                res.add(ticket);
            }
        }
        return res;
    }

    //method 5.
    public boolean cancelTicket(int ticketId,User user)
    {
        Iterator<Ticket> iterator = ticketList.listIterator();
        while(iterator.hasNext())
        {
            Ticket ticket = iterator.next();
            if(ticket.getTicketId()==ticketId &&
            ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                Train train = ticket.getTrain();
                train.cancelSeats(ticket.getSeatBooked());
                iterator.remove();
                System.out.println("Ticket "+ticketId +"cancelled Successfully");
                return true;
            }
        }

        System.out.println("Ticket not found or does not belong to current user");
        return false;
    }

    //method 6.
    public void listAllTrains(){
        System.out.println("List of all trains:");
        for(Train train: trainList)
        {
            System.out.println(train);
        }
    }



}
