class MicrowaveExecutor {
	public static void main(String[] args) {

		String brandName = Microwave.brandName();
		System.out.println("Brand Name : " + brandName);

		String capacity = Microwave.capacity();
		System.out.println("Capacity : " + capacity);

		String type = Microwave.type();
		System.out.println("Type : " + type);

		String powerOutput = Microwave.powerOutput();
		System.out.println("Power Output : " + powerOutput);

		String controlType = Microwave.controlType();
		System.out.println("Control Type : " + controlType);

		String colour = Microwave.colour();
		System.out.println("Colour : " + colour);

		String originCountry = Microwave.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		int price = Microwave.price();
		System.out.println("Price : Rs " + price);

		String warranty = Microwave.warranty();
		System.out.println("Warranty : " + warranty);

		String material = Microwave.material();
		System.out.println("Material : " + material);
	}
}
