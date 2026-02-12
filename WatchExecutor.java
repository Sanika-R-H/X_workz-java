class WatchExecutor {
	public static void main(String[] args) {

		int price = Watch.price();
		System.out.println("Price : Rs " + price);

		String brandName = Watch.brandName();
		System.out.println("Brand Name : " + brandName);

		String modelNumber = Watch.modelNumber();
		System.out.println("Model Number : " + modelNumber);

		String operatingSystem = Watch.operatingSystem();
		System.out.println("Operating System : " + operatingSystem);

		String wearableType = Watch.wearableType();
		System.out.println("Wearable Type : " + wearableType);

		String manufacturer = Watch.manufacturer();
		System.out.println("Manufacturer : " + manufacturer);

		String originCountry = Watch.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		String waterResistanceDepth = Watch.waterResistanceDepth();
		System.out.println("Water Resistance Depth : " + waterResistanceDepth);

		String warranty = Watch.warranty();
		System.out.println("Warranty : " + warranty);

		String asin = Watch.asin();
		System.out.println("ASIN : " + asin);
	}
}
