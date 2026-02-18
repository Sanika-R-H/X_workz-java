class ZeptoExecutor {
    public static void main(String[] args) {
        String itemName = "milk"; 
        double ref = Zepto.search(itemName);
        System.out.println("The price of " + itemName + " is: " + ref);
    }
}
