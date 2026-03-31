class Patient {
private int patientId;
private String patientName;
private int age;
private String disease;
private String doctorName;
private String admissionDate;
private boolean isAdmitted;

public void setPatientId(int patientId){
	this.patientId = patientId;
}
public int getPatientId(){
	return this.patientId;
}

public void setPatientName(String patientName){
	this.patientName = patientName;
}
public String getPatientName(){
	return this.patientName;
}

public void setAge(int age){
	this.age = age;
}
public int getAge(){
	return this.age;
}

public void setDisease(String disease){
	this.disease = disease;
}
public String getDisease(){
	return this.disease;
}

public void setDoctorName(String doctorName){
	this.doctorName = doctorName;
}
public String getDoctorName(){
	return this.doctorName;
}

public void setAdmissionDate(String admissionDate){
	this.admissionDate = admissionDate;
}
public String getAdmissionDate(){
	return this.admissionDate;
}

public void setIsAdmitted(boolean isAdmitted){
	this.isAdmitted = isAdmitted;
}
public boolean getIsAdmitted(){
	return this.isAdmitted;
}
}