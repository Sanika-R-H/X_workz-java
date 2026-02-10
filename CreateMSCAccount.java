class CreateMSCAccount{
	public static void main(String[] msc){
		createAccount("Induvidual","XWorkz","Sanika","RH","sanikarhhuggi@gmail.com","sanikarh","qwerty","qwerty",false);
	}
		static void createAccount(String accountType,String companyName,String firstName,String lastName,String email,String userName,String password,String repeatPass,boolean emailOffers){
		
		System.out.println("Account Type:"+accountType);
		System.out.println("Company Name :"+companyName);
		System.out.println("First Name:"+firstName);
		System.out.println("Last Name:"+lastName);
		System.out.println("Email :"+email);
		System.out.println("Password :"+password);
		System.out.println("Repeat Password :"+repeatPass);
		System.out.println("Email Offers :"+emailOffers);
	}
}