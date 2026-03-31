class PostMortemReport {
private int reportId;
private String deceasedName;
private String dateOfDeath;
private String causeOfDeath;
private String doctorInCharge;
private String hospitalName;
private boolean isToxicologyPending;

public void setReportId(int reportId){
	this.reportId = reportId;
}
public int getReportId(){
	return this.reportId;
}

public void setDeceasedName(String deceasedName){
	this.deceasedName = deceasedName;
}
public String getDeceasedName(){
	return this.deceasedName;
}

public void setDateOfDeath(String dateOfDeath){
	this.dateOfDeath = dateOfDeath;
}
public String getDateOfDeath(){
	return this.dateOfDeath;
}

public void setCauseOfDeath(String causeOfDeath){
	this.causeOfDeath = causeOfDeath;
}
public String getCauseOfDeath(){
	return this.causeOfDeath;
}

public void setDoctorInCharge(String doctorInCharge){
	this.doctorInCharge = doctorInCharge;
}
public String getDoctorInCharge(){
	return this.doctorInCharge;
}

public void setHospitalName(String hospitalName){
	this.hospitalName = hospitalName;
}
public String getHospitalName(){
	return this.hospitalName;
}

public void setIsToxicologyPending(boolean isToxicologyPending){
	this.isToxicologyPending = isToxicologyPending;
}
public boolean getIsToxicologyPending(){
	return this.isToxicologyPending;
}
}