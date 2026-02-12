class EarBudsExecutor{
    public static void main(String[] args) {
        int price = EarBuds.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = EarBuds.getBrandName();
        System.out.println("Brand Name : " + brand);

        String modelName = EarBuds.getModelName();
        System.out.println("Model Name : " + modelName);

        String modelNumber = EarBuds.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String country = EarBuds.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String type = EarBuds.getType();
        System.out.println("Type : " + type);

        String asin = EarBuds.getAsin();
        System.out.println("ASIN : " + asin);

        String material = EarBuds.getMaterial();
        System.out.println("Material : " + material);

        String resistance = EarBuds.getResistance();
        System.out.println("Resistance : " + resistance);
    }
}
