class AdapterExecutor {

    public static void main(String[] args) {

        String type = Adapter.getItemType();
        System.out.println("Type of Product : " + type);

        String brand = Adapter.getBrandName();
        System.out.println("Name of the Brand : " + brand);

        int price = Adapter.getPrice();
        System.out.println("Price : Rs " + price);

        String model = Adapter.getModelNumber();
        System.out.println("Model Number : " + model);

        String input = Adapter.getInputVoltage();
        System.out.println("Input Voltage : " + input);

        String output = Adapter.getOutputVoltage();
        System.out.println("Output Voltage : " + output);

        String country = Adapter.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String asin = Adapter.getAsin();
        System.out.println("ASIN : " + asin);

        String manufacturer = Adapter.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);
    }
}
