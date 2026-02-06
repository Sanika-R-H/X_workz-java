class Kadamba{
public static void main(String[] args){
	String owner = "Sanika";
	String location = "Hubli";
	String branches[] = {"Vidyanagar","Basweshwar Nagar"};
	String managers[] = {"Sanjana","Avani"};
	
	System.out.println("The KadambaRestaurant info is: ");
	System.out.println("The owner is: "+owner);
	System.out.println("The location is: "+location);
	System.out.println("The list of branches are: ");
	for(String branch : branches)
		System.out.println(branch);
	System.out.println("The list of managers are: ");
	for(String manager : managers)
		System.out.println(manager);
}
}

	