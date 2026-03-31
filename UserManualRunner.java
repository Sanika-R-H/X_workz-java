class UserManualRunner {
public static void main(String[] args){

UserManual u1 = new UserManual();
u1.setManualId(1);
u1.setTitle("Laptop Guide");
u1.setProductName("Dell Laptop");
u1.setLanguage("English");
u1.setPageCount(120);
u1.setVersion("1.0");
u1.setIsAvailable(true);
System.out.println(u1.getManualId());
System.out.println(u1.getTitle());
System.out.println(u1.getProductName());
System.out.println(u1.getLanguage());
System.out.println(u1.getPageCount());
System.out.println(u1.getVersion());
System.out.println(u1.getIsAvailable());
System.out.println();

UserManual u2 = new UserManual();
u2.setManualId(2);
u2.setTitle("Phone Guide");
u2.setProductName("Samsung Galaxy");
u2.setLanguage("English");
u2.setPageCount(90);
u2.setVersion("2.1");
u2.setIsAvailable(true);
System.out.println(u2.getManualId());
System.out.println(u2.getTitle());
System.out.println(u2.getProductName());
System.out.println(u2.getLanguage());
System.out.println(u2.getPageCount());
System.out.println(u2.getVersion());
System.out.println(u2.getIsAvailable());
System.out.println();

UserManual u3 = new UserManual();
u3.setManualId(3);
u3.setTitle("Shoes Guide");
u3.setProductName("Nike Shoes");
u3.setLanguage("English");
u3.setPageCount(40);
u3.setVersion("1.2");
u3.setIsAvailable(false);
System.out.println(u3.getManualId());
System.out.println(u3.getTitle());
System.out.println(u3.getProductName());
System.out.println(u3.getLanguage());
System.out.println(u3.getPageCount());
System.out.println(u3.getVersion());
System.out.println(u3.getIsAvailable());
System.out.println();

UserManual u4 = new UserManual();
u4.setManualId(4);
u4.setTitle("Watch Guide");
u4.setProductName("Titan Watch");
u4.setLanguage("English");
u4.setPageCount(60);
u4.setVersion("3.0");
u4.setIsAvailable(true);
System.out.println(u4.getManualId());
System.out.println(u4.getTitle());
System.out.println(u4.getProductName());
System.out.println(u4.getLanguage());
System.out.println(u4.getPageCount());
System.out.println(u4.getVersion());
System.out.println(u4.getIsAvailable());
System.out.println();

UserManual u5 = new UserManual();
u5.setManualId(5);
u5.setTitle("Bag Guide");
u5.setProductName("Wildcraft Bag");
u5.setLanguage("English");
u5.setPageCount(55);
u5.setVersion("1.5");
u5.setIsAvailable(false);
System.out.println(u5.getManualId());
System.out.println(u5.getTitle());
System.out.println(u5.getProductName());
System.out.println(u5.getLanguage());
System.out.println(u5.getPageCount());
System.out.println(u5.getVersion());
System.out.println(u5.getIsAvailable());
System.out.println();

}
}