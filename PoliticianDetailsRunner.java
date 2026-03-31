class PoliticianDetailsRunner {
public static void main(String[] args){

PoliticianDetails p1 = new PoliticianDetails();
p1.setPoliticianId(1001);
p1.setName("Narendra Modi");
p1.setParty("BJP");
p1.setConstituency("Varanasi");
p1.setAge(73);
p1.setExperienceYears(40);
p1.setIsCurrentlyInPower(true);
System.out.println(p1.getPoliticianId());
System.out.println(p1.getName());
System.out.println(p1.getParty());
System.out.println(p1.getConstituency());
System.out.println(p1.getAge());
System.out.println(p1.getExperienceYears());
System.out.println(p1.getIsCurrentlyInPower());
System.out.println();

PoliticianDetails p2 = new PoliticianDetails();
p2.setPoliticianId(1002);
p2.setName("Rahul Gandhi");
p2.setParty("INC");
p2.setConstituency("Wayanad");
p2.setAge(53);
p2.setExperienceYears(20);
p2.setIsCurrentlyInPower(false);
System.out.println(p2.getPoliticianId());
System.out.println(p2.getName());
System.out.println(p2.getParty());
System.out.println(p2.getConstituency());
System.out.println(p2.getAge());
System.out.println(p2.getExperienceYears());
System.out.println(p2.getIsCurrentlyInPower());
System.out.println();

PoliticianDetails p3 = new PoliticianDetails();
p3.setPoliticianId(1003);
p3.setName("Arvind Kejriwal");
p3.setParty("AAP");
p3.setConstituency("New Delhi");
p3.setAge(55);
p3.setExperienceYears(15);
p3.setIsCurrentlyInPower(true);
System.out.println(p3.getPoliticianId());
System.out.println(p3.getName());
System.out.println(p3.getParty());
System.out.println(p3.getConstituency());
System.out.println(p3.getAge());
System.out.println(p3.getExperienceYears());
System.out.println(p3.getIsCurrentlyInPower());
System.out.println();

PoliticianDetails p4 = new PoliticianDetails();
p4.setPoliticianId(1004);
p4.setName("Mamata Banerjee");
p4.setParty("TMC");
p4.setConstituency("Bhabanipur");
p4.setAge(69);
p4.setExperienceYears(35);
p4.setIsCurrentlyInPower(true);
System.out.println(p4.getPoliticianId());
System.out.println(p4.getName());
System.out.println(p4.getParty());
System.out.println(p4.getConstituency());
System.out.println(p4.getAge());
System.out.println(p4.getExperienceYears());
System.out.println(p4.getIsCurrentlyInPower());
System.out.println();

PoliticianDetails p5 = new PoliticianDetails();
p5.setPoliticianId(1005);
p5.setName("Shashi Tharoor");
p5.setParty("INC");
p5.setConstituency("Thiruvananthapuram");
p5.setAge(68);
p5.setExperienceYears(15);
p5.setIsCurrentlyInPower(false);
System.out.println(p5.getPoliticianId());
System.out.println(p5.getName());
System.out.println(p5.getParty());
System.out.println(p5.getConstituency());
System.out.println(p5.getAge());
System.out.println(p5.getExperienceYears());
System.out.println(p5.getIsCurrentlyInPower());
System.out.println();

}
}