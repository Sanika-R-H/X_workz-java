class KeyBoardExecutor{
    public static void main(String[] args) {
        String brand = KeyBoard.getBrandName();
        System.out.println("Brand Name : " + brand);

        String connectivity = KeyBoard.getConnectivity();
        System.out.println("Connectivity : " + connectivity);

        String compatibility = KeyBoard.getCompatibility();
        System.out.println("Compatibility : " + compatibility);

        int keys = KeyBoard.getNumberOfKeys();
        System.out.println("Number of Keys : " + keys);

        String language = KeyBoard.getLanguage();
        System.out.println("Language : " + language);

        String layout = KeyBoard.getLayout();
        System.out.println("Layout : " + layout);

        int series = KeyBoard.getSeriesNumber();
        System.out.println("Series Number : " + series);

        long tradeID = KeyBoard.getGlobalTradeIDNumber();
        System.out.println("Global Trade ID Number : " + tradeID);

        String orientation = KeyBoard.getOrientation();
        System.out.println("Orientation : " + orientation);

        String colour = KeyBoard.getColour();
        System.out.println("Colour : " + colour);
    }
}
