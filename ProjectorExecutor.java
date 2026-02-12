class ProjectorExecutor {
    public static void main(String[] args) {

        int price = Projector.getPrice();
        System.out.println("Price : Rs " + price);

        String brandName = Projector.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String modelName = Projector.getModelName();
        System.out.println("Model Name : " + modelName);

        String modelNumber = Projector.getModelNumber();
        System.out.println("Model Number : " + modelNumber);

        String nativeResolution = Projector.getNativeResolution();
        System.out.println("Native Resolution : " + nativeResolution);

        String maxResolution = Projector.getMaxResolution();
        System.out.println("Max Resolution : " + maxResolution);

        String displayType = Projector.getDisplayType();
        System.out.println("Display Type : " + displayType);

        String formFactor = Projector.getFormFactor();
        System.out.println("Form Factor : " + formFactor);

        String lumens = Projector.getLumens();
        System.out.println("Lumens : " + lumens);

        String colour = Projector.getColour();
        System.out.println("Colour : " + colour);
    }
}
