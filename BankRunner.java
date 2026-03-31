class BankRunner {
public static void main(String[] args){

Bank b1 = new Bank();
b1.setAccountNumber(1001);
b1.setAccountHolderName("Sanika");
b1.setBankName("SBI");
b1.setBranch("Bangalore");
b1.setBalance(50000);
b1.setAccountType("Savings");
b1.setIsActive(true);
System.out.println(b1.getAccountNumber());
System.out.println(b1.getAccountHolderName());
System.out.println(b1.getBankName());
System.out.println(b1.getBranch());
System.out.println(b1.getBalance());
System.out.println(b1.getAccountType());
System.out.println(b1.getIsActive());
System.out.println();

Bank b2 = new Bank();
b2.setAccountNumber(1002);
b2.setAccountHolderName("Rahul");
b2.setBankName("HDFC");
b2.setBranch("Mumbai");
b2.setBalance(75000);
b2.setAccountType("Current");
b2.setIsActive(true);
System.out.println(b2.getAccountNumber());
System.out.println(b2.getAccountHolderName());
System.out.println(b2.getBankName());
System.out.println(b2.getBranch());
System.out.println(b2.getBalance());
System.out.println(b2.getAccountType());
System.out.println(b2.getIsActive());
System.out.println();

Bank b3 = new Bank();
b3.setAccountNumber(1003);
b3.setAccountHolderName("Bhuvana");
b3.setBankName("ICICI");
b3.setBranch("Chennai");
b3.setBalance(30000);
b3.setAccountType("Savings");
b3.setIsActive(false);
System.out.println(b3.getAccountNumber());
System.out.println(b3.getAccountHolderName());
System.out.println(b3.getBankName());
System.out.println(b3.getBranch());
System.out.println(b3.getBalance());
System.out.println(b3.getAccountType());
System.out.println(b3.getIsActive());
System.out.println();

Bank b4 = new Bank();
b4.setAccountNumber(1004);
b4.setAccountHolderName("Kishan");
b4.setBankName("Axis");
b4.setBranch("Delhi");
b4.setBalance(90000);
b4.setAccountType("Current");
b4.setIsActive(true);
System.out.println(b4.getAccountNumber());
System.out.println(b4.getAccountHolderName());
System.out.println(b4.getBankName());
System.out.println(b4.getBranch());
System.out.println(b4.getBalance());
System.out.println(b4.getAccountType());
System.out.println(b4.getIsActive());
System.out.println();

Bank b5 = new Bank();
b5.setAccountNumber(1005);
b5.setAccountHolderName("Moulya");
b5.setBankName("Canara");
b5.setBranch("Mysore");
b5.setBalance(45000);
b5.setAccountType("Savings");
b5.setIsActive(true);
System.out.println(b5.getAccountNumber());
System.out.println(b5.getAccountHolderName());
System.out.println(b5.getBankName());
System.out.println(b5.getBranch());
System.out.println(b5.getBalance());
System.out.println(b5.getAccountType());
System.out.println(b5.getIsActive());
System.out.println();

}
}