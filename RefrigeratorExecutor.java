class RefrigeratorExecutor {
	public static void main(String[] args) {

		String brandName = Refrigerator.brandName();
		System.out.println("Brand Name : " + brandName);

		String capacity = Refrigerator.capacity();
		System.out.println("Capacity : " + capacity);

		String energyRating = Refrigerator.energyRating();
		System.out.println("Energy Rating : " + energyRating);

		String type = Refrigerator.type();
		System.out.println("Type : " + type);

		String colour = Refrigerator.colour();
		System.out.println("Colour : " + colour);

		String compressor = Refrigerator.compressor();
		System.out.println("Compressor : " + compressor);

		String originCountry = Refrigerator.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		int price = Refrigerator.price();
		System.out.println("Price : Rs " + price);

		String warranty = Refrigerator.warranty();
		System.out.println("Warranty : " + warranty);

		String material = Refrigerator.material();
		System.out.println("Material : " + material);
	}
}
