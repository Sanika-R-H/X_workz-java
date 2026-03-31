class MedicineRunner {
public static void main(String[] args){

Medicine m1 = new Medicine();
m1.setMedicineId(1);
m1.setMedicineName("Paracetamol");
m1.setManufacturer("Cipla");
m1.setPrice(50);
m1.setExpiryDate("12-2027");
m1.setDosage("2 times a day");
m1.setIsAvailable(true);
System.out.println(m1.getMedicineId());
System.out.println(m1.getMedicineName());
System.out.println(m1.getManufacturer());
System.out.println(m1.getPrice());
System.out.println(m1.getExpiryDate());
System.out.println(m1.getDosage());
System.out.println(m1.getIsAvailable());
System.out.println();

Medicine m2 = new Medicine();
m2.setMedicineId(2);
m2.setMedicineName("Ibuprofen");
m2.setManufacturer("Sun Pharma");
m2.setPrice(80);
m2.setExpiryDate("11-2026");
m2.setDosage("After food");
m2.setIsAvailable(true);
System.out.println(m2.getMedicineId());
System.out.println(m2.getMedicineName());
System.out.println(m2.getManufacturer());
System.out.println(m2.getPrice());
System.out.println(m2.getExpiryDate());
System.out.println(m2.getDosage());
System.out.println(m2.getIsAvailable());
System.out.println();

Medicine m3 = new Medicine();
m3.setMedicineId(3);
m3.setMedicineName("Amoxicillin");
m3.setManufacturer("Dr. Reddy");
m3.setPrice(120);
m3.setExpiryDate("10-2025");
m3.setDosage("3 times a day");
m3.setIsAvailable(false);
System.out.println(m3.getMedicineId());
System.out.println(m3.getMedicineName());
System.out.println(m3.getManufacturer());
System.out.println(m3.getPrice());
System.out.println(m3.getExpiryDate());
System.out.println(m3.getDosage());
System.out.println(m3.getIsAvailable());
System.out.println();

Medicine m4 = new Medicine();
m4.setMedicineId(4);
m4.setMedicineName("Cetirizine");
m4.setManufacturer("Zydus");
m4.setPrice(30);
m4.setExpiryDate("08-2026");
m4.setDosage("Once a day");
m4.setIsAvailable(true);
System.out.println(m4.getMedicineId());
System.out.println(m4.getMedicineName());
System.out.println(m4.getManufacturer());
System.out.println(m4.getPrice());
System.out.println(m4.getExpiryDate());
System.out.println(m4.getDosage());
System.out.println(m4.getIsAvailable());
System.out.println();

Medicine m5 = new Medicine();
m5.setMedicineId(5);
m5.setMedicineName("Azithromycin");
m5.setManufacturer("Alkem");
m5.setPrice(150);
m5.setExpiryDate("09-2025");
m5.setDosage("Once daily for 3 days");
m5.setIsAvailable(false);
System.out.println(m5.getMedicineId());
System.out.println(m5.getMedicineName());
System.out.println(m5.getManufacturer());
System.out.println(m5.getPrice());
System.out.println(m5.getExpiryDate());
System.out.println(m5.getDosage());
System.out.println(m5.getIsAvailable());
System.out.println();

}
}