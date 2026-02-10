class CreateDiscordAccount{
	public static void main(String[] discord){
		createAccount("sanikarhhuggi@gmail.com","Sani","sanika_rh","Finesse2929","August",28,2004);
	}
	 static void createAccount(String userEmail,String displayName,String userName,String userPassword,String dobMonth,int dobDay,int dobYear){
		System.out.println("Display Name:"+displayName);
  System.out.println("Email Id :"+userEmail);
  System.out.println("User Name:"+userName);
  System.out.println("Password :"+userPassword);
  System.out.println("Date of Birth:"+dobDay);
  System.out.println("Month of Birth :"+dobMonth);
  System.out.println("Year of Birth :"+dobYear);
	}
}