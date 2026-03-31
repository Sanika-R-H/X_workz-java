class OrderDetails {
private int orderId;
private String customerName;
private String productName;
private double amount;
private String orderDate;
private String status;
private boolean isDelivered;

public void setOrderId(int orderId){
	this.orderId = orderId;
}
public int getOrderId(){
	return this.orderId;
}

public void setCustomerName(String customerName){
	this.customerName = customerName;
}
public String getCustomerName(){
	return this.customerName;
}

public void setProductName(String productName){
	this.productName = productName;
}
public String getProductName(){
	return this.productName;
}

public void setAmount(double amount){
	this.amount = amount;
}
public double getAmount(){
	return this.amount;
}

public void setOrderDate(String orderDate){
	this.orderDate = orderDate;
}
public String getOrderDate(){
	return this.orderDate;
}

public void setStatus(String status){
	this.status = status;
}
public String getStatus(){
	return this.status;
}

public void setIsDelivered(boolean isDelivered){
	this.isDelivered = isDelivered;
}
public boolean getIsDelivered(){
	return this.isDelivered;
}
}