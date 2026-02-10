class CreatRedHatAccount{
	public static void main(String[] redHat){
	
		createAccount("sanikarh","wetygdhye","Sanika","RH","sanikarhhuggi@gmail.com","Data Analyst");
		}
		static void createAccount(String userID,String password,String firstName,String lastName,String email,String jobRole){
		System.out.println("User ID:"+userID);
        System.out.println("Password:"+password);
        System.out.println("First Name:"+firstName);
        System.out.println("Last Name:"+lastName);
        System.out.println("Email:"+email);
        System.out.println("Job Role :"+jobRole);
}
}