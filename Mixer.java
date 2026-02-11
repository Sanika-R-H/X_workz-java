class Mixer{
static boolean isConnected;
static boolean onOrOff(){
if(isConnected==false){
isConnected=true;
System.out.println("the mixer is turned on");
}
else{
isConnected=false;
System.out.println("the mixer is turned off");
}
return isConnected;
}
}