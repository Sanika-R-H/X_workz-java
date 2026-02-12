class AirConditionerExecutor {
	public static void main(String[] args) {

		String brandName = AirConditioner.brandName();
		System.out.println("Brand Name : " + brandName);

		String capacity = AirConditioner.capacity();
		System.out.println("Capacity : " + capacity);

		String energyRating = AirConditioner.energyRating();
		System.out.println("Energy Rating : " + energyRating);

		String type = AirConditioner.type();
		System.out.println("Type : " + type);

		String condenser = AirConditioner.condenser();
		System.out.println("Condenser : " + condenser);

		String colour = AirConditioner.colour();
		System.out.println("Colour : " + colour);

		String originCountry = AirConditioner.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		int price = AirConditioner.price();
		System.out.println("Price : Rs " + price);

		String warranty = AirConditioner.warranty();
		System.out.println("Warranty : " + warranty);

		String inverter = AirConditioner.inverter();
		System.out.println("Inverter : " + inverter);
	}
}
