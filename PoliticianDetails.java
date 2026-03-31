class PoliticianDetails {
private int politicianId;
private String name;
private String party;
private String constituency;
private int age;
private int experienceYears;
private boolean isCurrentlyInPower;

public void setPoliticianId(int politicianId){
	this.politicianId = politicianId;
}
public int getPoliticianId(){
	return this.politicianId;
}

public void setName(String name){
	this.name = name;
}
public String getName(){
	return this.name;
}

public void setParty(String party){
	this.party = party;
}
public String getParty(){
	return this.party;
}

public void setConstituency(String constituency){
	this.constituency = constituency;
}
public String getConstituency(){
	return this.constituency;
}

public void setAge(int age){
	this.age = age;
}
public int getAge(){
	return this.age;
}

public void setExperienceYears(int experienceYears){
	this.experienceYears = experienceYears;
}
public int getExperienceYears(){
	return this.experienceYears;
}

public void setIsCurrentlyInPower(boolean isCurrentlyInPower){
	this.isCurrentlyInPower = isCurrentlyInPower;
}
public boolean getIsCurrentlyInPower(){
	return this.isCurrentlyInPower;
}
}