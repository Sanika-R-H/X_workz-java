class TicketDetailsRunner {
public static void main(String[] args){

TicketDetails t1 = new TicketDetails();
t1.setTicketId(1);
t1.setPassengerName("Sanika");
t1.setSource("Bangalore");
t1.setDestination("Mumbai");
t1.setFare(2500);
t1.setTravelDate("10-03-2026");
t1.setIsConfirmed(true);
System.out.println(t1.getTicketId());
System.out.println(t1.getPassengerName());
System.out.println(t1.getSource());
System.out.println(t1.getDestination());
System.out.println(t1.getFare());
System.out.println(t1.getTravelDate());
System.out.println(t1.getIsConfirmed());
System.out.println();

TicketDetails t2 = new TicketDetails();
t2.setTicketId(2);
t2.setPassengerName("Sanjana");
t2.setSource("Delhi");
t2.setDestination("Chennai");
t2.setFare(3200);
t2.setTravelDate("11-03-2026");
t2.setIsConfirmed(false);
System.out.println(t2.getTicketId());
System.out.println(t2.getPassengerName());
System.out.println(t2.getSource());
System.out.println(t2.getDestination());
System.out.println(t2.getFare());
System.out.println(t2.getTravelDate());
System.out.println(t2.getIsConfirmed());
System.out.println();

TicketDetails t3 = new TicketDetails();
t3.setTicketId(3);
t3.setPassengerName("Usha");
t3.setSource("Hyderabad");
t3.setDestination("Pune");
t3.setFare(1800);
t3.setTravelDate("12-03-2026");
t3.setIsConfirmed(true);
System.out.println(t3.getTicketId());
System.out.println(t3.getPassengerName());
System.out.println(t3.getSource());
System.out.println(t3.getDestination());
System.out.println(t3.getFare());
System.out.println(t3.getTravelDate());
System.out.println(t3.getIsConfirmed());
System.out.println();

TicketDetails t4 = new TicketDetails();
t4.setTicketId(4);
t4.setPassengerName("Abhishek");
t4.setSource("Kolkata");
t4.setDestination("Bangalore");
t4.setFare(4000);
t4.setTravelDate("13-03-2026");
t4.setIsConfirmed(true);
System.out.println(t4.getTicketId());
System.out.println(t4.getPassengerName());
System.out.println(t4.getSource());
System.out.println(t4.getDestination());
System.out.println(t4.getFare());
System.out.println(t4.getTravelDate());
System.out.println(t4.getIsConfirmed());
System.out.println();

TicketDetails t5 = new TicketDetails();
t5.setTicketId(5);
t5.setPassengerName("Channu");
t5.setSource("Goa");
t5.setDestination("Mumbai");
t5.setFare(1500);
t5.setTravelDate("14-03-2026");
t5.setIsConfirmed(false);
System.out.println(t5.getTicketId());
System.out.println(t5.getPassengerName());
System.out.println(t5.getSource());
System.out.println(t5.getDestination());
System.out.println(t5.getFare());
System.out.println(t5.getTravelDate());
System.out.println(t5.getIsConfirmed());
System.out.println();

}
}