class DmatAccountRunner {
public static void main(String[] args){

DmatAccount d1 = new DmatAccount();
d1.setAccountNumber(8001);
d1.setHolderName("Amit Shah");
d1.setDepository("NSDL");
d1.setBrokerName("Zerodha");
d1.setBalance(55000.75);
d1.setOpeningDate("10-01-2024");
d1.setIsActive(true);
System.out.println(d1.getAccountNumber());
System.out.println(d1.getHolderName());
System.out.println(d1.getDepository());
System.out.println(d1.getBrokerName());
System.out.println(d1.getBalance());
System.out.println(d1.getOpeningDate());
System.out.println(d1.getIsActive());
System.out.println();

DmatAccount d2 = new DmatAccount();
d2.setAccountNumber(8002);
d2.setHolderName("Rahul V");
d2.setDepository("CDSL");
d2.setBrokerName("Upstox");
d2.setBalance(12000.50);
d2.setOpeningDate("15-02-2024");
d2.setIsActive(true);
System.out.println(d2.getAccountNumber());
System.out.println(d2.getHolderName());
System.out.println(d2.getDepository());
System.out.println(d2.getBrokerName());
System.out.println(d2.getBalance());
System.out.println(d2.getOpeningDate());
System.out.println(d2.getIsActive());
System.out.println();

DmatAccount d3 = new DmatAccount();
d3.setAccountNumber(8003);
d3.setHolderName("Suresh R");
d3.setDepository("NSDL");
d3.setBrokerName("Groww");
d3.setBalance(0.0);
d3.setOpeningDate("01-03-2024");
d3.setIsActive(false);
System.out.println(d3.getAccountNumber());
System.out.println(d3.getHolderName());
System.out.println(d3.getDepository());
System.out.println(d3.getBrokerName());
System.out.println(d3.getBalance());
System.out.println(d3.getOpeningDate());
System.out.println(d3.getIsActive());
System.out.println();

DmatAccount d4 = new DmatAccount();
d4.setAccountNumber(8004);
d4.setHolderName("Priya K");
d4.setDepository("CDSL");
d4.setBrokerName("AngelOne");
d4.setBalance(250000.0);
d4.setOpeningDate("20-03-2024");
d4.setIsActive(true);
System.out.println(d4.getAccountNumber());
System.out.println(d4.getHolderName());
System.out.println(d4.getDepository());
System.out.println(d4.getBrokerName());
System.out.println(d4.getBalance());
System.out.println(d4.getOpeningDate());
System.out.println(d4.getIsActive());
System.out.println();

DmatAccount d5 = new DmatAccount();
d5.setAccountNumber(8005);
d5.setHolderName("Vikram S");
d5.setDepository("NSDL");
d5.setBrokerName("ICICI Direct");
d5.setBalance(4500.25);
d5.setOpeningDate("25-03-2024");
d5.setIsActive(true);
System.out.println(d5.getAccountNumber());
System.out.println(d5.getHolderName());
System.out.println(d5.getDepository());
System.out.println(d5.getBrokerName());
System.out.println(d5.getBalance());
System.out.println(d5.getOpeningDate());
System.out.println(d5.getIsActive());
System.out.println();

}
}