class PhoneCaseExecutor {
    public static void main(String[] args) {
        String compatible = PhoneCase.getCompatible();
        System.out.println("Compatible Device : " + compatible);

        String colour = PhoneCase.getColour();
        System.out.println("Colour : " + colour);

        String formFactor = PhoneCase.getFormFactor();
        System.out.println("Form Factor : " + formFactor);

        String pattern = PhoneCase.getPattern();
        System.out.println("Pattern : " + pattern);

        String theme = PhoneCase.getTheme();
        System.out.println("Theme : " + theme);

        String material = PhoneCase.getMaterial();
        System.out.println("Material : " + material);

        String finishType = PhoneCase.getFinishType();
        System.out.println("Finish Type : " + finishType);

        String dimensions = PhoneCase.getDimensions();
        System.out.println("Dimensions : " + dimensions);

        String brandName = PhoneCase.getBrandName();
        System.out.println("Brand Name : " + brandName);

        String weight = PhoneCase.getWeight();
        System.out.println("Weight : " + weight);
    }
}
