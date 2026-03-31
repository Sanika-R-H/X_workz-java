class Graveyard {
private int graveyardId;
private String graveyardName;
private String city;
private int totalPlots;
private int occupiedPlots;
private String openingHours;
private boolean hasSecurity;

public void setGraveyardId(int graveyardId){
	this.graveyardId = graveyardId;
}
public int getGraveyardId(){
	return this.graveyardId;
}

public void setGraveyardName(String graveyardName){
	this.graveyardName = graveyardName;
}
public String getGraveyardName(){
	return this.graveyardName;
}

public void setCity(String city){
	this.city = city;
}
public String getCity(){
	return this.city;
}

public void setTotalPlots(int totalPlots){
	this.totalPlots = totalPlots;
}
public int getTotalPlots(){
	return this.totalPlots;
}

public void setOccupiedPlots(int occupiedPlots){
	this.occupiedPlots = occupiedPlots;
}
public int getOccupiedPlots(){
	return this.occupiedPlots;
}

public void setOpeningHours(String openingHours){
	this.openingHours = openingHours;
}
public String getOpeningHours(){
	return this.openingHours;
}

public void setHasSecurity(boolean hasSecurity){
	this.hasSecurity = hasSecurity;
}
public boolean getHasSecurity(){
	return this.hasSecurity;
}
}