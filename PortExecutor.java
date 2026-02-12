class PortExecutor {
    public static void main(String[] args) {
        int price = Port.getPrice();
        System.out.println("Price : Rs " + price);

        String brandName = Port.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String manufacturer = Port.getManufacturer();
        System.out.println("Manufacturer : " + manufacturer);

        String originCountry = Port.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        int totUSBPorts = Port.getTotUSBPorts();
        System.out.println("Total USB Ports : " + totUSBPorts);

        String interfaceType = Port.getInterfaceType();
        System.out.println("Interface : " + interfaceType);

        String transferRate = Port.getTransferRate();
        System.out.println("Data Transfer Rate : " + transferRate);

        String asin = Port.getAsin();
        System.out.println("ASIN : " + asin);

        String colour = Port.getColour();
        System.out.println("Colour : " + colour);

        String material = Port.getMaterial();
        System.out.println("Material : " + material);
    }
}
