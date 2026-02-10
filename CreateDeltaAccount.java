class CreateDeltaAccount{
	public static void main(String[] airlines){
		createAccount("Sanika","RH","August",28,2004,"Female",9110464423L,"Sanikarh");
	}
		 static void createAccount(String firstName,String lastName,String dobMonth,int dobDay,int dobYear,String gender,long phoneNumber,String userName){
		System.out.println("First Name:"+firstName);
  System.out.println("Last Name:"+lastName);
  System.out.println("Date of Birth:"+dobDay);
  System.out.println("Month of Birth :"+dobMonth);
  System.out.println("Year of Birth :"+dobYear);
  System.out.println("Gender :"+gender);
  System.out.println("Phone No :"+phoneNumber);
  System.out.println("User Name :"+userName);
	}
}