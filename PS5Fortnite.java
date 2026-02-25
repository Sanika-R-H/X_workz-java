class PS5Fortnite{

static String gameName;
static String developer;
static String version;
static String mode;
static String size;
static String price;
static String rating;

public static boolean addGame(String g,String d,String v,String m,
                              String s,String p,String r){

boolean isGameAdded=false;

boolean isGameNameValid=false;
boolean isDeveloperValid=false;
boolean isVersionValid=false;
boolean isModeValid=false;
boolean isSizeValid=false;
boolean isPriceValid=false;
boolean isRatingValid=false;

if(g != null && !g.isEmpty()){
System.out.println("gameName is validated");
gameName=g;
isGameNameValid=true;
}
else{
System.out.println("gameName is not valid");
}

if(d != null && !d.isEmpty()){
System.out.println("developer is validated");
developer=d;
isDeveloperValid=true;
}
else{
System.out.println("developer is not valid");
}

if(v != null && !v.isEmpty()){
System.out.println("version is validated");
version=v;
isVersionValid=true;
}
else{
System.out.println("version is not valid");
}

if(m != null && !m.isEmpty()){
System.out.println("mode is validated");
mode=m;
isModeValid=true;
}
else{
System.out.println("mode is not valid");
}

if(s != null && !s.isEmpty()){
System.out.println("size is validated");
size=s;
isSizeValid=true;
}
else{
System.out.println("size is not valid");
}

if(p != null && !p.isEmpty()){
System.out.println("price is validated");
price=p;
isPriceValid=true;
}
else{
System.out.println("price is not valid");
}

if(r != null && !r.isEmpty()){
System.out.println("rating is validated");
rating=r;
isRatingValid=true;
}
else{
System.out.println("rating is not valid");
}

if(isGameNameValid==true && isDeveloperValid==true && isVersionValid==true &&
   isModeValid==true && isSizeValid==true &&
   isPriceValid==true && isRatingValid==true){
isGameAdded=true;
}

return isGameAdded;
}

public static void getGameDetails(){
System.out.println("The PS5 Fortnite Details are:");
System.out.println("The gameName is:"+gameName);
System.out.println("The developer is:"+developer);
System.out.println("The version is:"+version);
System.out.println("The mode is:"+mode);
System.out.println("The size is:"+size);
System.out.println("The price is:"+price);
System.out.println("The rating is:"+rating);
}

}