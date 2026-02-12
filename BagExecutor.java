class BagExecutor{

    public static void main(String[] args) {

        int price = Bag.getPrice();
        System.out.println("Price : Rs " + price);

        String manufacturer = Bag.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String asin = Bag.getAsin();
        System.out.println("ASIN : " + asin);

        String modelNumber = Bag.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String country = Bag.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String weight = Bag.getWeight();
        System.out.println("Weight : " + weight);

        String type = Bag.getType();
        System.out.println("Type : " + type);

        String dimensions = Bag.getDimensions();
        System.out.println("Dimensions : " + dimensions);

        int quantity = Bag.getQuantity();
        System.out.println("Quantity : " + quantity);
    }
}
