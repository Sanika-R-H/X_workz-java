class FertilizerRunner {
public static void main(String[] args){

Fertilizer f1 = new Fertilizer();
f1.setFertilizerId(1);
f1.setFertilizerName("Urea");
f1.setType("Nitrogen");
f1.setPrice(300);
f1.setManufacturer("IFFCO");
f1.setUsage("Crop Growth");
f1.setIsOrganic(false);
System.out.println(f1.getFertilizerId());
System.out.println(f1.getFertilizerName());
System.out.println(f1.getType());
System.out.println(f1.getPrice());
System.out.println(f1.getManufacturer());
System.out.println(f1.getUsage());
System.out.println(f1.getIsOrganic());
System.out.println();

Fertilizer f2 = new Fertilizer();
f2.setFertilizerId(2);
f2.setFertilizerName("DAP");
f2.setType("Phosphorus");
f2.setPrice(1200);
f2.setManufacturer("Coromandel");
f2.setUsage("Root Development");
f2.setIsOrganic(false);
System.out.println(f2.getFertilizerId());
System.out.println(f2.getFertilizerName());
System.out.println(f2.getType());
System.out.println(f2.getPrice());
System.out.println(f2.getManufacturer());
System.out.println(f2.getUsage());
System.out.println(f2.getIsOrganic());
System.out.println();

Fertilizer f3 = new Fertilizer();
f3.setFertilizerId(3);
f3.setFertilizerName("Compost");
f3.setType("Organic");
f3.setPrice(200);
f3.setManufacturer("Local Farm");
f3.setUsage("Soil Enrichment");
f3.setIsOrganic(true);
System.out.println(f3.getFertilizerId());
System.out.println(f3.getFertilizerName());
System.out.println(f3.getType());
System.out.println(f3.getPrice());
System.out.println(f3.getManufacturer());
System.out.println(f3.getUsage());
System.out.println(f3.getIsOrganic());
System.out.println();

Fertilizer f4 = new Fertilizer();
f4.setFertilizerId(4);
f4.setFertilizerName("Potash");
f4.setType("Potassium");
f4.setPrice(800);
f4.setManufacturer("Tata Chemicals");
f4.setUsage("Plant Strength");
f4.setIsOrganic(false);
System.out.println(f4.getFertilizerId());
System.out.println(f4.getFertilizerName());
System.out.println(f4.getType());
System.out.println(f4.getPrice());
System.out.println(f4.getManufacturer());
System.out.println(f4.getUsage());
System.out.println(f4.getIsOrganic());
System.out.println();

Fertilizer f5 = new Fertilizer();
f5.setFertilizerId(5);
f5.setFertilizerName("Vermicompost");
f5.setType("Organic");
f5.setPrice(500);
f5.setManufacturer("Eco Farms");
f5.setUsage("Soil Fertility");
f5.setIsOrganic(true);
System.out.println(f5.getFertilizerId());
System.out.println(f5.getFertilizerName());
System.out.println(f5.getType());
System.out.println(f5.getPrice());
System.out.println(f5.getManufacturer());
System.out.println(f5.getUsage());
System.out.println(f5.getIsOrganic());
System.out.println();

}
}