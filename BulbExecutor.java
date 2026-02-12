class BulbExecutor{
    public static void main(String[] args) {
        int price = Bulb.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = Bulb.getBrandName();
        System.out.println("Brand Name : " + brand);

        String type = Bulb.getType();
        System.out.println("Type : " + type);

        String modelName = Bulb.getModelName();
        System.out.println("Model Name : " + modelName);

        String modelNumber = Bulb.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String base = Bulb.getBulbBase();
        System.out.println("Bulb Base : " + base);

        String size = Bulb.getBulbSize();
        System.out.println("Bulb Size : " + size);

        String wattage = Bulb.getWattage();
        System.out.println("Wattage : " + wattage);

        String lumens = Bulb.getLumens();
        System.out.println("Lumens : " + lumens);

        String asin = Bulb.getAsin();
        System.out.println("ASIN : " + asin);
    }
}
