class AirDusterExecutor {

    public static void main(String[] args) {

        int price = AirDuster.getPrice();
        System.out.println("Price : Rs " + price);

        String asin = AirDuster.getAsin();
        System.out.println("ASIN : " + asin);

        String brand = AirDuster.getBrandName();
        System.out.println("Brand Name : " + brand);

        String modelName = AirDuster.getModelName();
        System.out.println("Model Name : " + modelName);

        String modelNumber = AirDuster.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String material = AirDuster.getMaterial();
        System.out.println("Material : " + material);

        String colour = AirDuster.getColour();
        System.out.println("Colour : " + colour);

        String origin = AirDuster.getOriginCountry();
        System.out.println("Country of Origin : " + origin);

        String voltage = AirDuster.getVoltage();
        System.out.println("Voltage : " + voltage);

        String wattage = AirDuster.getWattage();
        System.out.println("Wattage : " + wattage);
    }
}
