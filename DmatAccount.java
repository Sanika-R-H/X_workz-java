class DmatAccount {
private int accountNumber;
private String holderName;
private String depository;
private String brokerName;
private double balance;
private String openingDate;
private boolean isActive;

public void setAccountNumber(int accountNumber){
	this.accountNumber = accountNumber;
}
public int getAccountNumber(){
	return this.accountNumber;
}

public void setHolderName(String holderName){
	this.holderName = holderName;
}
public String getHolderName(){
	return this.holderName;
}

public void setDepository(String depository){
	this.depository = depository;
}
public String getDepository(){
	return this.depository;
}

public void setBrokerName(String brokerName){
	this.brokerName = brokerName;
}
public String getBrokerName(){
	return this.brokerName;
}

public void setBalance(double balance){
	this.balance = balance;
}
public double getBalance(){
	return this.balance;
}

public void setOpeningDate(String openingDate){
	this.openingDate = openingDate;
}
public String getOpeningDate(){
	return this.openingDate;
}

public void setIsActive(boolean isActive){
	this.isActive = isActive;
}
public boolean getIsActive(){
	return this.isActive;
}
}