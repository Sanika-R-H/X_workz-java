class CaseEvidence {
private int evidenceId;
private String caseName;
private String evidenceType;
private String description;
private String collectedBy;
private String collectedDate;
private boolean isVerified;

public void setEvidenceId(int evidenceId){
	this.evidenceId = evidenceId;
}
public int getEvidenceId(){
	return this.evidenceId;
}

public void setCaseName(String caseName){
	this.caseName = caseName;
}
public String getCaseName(){
	return this.caseName;
}

public void setEvidenceType(String evidenceType){
	this.evidenceType = evidenceType;
}
public String getEvidenceType(){
	return this.evidenceType;
}

public void setDescription(String description){
	this.description = description;
}
public String getDescription(){
	return this.description;
}

public void setCollectedBy(String collectedBy){
	this.collectedBy = collectedBy;
}
public String getCollectedBy(){
	return this.collectedBy;
}

public void setCollectedDate(String collectedDate){
	this.collectedDate = collectedDate;
}
public String getCollectedDate(){
	return this.collectedDate;
}

public void setIsVerified(boolean isVerified){
	this.isVerified = isVerified;
}
public boolean getIsVerified(){
	return this.isVerified;
}
}