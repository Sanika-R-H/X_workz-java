class StylusExecutor {
    public static void main(String[] args) {

        int price = Stylus.getPrice();
        System.out.println("Price : Rs " + price);

        String brandName = Stylus.getBrandName();
        System.out.println("Brand Name : " + brandName);

        int modelNumber = Stylus.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        long upc = Stylus.getUpc();
        System.out.println("UPC : " + upc);

        String manufacturer = Stylus.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String avgBatteryLife = Stylus.getAvgBatteryLife();
        System.out.println("Average Battery Life : " + avgBatteryLife);

        String chargingTime = Stylus.getChargingTime();
        System.out.println("Charging Time : " + chargingTime);

        String batteryType = Stylus.getBatteryType();
        System.out.println("Battery Type : " + batteryType);

        String asin = Stylus.getAsin();
        System.out.println("ASIN : " + asin);

        String weight = Stylus.getWeight();
        System.out.println("Weight : " + weight);
    }
}
