class SubscriptionDetails {
private int subscriptionId;
private String userName;
private String serviceName;
private double price;
private String startDate;
private String endDate;
private boolean isActive;

public void setSubscriptionId(int subscriptionId){
	this.subscriptionId = subscriptionId;
}
public int getSubscriptionId(){
	return this.subscriptionId;
}

public void setUserName(String userName){
	this.userName = userName;
}
public String getUserName(){
	return this.userName;
}

public void setServiceName(String serviceName){
	this.serviceName = serviceName;
}
public String getServiceName(){
	return this.serviceName;
}

public void setPrice(double price){
	this.price = price;
}
public double getPrice(){
	return this.price;
}

public void setStartDate(String startDate){
	this.startDate = startDate;
}
public String getStartDate(){
	return this.startDate;
}

public void setEndDate(String endDate){
	this.endDate = endDate;
}
public String getEndDate(){
	return this.endDate;
}

public void setIsActive(boolean isActive){
	this.isActive = isActive;
}
public boolean getIsActive(){
	return this.isActive;
}
}