class WebCamExecutor {
	public static void main(String[] args) {

		String brandName = WebCam.brandName();
		System.out.println("Brand Name : " + brandName);

		String type = WebCam.type();
		System.out.println("Type : " + type);

		String modelName = WebCam.modelName();
		System.out.println("Model Name : " + modelName);

		String originCountry = WebCam.originCountry();
		System.out.println("Country of Origin : " + originCountry);

		String modelNumber = WebCam.modelNumber();
		System.out.println("Model Number : " + modelNumber);

		String connectivity = WebCam.connectivity();
		System.out.println("Connectivity : " + connectivity);

		String colour = WebCam.colour();
		System.out.println("Colour : " + colour);

		String quality = WebCam.quality();
		System.out.println("Quality : " + quality);

		int price = WebCam.price();
		System.out.println("Price : Rs " + price);

		String format = WebCam.format();
		System.out.println("Format : " + format);
	}
}
