class BankAccExecutor{
	public static void main(String[] args){
	BankAccount bankAccount=new SavingsAccount();
	double availableBalance=bankAccount.getBalance();
	System.out.println("The Current Balance is: "+availableBalance);
	bankAccount.credit(799);
	availableBalance=bankAccount.getBalance();
	System.out.println("The Current Balance is: "+availableBalance);
	System.out.println("Amount is credited");

	bankAccount.debit(200);
	availableBalance=bankAccount.getBalance();
	System.out.println("The Current Balance is: "+availableBalance);
	System.out.println("Amount is debited");

	}
	}
