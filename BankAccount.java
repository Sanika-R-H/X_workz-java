class BankAccount{
private double balance;

BankAccount(){
	System.out.println("BankAccount is created");
}
public double getBalance(){
return balance;
}

public void credit(double amount){
if(amount>0){
balance+=amount;
}
else
System.out.println("Amount cannot be credited");
}

public void debit(double amount){
if(amount<=balance){
balance-=amount;
}
else
System.out.println("Insufficient balance");
}
}


