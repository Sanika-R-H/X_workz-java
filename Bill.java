class Bill{
	//non-static variables
	int billId;
	double billAmount;
	String billInvoiceNo;
	String billIssueDate;
	String billDuedate;
	boolean isBillOverDue;
	boolean isLatestBill;
	boolean isFinalBill;

Bill(){	//constructor
System.out.println("Constructor is invoked");
}

//non-static method
void printBillDetails(){
System.out.println("fetching bill details....");
}
}