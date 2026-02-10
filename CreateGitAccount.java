class CreateGitAccount{
	public static void main(String[] gitHub){
		createAccount("sanikarhhuggi@gmail.com","dhebdgywdb","sanika_rh","India",false);
		
	}
	static void createAccount(String email , String password,String userName,String country,boolean emailPreferences){
	System.out.println("Email:"+email);
  System.out.println("Password :"+password);
  System.out.println("User name :"+userName);
  System.out.println("Country:"+country);
  System.out.println("Email Preferences :"+emailPreferences);
	}
}