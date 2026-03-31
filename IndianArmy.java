class IndianArmy {
private int soldierId;
private String soldierName;
private String rank;
private String regiment;
private int yearsOfService;
private String postingLocation;
private boolean isOnDuty;

public void setSoldierId(int soldierId){
	this.soldierId = soldierId;
}
public int getSoldierId(){
	return this.soldierId;
}

public void setSoldierName(String soldierName){
	this.soldierName = soldierName;
}
public String getSoldierName(){
	return this.soldierName;
}

public void setRank(String rank){
	this.rank = rank;
}
public String getRank(){
	return this.rank;
}

public void setRegiment(String regiment){
	this.regiment = regiment;
}
public String getRegiment(){
	return this.regiment;
}

public void setYearsOfService(int yearsOfService){
	this.yearsOfService = yearsOfService;
}
public int getYearsOfService(){
	return this.yearsOfService;
}

public void setPostingLocation(String postingLocation){
	this.postingLocation = postingLocation;
}
public String getPostingLocation(){
	return this.postingLocation;
}

public void setIsOnDuty(boolean isOnDuty){
	this.isOnDuty = isOnDuty;
}
public boolean getIsOnDuty(){
	return this.isOnDuty;
}
}