class PrinterExecutor {
	public static void main(String[] args) {

		String brandName = Printer.brandName();
		System.out.println("Brand Name : " + brandName);

		String modelName = Printer.modelName();
		System.out.println("Model Name : " + modelName);

		String printerType = Printer.printerType();
		System.out.println("Printer Type : " + printerType);

		String connectivity = Printer.connectivity();
		System.out.println("Connectivity : " + connectivity);

		String printTechnology = Printer.printTechnology();
		System.out.println("Print Technology : " + printTechnology);

		String paperSize = Printer.paperSize();
		System.out.println("Paper Size : " + paperSize);

		String originCountry = Printer.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		int price = Printer.price();
		System.out.println("Price : Rs " + price);

		String warranty = Printer.warranty();
		System.out.println("Warranty : " + warranty);

		String colour = Printer.colour();
		System.out.println("Colour : " + colour);
	}
}
