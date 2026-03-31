class PatientRunner {
public static void main(String[] args){

Patient p1 = new Patient();
p1.setPatientId(1);
p1.setPatientName("Sanika");
p1.setAge(22);
p1.setDisease("Fever");
p1.setDoctorName("Dr. Rao");
p1.setAdmissionDate("01-03-2026");
p1.setIsAdmitted(true);
System.out.println(p1.getPatientId());
System.out.println(p1.getPatientName());
System.out.println(p1.getAge());
System.out.println(p1.getDisease());
System.out.println(p1.getDoctorName());
System.out.println(p1.getAdmissionDate());
System.out.println(p1.getIsAdmitted());
System.out.println();

Patient p2 = new Patient();
p2.setPatientId(2);
p2.setPatientName("Rakshitha");
p2.setAge(28);
p2.setDisease("Cold");
p2.setDoctorName("Dr. Mehta");
p2.setAdmissionDate("02-03-2026");
p2.setIsAdmitted(false);
System.out.println(p2.getPatientId());
System.out.println(p2.getPatientName());
System.out.println(p2.getAge());
System.out.println(p2.getDisease());
System.out.println(p2.getDoctorName());
System.out.println(p2.getAdmissionDate());
System.out.println(p2.getIsAdmitted());
System.out.println();

Patient p3 = new Patient();
p3.setPatientId(3);
p3.setPatientName("Suzzane");
p3.setAge(25);
p3.setDisease("Fracture");
p3.setDoctorName("Dr. Kumar");
p3.setAdmissionDate("03-03-2026");
p3.setIsAdmitted(true);
System.out.println(p3.getPatientId());
System.out.println(p3.getPatientName());
System.out.println(p3.getAge());
System.out.println(p3.getDisease());
System.out.println(p3.getDoctorName());
System.out.println(p3.getAdmissionDate());
System.out.println(p3.getIsAdmitted());
System.out.println();

Patient p4 = new Patient();
p4.setPatientId(4);
p4.setPatientName("Kasturi");
p4.setAge(30);
p4.setDisease("Diabetes");
p4.setDoctorName("Dr. Singh");
p4.setAdmissionDate("04-03-2026");
p4.setIsAdmitted(false);
System.out.println(p4.getPatientId());
System.out.println(p4.getPatientName());
System.out.println(p4.getAge());
System.out.println(p4.getDisease());
System.out.println(p4.getDoctorName());
System.out.println(p4.getAdmissionDate());
System.out.println(p4.getIsAdmitted());
System.out.println();

Patient p5 = new Patient();
p5.setPatientId(5);
p5.setPatientName("Varun");
p5.setAge(27);
p5.setDisease("Allergy");
p5.setDoctorName("Dr. Sharma");
p5.setAdmissionDate("05-03-2026");
p5.setIsAdmitted(true);
System.out.println(p5.getPatientId());
System.out.println(p5.getPatientName());
System.out.println(p5.getAge());
System.out.println(p5.getDisease());
System.out.println(p5.getDoctorName());
System.out.println(p5.getAdmissionDate());
System.out.println(p5.getIsAdmitted());
System.out.println();

}
}