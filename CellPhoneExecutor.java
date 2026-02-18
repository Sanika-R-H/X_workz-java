class CellPhoneExecutor{
public static void main(String[] args){
	String contactName = "Sanika";
long ref=CellPhone.getContactNumber(contactName);
System.out.println("The contact number of "+contactName+" is : "+ref);
}
}