class TicketDetails {
private int ticketId;
private String passengerName;
private String source;
private String destination;
private double fare;
private String travelDate;
private boolean isConfirmed;

public void setTicketId(int ticketId){
	this.ticketId = ticketId;
}
public int getTicketId(){
	return this.ticketId;
}

public void setPassengerName(String passengerName){
	this.passengerName = passengerName;
}
public String getPassengerName(){
	return this.passengerName;
}

public void setSource(String source){
	this.source = source;
}
public String getSource(){
	return this.source;
}

public void setDestination(String destination){
	this.destination = destination;
}
public String getDestination(){
	return this.destination;
}

public void setFare(double fare){
	this.fare = fare;
}
public double getFare(){
	return this.fare;
}

public void setTravelDate(String travelDate){
	this.travelDate = travelDate;
}
public String getTravelDate(){
	return this.travelDate;
}

public void setIsConfirmed(boolean isConfirmed){
	this.isConfirmed = isConfirmed;
}
public boolean getIsConfirmed(){
	return this.isConfirmed;
}
}