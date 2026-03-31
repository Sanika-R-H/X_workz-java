class LoanApplication {
private int applicationId;
private String applicantName;
private double loanAmount;
private float interestRate;
private int tenureMonths;
private String bankName;
private boolean isApproved;

public void setApplicationId(int applicationId){
	this.applicationId = applicationId;
}
public int getApplicationId(){
	return this.applicationId;
}

public void setApplicantName(String applicantName){
	this.applicantName = applicantName;
}
public String getApplicantName(){
	return this.applicantName;
}

public void setLoanAmount(double loanAmount){
	this.loanAmount = loanAmount;
}
public double getLoanAmount(){
	return this.loanAmount;
}

public void setInterestRate(float interestRate){
	this.interestRate = interestRate;
}
public float getInterestRate(){
	return this.interestRate;
}

public void setTenureMonths(int tenureMonths){
	this.tenureMonths = tenureMonths;
}
public int getTenureMonths(){
	return this.tenureMonths;
}

public void setBankName(String bankName){
	this.bankName = bankName;
}
public String getBankName(){
	return this.bankName;
}

public void setIsApproved(boolean isApproved){
	this.isApproved = isApproved;
}
public boolean getIsApproved(){
	return this.isApproved;
}
}