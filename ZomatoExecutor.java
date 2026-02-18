class ZomatoExecutor{
public static void main(String[] args){
String foodName="idli";
double ref=Zomato.search(foodName);
System.out.println("The price of "+foodName+" is: "+ref);
}
}