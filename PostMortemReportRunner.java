class PostMortemReportRunner {
public static void main(String[] args){

PostMortemReport p1 = new PostMortemReport();
p1.setReportId(301);
p1.setDeceasedName("John Doe");
p1.setDateOfDeath("12-03-2026");
p1.setCauseOfDeath("Cardiac Arrest");
p1.setDoctorInCharge("Dr. Smith");
p1.setHospitalName("City General");
p1.setIsToxicologyPending(false);
System.out.println(p1.getReportId());
System.out.println(p1.getDeceasedName());
System.out.println(p1.getDateOfDeath());
System.out.println(p1.getCauseOfDeath());
System.out.println(p1.getDoctorInCharge());
System.out.println(p1.getHospitalName());
System.out.println(p1.getIsToxicologyPending());
System.out.println();

PostMortemReport p2 = new PostMortemReport();
p2.setReportId(302);
p2.setDeceasedName("Jane Roe");
p2.setDateOfDeath("15-03-2026");
p2.setCauseOfDeath("Accidental Injury");
p2.setDoctorInCharge("Dr. Brown");
p2.setHospitalName("St. Luke's");
p2.setIsToxicologyPending(true);
System.out.println(p2.getReportId());
System.out.println(p2.getDeceasedName());
System.out.println(p2.getDateOfDeath());
System.out.println(p2.getCauseOfDeath());
System.out.println(p2.getDoctorInCharge());
System.out.println(p2.getHospitalName());
System.out.println(p2.getIsToxicologyPending());
System.out.println();

PostMortemReport p3 = new PostMortemReport();
p3.setReportId(303);
p3.setDeceasedName("Alan Wake");
p3.setDateOfDeath("18-03-2026");
p3.setCauseOfDeath("Natural Causes");
p3.setDoctorInCharge("Dr. Miller");
p3.setHospitalName("Memorial Hospital");
p3.setIsToxicologyPending(false);
System.out.println(p3.getReportId());
System.out.println(p3.getDeceasedName());
System.out.println(p3.getDateOfDeath());
System.out.println(p3.getCauseOfDeath());
System.out.println(p3.getDoctorInCharge());
System.out.println(p3.getHospitalName());
System.out.println(p3.getIsToxicologyPending());
System.out.println();

PostMortemReport p4 = new PostMortemReport();
p4.setReportId(304);
p4.setDeceasedName("Sara Bell");
p4.setDateOfDeath("20-03-2026");
p4.setCauseOfDeath("Unknown");
p4.setDoctorInCharge("Dr. Wilson");
p4.setHospitalName("Metro Health");
p4.setIsToxicologyPending(true);
System.out.println(p4.getReportId());
System.out.println(p4.getDeceasedName());
System.out.println(p4.getDateOfDeath());
System.out.println(p4.getCauseOfDeath());
System.out.println(p4.getDoctorInCharge());
System.out.println(p4.getHospitalName());
System.out.println(p4.getIsToxicologyPending());
System.out.println();

PostMortemReport p5 = new PostMortemReport();
p5.setReportId(305);
p5.setDeceasedName("Ray Moss");
p5.setDateOfDeath("25-03-2026");
p5.setCauseOfDeath("Organ Failure");
p5.setDoctorInCharge("Dr. Taylor");
p5.setHospitalName("County Med");
p5.setIsToxicologyPending(false);
System.out.println(p5.getReportId());
System.out.println(p5.getDeceasedName());
System.out.println(p5.getDateOfDeath());
System.out.println(p5.getCauseOfDeath());
System.out.println(p5.getDoctorInCharge());
System.out.println(p5.getHospitalName());
System.out.println(p5.getIsToxicologyPending());
System.out.println();

}
}