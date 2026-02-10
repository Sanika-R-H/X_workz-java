class RedCrossBlood {
	
	public static void main(String[] donating){
		createDonorAccount("abc@gmail.com",762565,"Sanika","Huggi","sanikarh",808292,"ygwuy12","ygwuy12");
	
	}
	
	static void createDonorAccount(String emailId,int donorId,String firstName,String lastName,String userName,int zipCode,String password,String repeatPassword){
	System.out.println("The donor emailId is: "+emailId);
		System.out.println("The donor Id is: "+donorId);
			System.out.println("The firstName is: "+firstName);
				System.out.println("The lastName is: "+lastName);
					System.out.println("The userName is: "+userName);
						System.out.println("The zipCode is: "+zipCode);
							System.out.println("The password is: "+password);
								System.out.println("The repeatPassword is: "+repeatPassword);
	}
}