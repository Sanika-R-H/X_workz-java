class SwiggyExecutor{
public static void main(String[] args){
String foodName="aloo paratha";
double ref=Swiggy.search(foodName);
System.out.println("The price of "+foodName+" is: "+ref);
}
}
