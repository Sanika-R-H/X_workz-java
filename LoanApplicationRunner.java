class LoanApplicationRunner {
public static void main(String[] args){

LoanApplication l1 = new LoanApplication();
l1.setApplicationId(701);
l1.setApplicantName("Michael Scott");
l1.setLoanAmount(50000.0);
l1.setInterestRate(8.5f);
l1.setTenureMonths(36);
l1.setBankName("HDFC");
l1.setIsApproved(true);
System.out.println(l1.getApplicationId());
System.out.println(l1.getApplicantName());
System.out.println(l1.getLoanAmount());
System.out.println(l1.getInterestRate());
System.out.println(l1.getTenureMonths());
System.out.println(l1.getBankName());
System.out.println(l1.getIsApproved());
System.out.println();

LoanApplication l2 = new LoanApplication();
l2.setApplicationId(702);
l2.setApplicantName("Pam Beesly");
l2.setLoanAmount(15000.0);
l2.setInterestRate(7.2f);
l2.setTenureMonths(12);
l2.setBankName("SBI");
l2.setIsApproved(true);
System.out.println(l2.getApplicationId());
System.out.println(l2.getApplicantName());
System.out.println(l2.getLoanAmount());
System.out.println(l2.getInterestRate());
System.out.println(l2.getTenureMonths());
System.out.println(l2.getBankName());
System.out.println(l2.getIsApproved());
System.out.println();

LoanApplication l3 = new LoanApplication();
l3.setApplicationId(703);
l3.setApplicantName("Dwight Schrute");
l3.setLoanAmount(100000.0);
l3.setInterestRate(10.5f);
l3.setTenureMonths(60);
l3.setBankName("ICICI");
l3.setIsApproved(false);
System.out.println(l3.getApplicationId());
System.out.println(l3.getApplicantName());
System.out.println(l3.getLoanAmount());
System.out.println(l3.getInterestRate());
System.out.println(l3.getTenureMonths());
System.out.println(l3.getBankName());
System.out.println(l3.getIsApproved());
System.out.println();

LoanApplication l4 = new LoanApplication();
l4.setApplicationId(704);
l4.setApplicantName("Jim Halpert");
l4.setLoanAmount(25000.0);
l4.setInterestRate(6.8f);
l4.setTenureMonths(24);
l4.setBankName("Axis Bank");
l4.setIsApproved(true);
System.out.println(l4.getApplicationId());
System.out.println(l4.getApplicantName());
System.out.println(l4.getLoanAmount());
System.out.println(l4.getInterestRate());
System.out.println(l4.getTenureMonths());
System.out.println(l4.getBankName());
System.out.println(l4.getIsApproved());
System.out.println();

LoanApplication l5 = new LoanApplication();
l5.setApplicationId(705);
l5.setApplicantName("Ryan Howard");
l5.setLoanAmount(5000.0);
l5.setInterestRate(12.0f);
l5.setTenureMonths(6);
l5.setBankName("FinTech");
l5.setIsApproved(false);
System.out.println(l5.getApplicationId());
System.out.println(l5.getApplicantName());
System.out.println(l5.getLoanAmount());
System.out.println(l5.getInterestRate());
System.out.println(l5.getTenureMonths());
System.out.println(l5.getBankName());
System.out.println(l5.getIsApproved());
System.out.println();

}
}