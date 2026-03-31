class PassportUser {
private int passportId;
private String userName;
private String nationality;
private String passportNumber;
private String dateOfBirth;
private String expiryDate;
private boolean isValid;

public void setPassportId(int passportId){
	this.passportId = passportId;
}
public int getPassportId(){
	return this.passportId;
}

public void setUserName(String userName){
	this.userName = userName;
}
public String getUserName(){
	return this.userName;
}

public void setNationality(String nationality){
	this.nationality = nationality;
}
public String getNationality(){
	return this.nationality;
}

public void setPassportNumber(String passportNumber){
	this.passportNumber = passportNumber;
}
public String getPassportNumber(){
	return this.passportNumber;
}

public void setDateOfBirth(String dateOfBirth){
	this.dateOfBirth = dateOfBirth;
}
public String getDateOfBirth(){
	return this.dateOfBirth;
}

public void setExpiryDate(String expiryDate){
	this.expiryDate = expiryDate;
}
public String getExpiryDate(){
	return this.expiryDate;
}

public void setIsValid(boolean isValid){
	this.isValid = isValid;
}
public boolean getIsValid(){
	return this.isValid;
}
}