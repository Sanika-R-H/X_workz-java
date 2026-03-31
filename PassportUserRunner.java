class PassportUserRunner {
public static void main(String[] args){

PassportUser p1 = new PassportUser();
p1.setPassportId(1);
p1.setUserName("Sanika");
p1.setNationality("Indian");
p1.setPassportNumber("A1234567");
p1.setDateOfBirth("01-01-2000");
p1.setExpiryDate("01-01-2030");
p1.setIsValid(true);
System.out.println(p1.getPassportId());
System.out.println(p1.getUserName());
System.out.println(p1.getNationality());
System.out.println(p1.getPassportNumber());
System.out.println(p1.getDateOfBirth());
System.out.println(p1.getExpiryDate());
System.out.println(p1.getIsValid());
System.out.println();

PassportUser p2 = new PassportUser();
p2.setPassportId(2);
p2.setUserName("Raghu");
p2.setNationality("Indian");
p2.setPassportNumber("B7654321");
p2.setDateOfBirth("05-03-1998");
p2.setExpiryDate("05-03-2028");
p2.setIsValid(true);
System.out.println(p2.getPassportId());
System.out.println(p2.getUserName());
System.out.println(p2.getNationality());
System.out.println(p2.getPassportNumber());
System.out.println(p2.getDateOfBirth());
System.out.println(p2.getExpiryDate());
System.out.println(p2.getIsValid());
System.out.println();

PassportUser p3 = new PassportUser();
p3.setPassportId(3);
p3.setUserName("Anusha");
p3.setNationality("Indian");
p3.setPassportNumber("C1122334");
p3.setDateOfBirth("10-07-2001");
p3.setExpiryDate("10-07-2031");
p3.setIsValid(false);
System.out.println(p3.getPassportId());
System.out.println(p3.getUserName());
System.out.println(p3.getNationality());
System.out.println(p3.getPassportNumber());
System.out.println(p3.getDateOfBirth());
System.out.println(p3.getExpiryDate());
System.out.println(p3.getIsValid());
System.out.println();

PassportUser p4 = new PassportUser();
p4.setPassportId(4);
p4.setUserName("Sudha");
p4.setNationality("Indian");
p4.setPassportNumber("D9988776");
p4.setDateOfBirth("15-08-1995");
p4.setExpiryDate("15-08-2025");
p4.setIsValid(true);
System.out.println(p4.getPassportId());
System.out.println(p4.getUserName());
System.out.println(p4.getNationality());
System.out.println(p4.getPassportNumber());
System.out.println(p4.getDateOfBirth());
System.out.println(p4.getExpiryDate());
System.out.println(p4.getIsValid());
System.out.println();

PassportUser p5 = new PassportUser();
p5.setPassportId(5);
p5.setUserName("Ramesh");
p5.setNationality("Indian");
p5.setPassportNumber("E5566778");
p5.setDateOfBirth("20-12-1999");
p5.setExpiryDate("20-12-2029");
p5.setIsValid(false);
System.out.println(p5.getPassportId());
System.out.println(p5.getUserName());
System.out.println(p5.getNationality());
System.out.println(p5.getPassportNumber());
System.out.println(p5.getDateOfBirth());
System.out.println(p5.getExpiryDate());
System.out.println(p5.getIsValid());
System.out.println();

}
}