class SmartPhoneExecutor {
    public static void main(String[] args) {

        int price = SmartPhone.getPrice();
        System.out.println("Price : Rs " + price);

        String operatingSystem = SmartPhone.getOperatingSystem();
        System.out.println("Operating System : " + operatingSystem);

        String brandName = SmartPhone.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String originCountry = SmartPhone.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        String ram = SmartPhone.getRam();
        System.out.println("RAM : " + ram);

        String processorSeries = SmartPhone.getProcessorSeries();
        System.out.println("Processor Series : " + processorSeries);

        String memoryStorage = SmartPhone.getMemoryStorage();
        System.out.println("Memory Storage : " + memoryStorage);

        String colour = SmartPhone.getColour();
        System.out.println("Colour : " + colour);

        String displayType = SmartPhone.getDisplayType();
        System.out.println("Display Type : " + displayType);

        String refreshRate = SmartPhone.getRefreshRate();
        System.out.println("Refresh Rate : " + refreshRate);
    }
}
