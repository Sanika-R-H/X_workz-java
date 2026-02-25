class Camera{

static String brand;
static String model;
static String type;
static String color;
static String resolution;
static String lensType;
static String storageCapacity;
static String batteryType;
static String price;
static String warranty;

public static boolean addCamera(String b,String m,String t,String c,String r,
                                String l,String s,String bt,String p,String w){
boolean isCameraAdded=false;

boolean isBrandValid=false;
boolean isModelValid=false;
boolean isTypeValid=false;
boolean isColorValid=false;
boolean isResolutionValid=false;
boolean isLensTypeValid=false;
boolean isStorageValid=false;
boolean isBatteryValid=false;
boolean isPriceValid=false;
boolean isWarrantyValid=false;

if(b != null && !b.isEmpty()){
System.out.println("brand is validated");
brand=b;
isBrandValid=true;
}
else{
System.out.println("brand is not valid");
}

if(m != null && !m.isEmpty()){
System.out.println("model is validated");
model=m;
isModelValid=true;
}
else{
System.out.println("model is not valid");
}

if(t != null && !t.isEmpty()){
System.out.println("type is validated");
type=t;
isTypeValid=true;
}
else{
System.out.println("type is not valid");
}

if(c != null && !c.isEmpty()){
System.out.println("color is validated");
color=c;
isColorValid=true;
}
else{
System.out.println("color is not valid");
}

if(r != null && !r.isEmpty()){
System.out.println("resolution is validated");
resolution=r;
isResolutionValid=true;
}
else{
System.out.println("resolution is not valid");
}

if(l != null && !l.isEmpty()){
System.out.println("lensType is validated");
lensType=l;
isLensTypeValid=true;
}
else{
System.out.println("lensType is not valid");
}

if(s != null && !s.isEmpty()){
System.out.println("storageCapacity is validated");
storageCapacity=s;
isStorageValid=true;
}
else{
System.out.println("storageCapacity is not valid");
}

if(bt != null && !bt.isEmpty()){
System.out.println("batteryType is validated");
batteryType=bt;
isBatteryValid=true;
}
else{
System.out.println("batteryType is not valid");
}

if(p != null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(w != null && !w.isEmpty()){
System.out.println("warranty is validated");
warranty=w;
isWarrantyValid=true;
}
else{
System.out.println("warranty is not valid");
}

if(isBrandValid==true && isModelValid==true && isTypeValid==true && isColorValid==true && isResolutionValid==true && isLensTypeValid==true &&isStorageValid==true && isBatteryValid==true && isPriceValid==true &&isWarrantyValid==true){isCameraAdded=true;
}
return isCameraAdded;
}

public static void getCameraDetails(){
System.out.println("The Camera Details are:");
System.out.println("The brand is:"+brand);
System.out.println("The model is:"+model);
System.out.println("The type is:"+type);
System.out.println("The color is:"+color);
System.out.println("The resolution is:"+resolution);
System.out.println("The lensType is:"+lensType);
System.out.println("The storageCapacity is:"+storageCapacity);
System.out.println("The batteryType is:"+batteryType);
System.out.println("The price is:"+price);
System.out.println("The warranty is:"+warranty);
}

}