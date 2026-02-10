class CreateXAccount{
	public static void main(String[] twitter){
		createAccount("Sanika","abc@gmail.com","August",28,2004);
		}
			static void createAccount(String name,String email,String dobMonth,int dobDay ,int dobYear){
		System.out.println("Name:"+name);
  System.out.println("Email:"+email);
  System.out.println("Date of Birth:"+dobDay);
  System.out.println("Month of Birth :"+dobMonth);
  System.out.println("Year of Birth :"+dobYear);
	}
}