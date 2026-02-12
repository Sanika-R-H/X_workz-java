class GraphicsCardExecutor{
    public static void main(String[] args) {
        int price = GraphicsCard.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = GraphicsCard.getBrandName();
        System.out.println("Brand Name : " + brand);

        String processor = GraphicsCard.getCoProcessor();
        System.out.println("Co Processor : " + processor);

        String ram = GraphicsCard.getRam();
        System.out.println("RAM : " + ram);

        String ramType = GraphicsCard.getRamType();
        System.out.println("RAM Type : " + ramType);

        String itemType = GraphicsCard.getItemType();
        System.out.println("Item Type : " + itemType);

        String country = GraphicsCard.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String interfaceType = GraphicsCard.getInterfaceType();
        System.out.println("Interface : " + interfaceType);

        String clockSpeed = GraphicsCard.getClockSpeed();
        System.out.println("Clock Speed : " + clockSpeed);

        String upc = GraphicsCard.getUpc();
        System.out.println("UPC : " + upc);
    }
}
