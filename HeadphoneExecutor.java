class HeadphoneExecutor {
    public static void main(String[] args) {
        String brand = Headphone.getBrandName();
        System.out.println("Brand Name : " + brand);

        String modelNo = Headphone.getModelNo();
        System.out.println("Model Number : " + modelNo);

        String modelName = Headphone.getModelName();
        System.out.println("Model Name : " + modelName);

        String country = Headphone.getOriginCountry();
        System.out.println("Country of Origin : " + country);

        String age = Headphone.getAge();
        System.out.println("Age Range : " + age);

        String warranty = Headphone.getWarranty();
        System.out.println("Warranty : " + warranty);

        String material = Headphone.getMaterial();
        System.out.println("Material : " + material);

        String jack = Headphone.getHeadphoneJack();
        System.out.println("Headphone Jack : " + jack);

        String connectivity = Headphone.getConnectivity();
        System.out.println("Connectivity : " + connectivity);

        int unit = Headphone.getUnit();
        System.out.println("Units : " + unit);
    }
}
