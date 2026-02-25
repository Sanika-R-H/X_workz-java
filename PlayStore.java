class PlayStore{
static String appName;
static String developer;
static String category;
static String version;
static String size;
static String rating;
static String price;

public static boolean createApp(String a,String d,String c, String v,String s,String r,String p){

boolean isAppCreated=false;

boolean isAppNameValid=false;
boolean isDeveloperValid=false;
boolean isCategoryValid=false;
boolean isVersionValid=false;
boolean isSizeValid=false;
boolean isRatingValid=false;
boolean isPriceValid=false;

if(a != null && !a.isEmpty()){
System.out.println("appName is validated");
appName=a;
isAppNameValid=true;
}
else{
System.out.println("appName is not valid");
}

if(d != null && !d.isEmpty()){
System.out.println("developer is validated");
developer=d;
isDeveloperValid=true;
}
else{
System.out.println("developer is not valid");
}

if(c != null && !c.isEmpty()){
System.out.println("category is validated");
category=c;
isCategoryValid=true;
}
else{
System.out.println("category is not valid");
}

if(v != null && !v.isEmpty()){
System.out.println("version is validated");
version=v;
isVersionValid=true;
}
else{
System.out.println("version is not valid");
}

if(s != null && !s.isEmpty()){
System.out.println("size is validated");
size=s;
isSizeValid=true;
}
else{
System.out.println("size is not valid");
}

if(r != null && !r.isEmpty()){
System.out.println("rating is validated");
rating=r;
isRatingValid=true;
}
else{
System.out.println("rating is not valid");
}

if(p != null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(isAppNameValid==true && isDeveloperValid==true && isCategoryValid==true && isVersionValid==true && isSizeValid==true &&isRatingValid==true && isPriceValid==true){
isAppCreated=true;
}

return isAppCreated;
}

public static void getAppDetails(){
System.out.println("The App Details are:");
System.out.println("The appName is:"+appName);
System.out.println("The developer is:"+developer);
System.out.println("The category is:"+category);
System.out.println("The version is:"+version);
System.out.println("The size is:"+size);
System.out.println("The rating is:"+rating);
System.out.println("The price is:"+price);
}

}