class CreateFarnellAccount{
	public static void main(String[] element14){
		createAccount("sanikarhhuggi@gmail.com","hgdb23eu3e","Miss","Sanika","RH",9110464425L,"Engineer","Resale",false);
	}
	static void createAccount(String email,String password,String title,String firstName,String lastName,long phoneNumber,String jobRole,String primaryUse,boolean rememberMe){
		System.out.println("Email:"+email);
  System.out.println("Password :"+password);
  System.out.println("Title : "+title);
  System.out.println("First name :"+firstName);
  System.out.println("Last Name :"+lastName);
  System.out.println("Phone Number :"+phoneNumber);
  System.out.println("Job Role :"+jobRole);
  System.out.println("Primary Use :"+primaryUse);
  System.out.println("Remember Me :"+rememberMe);
	}
}