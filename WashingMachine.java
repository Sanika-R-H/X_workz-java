class WashingMachine{

static String brand;
static String model;
static String type;
static String capacity;
static String energyRating;
static String color;
static String spinSpeed;
static String price;
static String warranty;
static String countryOfOrigin;

public static boolean createWashingMachine(String b,String m,String t,String c, String e,String col,String s,String p,String w,String o){

boolean isWashingMachineCreated=false;

boolean isBrandValid=false;
boolean isModelValid=false;
boolean isTypeValid=false;
boolean isCapacityValid=false;
boolean isEnergyValid=false;
boolean isColorValid=false;
boolean isSpeedValid=false;
boolean isPriceValid=false;
boolean isWarrantyValid=false;
boolean isOriginValid=false;

if(b!=null && !b.isEmpty()){
System.out.println("brand is validated");
brand=b;
isBrandValid=true;
}
else{
System.out.println("brand is not valid");
}

if(m!=null && !m.isEmpty()){
System.out.println("model is validated");
model=m;
isModelValid=true;
}
else{
System.out.println("model is not valid");
}

if(t!=null && !t.isEmpty()){
System.out.println("type is validated");
type=t;
isTypeValid=true;
}
else{
System.out.println("type is not valid");
}

if(c!=null && !c.isEmpty()){
System.out.println("capacity is validated");
capacity=c;
isCapacityValid=true;
}
else{
System.out.println("capacity is not valid");
}

if(e!=null && !e.isEmpty()){
System.out.println("energyRating is validated");
energyRating=e;
isEnergyValid=true;
}
else{
System.out.println("energyRating is not valid");
}

if(col!=null && !col.isEmpty()){
System.out.println("color is validated");
color=col;
isColorValid=true;
}
else{
System.out.println("color is not valid");
}

if(s!=null && !s.isEmpty()){
System.out.println("spinSpeed is validated");
spinSpeed=s;
isSpeedValid=true;
}
else{
System.out.println("spinSpeed is not valid");
}

if(p!=null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(w!=null && !w.isEmpty()){
System.out.println("warranty is validated");
warranty=w;
isWarrantyValid=true;
}
else{
System.out.println("warranty is not valid");
}

if(o!=null && !o.isEmpty()){
System.out.println("countryOfOrigin is validated");
countryOfOrigin=o;
isOriginValid=true;
}
else{
System.out.println("countryOfOrigin is not valid");
}

if(isBrandValid==true && isModelValid==true && isTypeValid==true && isCapacityValid==true && isEnergyValid==true && isColorValid==true && isSpeedValid==true && isPriceValid==true && isWarrantyValid==true && isOriginValid==true){
isWashingMachineCreated=true;
}

return isWashingMachineCreated;
}

public static void getWashingMachineDetails(){
System.out.println("The WashingMachine Details are:");
System.out.println("The brand is:"+brand);
System.out.println("The model is:"+model);
System.out.println("The type is:"+type);
System.out.println("The capacity is:"+capacity);
System.out.println("The energyRating is:"+energyRating);
System.out.println("The color is:"+color);
System.out.println("The spinSpeed is:"+spinSpeed);
System.out.println("The price is:"+price);
System.out.println("The warranty is:"+warranty);
System.out.println("The countryOfOrigin is:"+countryOfOrigin);
}
}