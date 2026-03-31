class CaseEvidenceRunner {
public static void main(String[] args){

CaseEvidence c1 = new CaseEvidence();
c1.setEvidenceId(1);
c1.setCaseName("Robbery Case");
c1.setEvidenceType("Fingerprint");
c1.setDescription("Fingerprint found on door");
c1.setCollectedBy("Officer A");
c1.setCollectedDate("01-03-2026");
c1.setIsVerified(true);
System.out.println(c1.getEvidenceId());
System.out.println(c1.getCaseName());
System.out.println(c1.getEvidenceType());
System.out.println(c1.getDescription());
System.out.println(c1.getCollectedBy());
System.out.println(c1.getCollectedDate());
System.out.println(c1.getIsVerified());
System.out.println();

CaseEvidence c2 = new CaseEvidence();
c2.setEvidenceId(2);
c2.setCaseName("Murder Case");
c2.setEvidenceType("Weapon");
c2.setDescription("Knife recovered");
c2.setCollectedBy("Officer B");
c2.setCollectedDate("02-03-2026");
c2.setIsVerified(true);
System.out.println(c2.getEvidenceId());
System.out.println(c2.getCaseName());
System.out.println(c2.getEvidenceType());
System.out.println(c2.getDescription());
System.out.println(c2.getCollectedBy());
System.out.println(c2.getCollectedDate());
System.out.println(c2.getIsVerified());
System.out.println();

CaseEvidence c3 = new CaseEvidence();
c3.setEvidenceId(3);
c3.setCaseName("Fraud Case");
c3.setEvidenceType("Documents");
c3.setDescription("Fake invoices found");
c3.setCollectedBy("Officer C");
c3.setCollectedDate("03-03-2026");
c3.setIsVerified(false);
System.out.println(c3.getEvidenceId());
System.out.println(c3.getCaseName());
System.out.println(c3.getEvidenceType());
System.out.println(c3.getDescription());
System.out.println(c3.getCollectedBy());
System.out.println(c3.getCollectedDate());
System.out.println(c3.getIsVerified());
System.out.println();

CaseEvidence c4 = new CaseEvidence();
c4.setEvidenceId(4);
c4.setCaseName("Cyber Crime");
c4.setEvidenceType("Email Logs");
c4.setDescription("Suspicious emails tracked");
c4.setCollectedBy("Officer D");
c4.setCollectedDate("04-03-2026");
c4.setIsVerified(true);
System.out.println(c4.getEvidenceId());
System.out.println(c4.getCaseName());
System.out.println(c4.getEvidenceType());
System.out.println(c4.getDescription());
System.out.println(c4.getCollectedBy());
System.out.println(c4.getCollectedDate());
System.out.println(c4.getIsVerified());
System.out.println();

CaseEvidence c5 = new CaseEvidence();
c5.setEvidenceId(5);
c5.setCaseName("Accident Case");
c5.setEvidenceType("CCTV Footage");
c5.setDescription("Footage from nearby camera");
c5.setCollectedBy("Officer E");
c5.setCollectedDate("05-03-2026");
c5.setIsVerified(false);
System.out.println(c5.getEvidenceId());
System.out.println(c5.getCaseName());
System.out.println(c5.getEvidenceType());
System.out.println(c5.getDescription());
System.out.println(c5.getCollectedBy());
System.out.println(c5.getCollectedDate());
System.out.println(c5.getIsVerified());
System.out.println();

}
}