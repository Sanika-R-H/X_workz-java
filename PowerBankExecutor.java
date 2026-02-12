class PowerBankExecutor {
	public static void main(String[] args) {

		String brandName = PowerBank.brandName();
		System.out.println("Brand Name : " + brandName);

		String capacity = PowerBank.capacity();
		System.out.println("Capacity : " + capacity);

		String batteryType = PowerBank.batteryType();
		System.out.println("Battery Type : " + batteryType);

		String outputPower = PowerBank.outputPower();
		System.out.println("Output Power : " + outputPower);

		String inputPort = PowerBank.inputPort();
		System.out.println("Input Port : " + inputPort);

		String colour = PowerBank.colour();
		System.out.println("Colour : " + colour);

		String originCountry = PowerBank.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		int price = PowerBank.price();
		System.out.println("Price : Rs " + price);

		String warranty = PowerBank.warranty();
		System.out.println("Warranty : " + warranty);

		String weight = PowerBank.weight();
		System.out.println("Weight : " + weight);
	}
}
