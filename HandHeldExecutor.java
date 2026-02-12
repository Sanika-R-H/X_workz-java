class HandHeldExecutor{
    public static void main(String[] args) {
        int price = HandHeld.getPrice();
        System.out.println("Price : Rs " + price);

        String language = HandHeld.getLanguage();
        System.out.println("Language : " + language);

        String dimensions = HandHeld.getDimensions();
        System.out.println("Dimensions : " + dimensions);

        String asin = HandHeld.getAsin();
        System.out.println("ASIN : " + asin);

        String modelNumber = HandHeld.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String country = HandHeld.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String manufacturer = HandHeld.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String packer = HandHeld.getPacker();
        System.out.println("Packer : " + packer);

        String weight = HandHeld.getWeight();
        System.out.println("Weight : " + weight);
    }
}
