class LGRefrigerator{

static String brand;
static String model;
static String capacity;
static String type;
static String energyRating;
static String color;
static String price;
static String warranty;
static String compressorType;
static String countryOfOrigin;

public static boolean createRefrigerator(String b,String m,String c,String t, String e,String col,String p,String w,String comp,String co){

boolean isRefrigeratorCreated=false;

boolean isBrandValid=false;
boolean isModelValid=false;
boolean isCapacityValid=false;
boolean isTypeValid=false;
boolean isEnergyValid=false;
boolean isColorValid=false;
boolean isPriceValid=false;
boolean isWarrantyValid=false;
boolean isCompressorValid=false;
boolean isCountryValid=false;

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

if(c!=null && !c.isEmpty()){
System.out.println("capacity is validated");
capacity=c;
isCapacityValid=true;
}
else{
System.out.println("capacity is not valid");
}

if(t!=null && !t.isEmpty()){
System.out.println("type is validated");
type=t;
isTypeValid=true;
}
else{
System.out.println("type is not valid");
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

if(comp!=null && !comp.isEmpty()){
System.out.println("compressorType is validated");
compressorType=comp;
isCompressorValid=true;
}
else{
System.out.println("compressorType is not valid");
}

if(co!=null && !co.isEmpty()){
System.out.println("countryOfOrigin is validated");
countryOfOrigin=co;
isCountryValid=true;
}
else{
System.out.println("countryOfOrigin is not valid");
}

if(isBrandValid==true && isModelValid==true && isCapacityValid==true &&
   isTypeValid==true && isEnergyValid==true && isColorValid==true &&
   isPriceValid==true && isWarrantyValid==true &&
   isCompressorValid==true && isCountryValid==true){

isRefrigeratorCreated=true;
}

return isRefrigeratorCreated;
}

public static void getRefrigeratorDetails(){
System.out.println("The Refrigerator Details are:");
System.out.println("The brand is:"+brand);
System.out.println("The model is:"+model);
System.out.println("The capacity is:"+capacity);
System.out.println("The type is:"+type);
System.out.println("The energyRating is:"+energyRating);
System.out.println("The color is:"+color);
System.out.println("The price is:"+price);
System.out.println("The warranty is:"+warranty);
System.out.println("The compressorType is:"+compressorType);
System.out.println("The countryOfOrigin is:"+countryOfOrigin);
}

}