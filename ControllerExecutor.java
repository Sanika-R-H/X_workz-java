class ControllerExecutor {
    public static void main(String[] args) {
        int price = Controller.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = Controller.getBrand();
        System.out.println("Brand : " + brand);

        String modelName = Controller.getModelName();
        System.out.println("Model Name : " + modelName);

        String compatibility = Controller.getCompatibility();
        System.out.println("Compatibility : " + compatibility);

        String type = Controller.getType();
        System.out.println("Type : " + type);

        String connectivity = Controller.getConnectivity();
        System.out.println("Connectivity : " + connectivity);

        int buttonQuantity = Controller.getButtonQuantity();
        System.out.println("Button Quantity : " + buttonQuantity);

        long contactInfo = Controller.getContactInfo();
        System.out.println("Contact Info : " + contactInfo);

        String asin = Controller.getAsin();
        System.out.println("ASIN : " + asin);
    }
}
