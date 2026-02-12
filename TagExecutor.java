class TagExecutor {
    public static void main(String[] args) {
        int price = Tag.getPrice();
        System.out.println("Price : Rs " + price);

        String manufacturer = Tag.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String asin = Tag.getAsin();
        System.out.println("ASIN : " + asin);

        String modelNumber = Tag.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String originCountry = Tag.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        String language = Tag.getLanguage();
        System.out.println("Language : " + language);

        String itemType = Tag.getItemType();
        System.out.println("Item Type : " + itemType);

        String speaker = Tag.getSpeaker();
        System.out.println("Speaker : " + speaker);

        String sensor = Tag.getSensor();
        System.out.println("Sensor : " + sensor);

        String weight = Tag.getWeight();
        System.out.println("Weight : " + weight);
    }
}
