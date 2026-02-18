class EatSureExecutor{
    public static void main(String[] args) {
        String foodName = "matar paneer";
        double ref = EatSure.search(foodName);
        System.out.println("The price of " + foodName + " is: " + ref);
    }
}
