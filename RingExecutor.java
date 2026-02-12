class RingExecutor {
    public static void main(String[] args) {

        int price = Ring.getPrice();
        System.out.println("Price : Rs " + price);

        String brandName = Ring.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String modelName = Ring.getModelName();
        System.out.println("Model Name : " + modelName);

        String operatingSystem = Ring.getOperatingSystem();
        System.out.println("Operating System : " + operatingSystem);

        String gps = Ring.getGps();
        System.out.println("GPS : " + gps);

        String bandMaterial = Ring.getBandMaterial();
        System.out.println("Band Material : " + bandMaterial);

        String resistance = Ring.getResistance();
        System.out.println("Resistance : " + resistance);

        String interfaceInput = Ring.getInterfaceInput();
        System.out.println("Interface Input : " + interfaceInput);

        String resistanceDepth = Ring.getResistanceDepth();
        System.out.println("Resistance Depth : " + resistanceDepth);

        String shape = Ring.getShape();
        System.out.println("Shape : " + shape);
    }
}
