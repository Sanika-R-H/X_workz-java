class ApolloMedicine{

static String medicineName;
static String manufacturer;
static String type;
static String dosage;
static String expiryDate;
static String price;
static String quantity;

public static boolean createMedicine(String mn,String mf,String t,String d,String ed,String p, String q){
boolean isMedicineCreated=false;

boolean isNameValid=false;
boolean isManufacturerValid=false;
boolean isTypeValid=false;
boolean isDosageValid=false;
boolean isExpiryValid=false;
boolean isPriceValid=false;
boolean isQuantityValid=false;

if(mn!=null && !mn.isEmpty()){
System.out.println("medicineName is validated");
medicineName=mn;
isNameValid=true;
}
else{
System.out.println("medicineName is not valid");
}

if(mf!=null && !mf.isEmpty()){
System.out.println("manufacturer is validated");
manufacturer=mf;
isManufacturerValid=true;
}
else{
System.out.println("manufacturer is not valid");
}

if(t!=null && !t.isEmpty()){
System.out.println("type is validated");
type=t;
isTypeValid=true;
}
else{
System.out.println("type is not valid");
}

if(d!=null && !d.isEmpty()){
System.out.println("dosage is validated");
dosage=d;
isDosageValid=true;
}
else{
System.out.println("dosage is not valid");
}

if(ed!=null && !ed.isEmpty()){
System.out.println("expiryDate is validated");
expiryDate=ed;
isExpiryValid=true;
}
else{
System.out.println("expiryDate is not valid");
}

if(p!=null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(q!=null && !q.isEmpty()){
System.out.println("quantity is validated");
quantity=q;
isQuantityValid=true;
}
else{
System.out.println("quantity is not valid");
}

if(isNameValid==true && isManufacturerValid==true && isTypeValid==true && isDosageValid==true && isExpiryValid==true && isPriceValid==true && isQuantityValid==true){

isMedicineCreated=true;
}

return isMedicineCreated;
}

public static void getMedicine(){
System.out.println("The Medicine Details are:");
System.out.println("The medicineName is:"+medicineName);
System.out.println("The manufacturer is:"+manufacturer);
System.out.println("The type is:"+type);
System.out.println("The dosage is:"+dosage);
System.out.println("The expiryDate is:"+expiryDate);
System.out.println("The price is:"+price);
System.out.println("The quantity is:"+quantity);
}

}