class ClothingBrand{

static String brandName;
static String clothType;
static String size;
static String color;
static String material;
static String price;
static String gender;
static String season;
static String fitType;
static String pattern;
static String countryOfOrigin;
static String discount;

public static boolean createCloth(String b,String ct,String s,String c, String m,String p,String g,String se, String f,String pa,String co,String d){

boolean isClothCreated=false;

boolean isBrandValid=false;
boolean isTypeValid=false;
boolean isSizeValid=false;
boolean isColorValid=false;
boolean isMaterialValid=false;
boolean isPriceValid=false;
boolean isGenderValid=false;
boolean isSeasonValid=false;
boolean isFitValid=false;
boolean isPatternValid=false;
boolean isCountryValid=false;
boolean isDiscountValid=false;

if(b!=null && !b.isEmpty()){
System.out.println("brandName is validated");
brandName=b;
isBrandValid=true;
}
else{
System.out.println("brandName is not valid");
}

if(ct!=null && !ct.isEmpty()){
System.out.println("clothType is validated");
clothType=ct;
isTypeValid=true;
}
else{
System.out.println("clothType is not valid");
}

if(s!=null && !s.isEmpty()){
System.out.println("size is validated");
size=s;
isSizeValid=true;
}
else{
System.out.println("size is not valid");
}

if(c!=null && !c.isEmpty()){
System.out.println("color is validated");
color=c;
isColorValid=true;
}
else{
System.out.println("color is not valid");
}

if(m!=null && !m.isEmpty()){
System.out.println("material is validated");
material=m;
isMaterialValid=true;
}
else{
System.out.println("material is not valid");
}

if(p!=null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(g!=null && !g.isEmpty()){
System.out.println("gender is validated");
gender=g;
isGenderValid=true;
}
else{
System.out.println("gender is not valid");
}

if(se!=null && !se.isEmpty()){
System.out.println("season is validated");
season=se;
isSeasonValid=true;
}
else{
System.out.println("season is not valid");
}

if(f!=null && !f.isEmpty()){
System.out.println("fitType is validated");
fitType=f;
isFitValid=true;
}
else{
System.out.println("fitType is not valid");
}

if(pa!=null && !pa.isEmpty()){
System.out.println("pattern is validated");
pattern=pa;
isPatternValid=true;
}
else{
System.out.println("pattern is not valid");
}

if(co!=null && !co.isEmpty()){
System.out.println("countryOfOrigin is validated");
countryOfOrigin=co;
isCountryValid=true;
}
else{
System.out.println("countryOfOrigin is not valid");
}

if(d!=null && !d.isEmpty()){
System.out.println("discount is validated");
discount=d;
isDiscountValid=true;
}
else{
System.out.println("discount is not valid");
}

if(isBrandValid==true && isTypeValid==true && isSizeValid==true &&
   isColorValid==true && isMaterialValid==true && isPriceValid==true &&
   isGenderValid==true && isSeasonValid==true && isFitValid==true &&
   isPatternValid==true && isCountryValid==true && isDiscountValid==true){

isClothCreated=true;
}

return isClothCreated;
}

public static void getCloth(){
System.out.println("The Clothing Details are:");
System.out.println("The brandName is:"+brandName);
System.out.println("The clothType is:"+clothType);
System.out.println("The size is:"+size);
System.out.println("The color is:"+color);
System.out.println("The material is:"+material);
System.out.println("The price is:"+price);
System.out.println("The gender is:"+gender);
System.out.println("The season is:"+season);
System.out.println("The fitType is:"+fitType);
System.out.println("The pattern is:"+pattern);
System.out.println("The countryOfOrigin is:"+countryOfOrigin);
System.out.println("The discount is:"+discount);
}

}