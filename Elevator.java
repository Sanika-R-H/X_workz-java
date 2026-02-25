class Elevator{

static String brand;
static String capacity;
static String speed;
static String numberOfFloors;
static String type;
static String powerBackup;
static String installationYear;

public static boolean createElevator(String b,String c,String s, String n,String t,String p,String i){

boolean isElevatorCreated=false;

boolean isBrandValid=false;
boolean isCapacityValid=false;
boolean isSpeedValid=false;
boolean isFloorsValid=false;
boolean isTypeValid=false;
boolean isPowerValid=false;
boolean isYearValid=false;

if(b!=null && !b.isEmpty()){
System.out.println("brand is validated");
brand=b;
isBrandValid=true;
}
else{
System.out.println("brand is not valid");
}

if(c!=null && !c.isEmpty()){
System.out.println("capacity is validated");
capacity=c;
isCapacityValid=true;
}
else{
System.out.println("capacity is not valid");
}

if(s!=null && !s.isEmpty()){
System.out.println("speed is validated");
speed=s;
isSpeedValid=true;
}
else{
System.out.println("speed is not valid");
}

if(n!=null && !n.isEmpty()){
System.out.println("numberOfFloors is validated");
numberOfFloors=n;
isFloorsValid=true;
}
else{
System.out.println("numberOfFloors is not valid");
}

if(t!=null && !t.isEmpty()){
System.out.println("type is validated");
type=t;
isTypeValid=true;
}
else{
System.out.println("type is not valid");
}

if(p!=null && !p.isEmpty()){
System.out.println("powerBackup is validated");
powerBackup=p;
isPowerValid=true;
}
else{
System.out.println("powerBackup is not valid");
}

if(i!=null && !i.isEmpty()){
System.out.println("installationYear is validated");
installationYear=i;
isYearValid=true;
}
else{
System.out.println("installationYear is not valid");
}

if(isBrandValid==true && isCapacityValid==true &&
   isSpeedValid==true && isFloorsValid==true &&
   isTypeValid==true && isPowerValid==true &&
   isYearValid==true){

isElevatorCreated=true;
}

return isElevatorCreated;
}

public static void getElevatorDetails(){
System.out.println("The Elevator Details are:");
System.out.println("The brand is:"+brand);
System.out.println("The capacity is:"+capacity);
System.out.println("The speed is:"+speed);
System.out.println("The numberOfFloors is:"+numberOfFloors);
System.out.println("The type is:"+type);
System.out.println("The powerBackup is:"+powerBackup);
System.out.println("The installationYear is:"+installationYear);
}

}