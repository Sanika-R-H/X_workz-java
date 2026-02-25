class Food{
static String foodName;
static String foodType;
static String price;
static String quantity;
static String hotelName;

public static boolean createFood(String f,String t,String p,String q,String h){

boolean isFoodCreated=false;

boolean isFoodNameValid=false;
boolean isFoodTypeValid=false;
boolean isPriceValid=false;
boolean isQuantityValid=false;
boolean isHotelValid=false;

if(f!=null && !f.isEmpty()){
System.out.println("foodName is validated");
foodName=f;
isFoodNameValid=true;
}
else{
System.out.println("foodName is not valid");
}

if(t!=null && !t.isEmpty()){
System.out.println("foodType is validated");
foodType=t;
isFoodTypeValid=true;
}
else{
System.out.println("foodType is not valid");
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

if(h!=null && !h.isEmpty()){
System.out.println("hotelName is validated");
hotelName=h;
isHotelValid=true;
}
else{
System.out.println("hotelName is not valid");
}

if(isFoodNameValid==true && isFoodTypeValid==true &&
   isPriceValid==true && isQuantityValid==true &&
   isHotelValid==true){

isFoodCreated=true;
}

return isFoodCreated;
}

public static void getFoodDetails(){
System.out.println("The Food Details are:");
System.out.println("The foodName is:"+foodName);
System.out.println("The foodType is:"+foodType);
System.out.println("The price is:"+price);
System.out.println("The quantity is:"+quantity);
System.out.println("The hotelName is:"+hotelName);
}

}