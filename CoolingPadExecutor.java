class CoolingPadExecutor {
    public static void main(String[] args) {
        int price = CoolingPad.getPrice();
        System.out.println("Price : Rs " + price);

        String brand = CoolingPad.getBrandName();
        System.out.println("Brand Name : " + brand);

        String colour = CoolingPad.getColour();
        System.out.println("Colour : " + colour);

        String material = CoolingPad.getMaterial();
        System.out.println("Material : " + material);

        String method = CoolingPad.getCoolingMethod();
        System.out.println("Cooling Method : " + method);

        String country = CoolingPad.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String warranty = CoolingPad.getWarranty();
        System.out.println("Warranty : " + warranty);

        String asin = CoolingPad.getAsin();
        System.out.println("ASIN : " + asin);
    }
}
