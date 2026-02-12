class MouseExecutor{
    public static void main(String[] args) {
        String brandName = Mouse.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String modelNo = Mouse.getModelNo();
        System.out.println("Model Number : " + modelNo);

        String connectivity = Mouse.getConnectivity();
        System.out.println("Connectivity : " + connectivity);

        String originCountry = Mouse.getOriginCountry();
        System.out.println("Country of Origin : " + originCountry);

        int buttons = Mouse.getButtons();
        System.out.println("Number of Buttons : " + buttons);

        String orientation = Mouse.getOrientation();
        System.out.println("Orientation : " + orientation);

        String compatibility = Mouse.getCompatibility();
        System.out.println("Compatibility : " + compatibility);

        String avgBatteryLife = Mouse.getAvgBatteryLife();
        System.out.println("Average Battery Life : " + avgBatteryLife);

        String dps = Mouse.getDps();
        System.out.println("DPI : " + dps);

        String colour = Mouse.getColour();
        System.out.println("Colour : " + colour);
    }
}
