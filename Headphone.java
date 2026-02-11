class Headphone{
	static boolean isConnected;
	static boolean onOrOff(){
	if(isConnected == false){
	isConnected=true;
	System.out.println("The Headphone is turned on");
	}
	else if(isConnected == true){
	isConnected=false;
	System.out.println("The Headphone is turned off");
	}
	return isConnected;
	}
	}