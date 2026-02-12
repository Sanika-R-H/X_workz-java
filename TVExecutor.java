class TVExecutor {
	public static void main(String[] args) {

		int price = TV.price();
		System.out.println("Price : Rs " + price);

		String brandName = TV.brandName();
		System.out.println("Brand Name : " + brandName);

		int modelYear = TV.modelYear();
		System.out.println("Model Year : " + modelYear);

		String modelNumber = TV.modelNumber();
		System.out.println("Model Number : " + modelNumber);

		String displayType = TV.displayType();
		System.out.println("Display Type : " + displayType);

		String resolution = TV.resolution();
		System.out.println("Resolution : " + resolution);

		String hdrFormat = TV.hdrFormat();
		System.out.println("HDR Format : " + hdrFormat);

		String originCountry = TV.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		String itemType = TV.itemType();
		System.out.println("Item Type : " + itemType);

		String warranty = TV.warranty();
		System.out.println("Warranty : " + warranty);
	}
}
