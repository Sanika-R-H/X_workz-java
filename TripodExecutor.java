class TripodExecutor {
    public static void main(String[] args) {

        int price = Tripod.getPrice();
        System.out.println("Price : Rs " + price);

        String brandName = Tripod.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String manufacturer = Tripod.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        long upc = Tripod.getUpc();
        System.out.println("UPC : " + upc);

        String weight = Tripod.getWeight();
        System.out.println("Weight : " + weight);

        String maxHeight = Tripod.getMaxHeight();
        System.out.println("Max Height : " + maxHeight);

        String itemType = Tripod.getItemType();
        System.out.println("Item Type : " + itemType);

        String originCountry = Tripod.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        String colour = Tripod.getColour();
        System.out.println("Colour : " + colour);

        String material = Tripod.getMaterial();
        System.out.println("Material : " + material);
    }
}
