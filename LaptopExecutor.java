class LaptopExecutor{
    public static void main(String[] args) {
        int price = Laptop.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = Laptop.getBrandName();
        System.out.println("Brand Name : " + brand);

        String modelName = Laptop.getModelName();
        System.out.println("Model Name : " + modelName);

        String os = Laptop.getOperatingSystem();
        System.out.println("Operating System : " + os);

        String colour = Laptop.getColour();
        System.out.println("Colour : " + colour);

        String storage = Laptop.getMemoryStorage();
        System.out.println("Memory Storage : " + storage);

        String manufacturer = Laptop.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String asin = Laptop.getAsin();
        System.out.println("ASIN : " + asin);

        String ramType = Laptop.getRamType();
        System.out.println("RAM Type : " + ramType);

        String webcam = Laptop.getWebcamCapability();
        System.out.println("Webcam Capability : " + webcam);
    }
}
