class Movie{

static String movieName;
static String director;
static String producer;
static String genre;
static String language;
static String releaseDate;
static String rating;

public static boolean createMovie(String m,String d,String p,
                                  String g,String l,String r,String rt){

boolean isMovieCreated=false;

boolean isMovieNameValid=false;
boolean isDirectorValid=false;
boolean isProducerValid=false;
boolean isGenreValid=false;
boolean isLanguageValid=false;
boolean isReleaseValid=false;
boolean isRatingValid=false;

if(m != null && !m.isEmpty()){
System.out.println("movieName is validated");
movieName=m;
isMovieNameValid=true;
}
else{
System.out.println("movieName is not valid");
}

if(d != null && !d.isEmpty()){
System.out.println("director is validated");
director=d;
isDirectorValid=true;
}
else{
System.out.println("director is not valid");
}

if(p != null && !p.isEmpty()){
System.out.println("producer is validated");
producer=p;
isProducerValid=true;
}
else{
System.out.println("producer is not valid");
}

if(g != null && !g.isEmpty()){
System.out.println("genre is validated");
genre=g;
isGenreValid=true;
}
else{
System.out.println("genre is not valid");
}

if(l != null && !l.isEmpty()){
System.out.println("language is validated");
language=l;
isLanguageValid=true;
}
else{
System.out.println("language is not valid");
}

if(r != null && !r.isEmpty()){
System.out.println("releaseDate is validated");
releaseDate=r;
isReleaseValid=true;
}
else{
System.out.println("releaseDate is not valid");
}

if(rt != null && !rt.isEmpty()){
System.out.println("rating is validated");
rating=rt;
isRatingValid=true;
}
else{
System.out.println("rating is not valid");
}

if(isMovieNameValid==true && isDirectorValid==true && isProducerValid==true &&
   isGenreValid==true && isLanguageValid==true &&
   isReleaseValid==true && isRatingValid==true){
isMovieCreated=true;
}

return isMovieCreated;
}

public static void getMovieDetails(){
System.out.println("The Movie Details are:");
System.out.println("The movieName is:"+movieName);
System.out.println("The director is:"+director);
System.out.println("The producer is:"+producer);
System.out.println("The genre is:"+genre);
System.out.println("The language is:"+language);
System.out.println("The releaseDate is:"+releaseDate);
System.out.println("The rating is:"+rating);
}

}