class NutritionTableRunner {
public static void main(String[] args){

NutritionTable n1 = new NutritionTable();
n1.setFoodId(1);
n1.setFoodName("Apple");
n1.setCalories(52);
n1.setProtein(0.3);
n1.setFat(0.2);
n1.setCarbs(14);
n1.setIsHealthy(true);
System.out.println(n1.getFoodId());
System.out.println(n1.getFoodName());
System.out.println(n1.getCalories());
System.out.println(n1.getProtein());
System.out.println(n1.getFat());
System.out.println(n1.getCarbs());
System.out.println(n1.getIsHealthy());
System.out.println();

NutritionTable n2 = new NutritionTable();
n2.setFoodId(2);
n2.setFoodName("Burger");
n2.setCalories(295);
n2.setProtein(17);
n2.setFat(12);
n2.setCarbs(30);
n2.setIsHealthy(false);
System.out.println(n2.getFoodId());
System.out.println(n2.getFoodName());
System.out.println(n2.getCalories());
System.out.println(n2.getProtein());
System.out.println(n2.getFat());
System.out.println(n2.getCarbs());
System.out.println(n2.getIsHealthy());
System.out.println();

NutritionTable n3 = new NutritionTable();
n3.setFoodId(3);
n3.setFoodName("Milk");
n3.setCalories(42);
n3.setProtein(3.4);
n3.setFat(1);
n3.setCarbs(5);
n3.setIsHealthy(true);
System.out.println(n3.getFoodId());
System.out.println(n3.getFoodName());
System.out.println(n3.getCalories());
System.out.println(n3.getProtein());
System.out.println(n3.getFat());
System.out.println(n3.getCarbs());
System.out.println(n3.getIsHealthy());
System.out.println();

NutritionTable n4 = new NutritionTable();
n4.setFoodId(4);
n4.setFoodName("Pizza");
n4.setCalories(266);
n4.setProtein(11);
n4.setFat(10);
n4.setCarbs(33);
n4.setIsHealthy(false);
System.out.println(n4.getFoodId());
System.out.println(n4.getFoodName());
System.out.println(n4.getCalories());
System.out.println(n4.getProtein());
System.out.println(n4.getFat());
System.out.println(n4.getCarbs());
System.out.println(n4.getIsHealthy());
System.out.println();

NutritionTable n5 = new NutritionTable();
n5.setFoodId(5);
n5.setFoodName("Egg");
n5.setCalories(155);
n5.setProtein(13);
n5.setFat(11);
n5.setCarbs(1.1);
n5.setIsHealthy(true);
System.out.println(n5.getFoodId());
System.out.println(n5.getFoodName());
System.out.println(n5.getCalories());
System.out.println(n5.getProtein());
System.out.println(n5.getFat());
System.out.println(n5.getCarbs());
System.out.println(n5.getIsHealthy());
System.out.println();

}
}