class SmartSpeakerExecutor {
    public static void main(String[] args) {

        int price = SmartSpeaker.getPrice();
        System.out.println("Price : Rs " + price);

        String size = SmartSpeaker.getSize();
        System.out.println("Size : " + size);

        String weight = SmartSpeaker.getWeight();
        System.out.println("Weight : " + weight);

        String includedInBox = SmartSpeaker.getIncludedInBox();
        System.out.println("Included In Box : " + includedInBox);

        String generation = SmartSpeaker.getGeneration();
        System.out.println("Generation : " + generation);

        String originCountry = SmartSpeaker.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        String genericName = SmartSpeaker.getGenericName();
        System.out.println("Generic Name : " + genericName);

        String language = SmartSpeaker.getLanguage();
        System.out.println("Language : " + language);

        String connectivity = SmartSpeaker.getConnectivity();
        System.out.println("Connectivity : " + connectivity);

        String warranty = SmartSpeaker.getWarranty();
        System.out.println("Warranty : " + warranty);
    }
}
