class CreateInstaAccount{
	public static void main(String[] insta){
		createAccount("sanikarhhuggi@gmail.com","ydekhdss","August",28,2004,"Sanika RH","sanikarh");
	}
		static void createAccount(String MobileNumberOrEmail,String password,String dobMonth,int dobDay,int dobYear,String fullName,String userName){
		
		System.out.println("Mobile Number / Email : "+MobileNumberOrEmail);
		System.out.println("Password :"+password);
		System.out.println("Date of Birth:"+dobDay);
		System.out.println("Month of Birth :"+dobMonth);
		System.out.println("Year of Birth :"+dobYear);
		System.out.println("Full name :"+fullName);
		System.out.println("User Name :"+userName);
	}
}