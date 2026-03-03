class BillExecutor{
public static void main(String[] airtel){
	
//className referenceName=new className();   constructor invokation
Bill bill=new Bill();
bill.billId=1;			//initialization of non static variables
bill.billAmount=289.89;
bill.billInvoiceNo="H126";
bill.billIssueDate="02-03-2026";
bill.billDuedate="03-04-2026";
bill.isBillOverDue=false;
bill.isLatestBill=true;
bill.isFinalBill=true;
bill.printBillDetails();			//method invokation for non static methods
System.out.println("Bill id is :"+bill.billId);


Bill secondBill=new Bill();
secondBill.billId=2;
secondBill.billAmount=865.98;
}
}