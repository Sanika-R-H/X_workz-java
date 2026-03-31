class PlayGround {
private int groundId;
private String name;
private String location;
private double areaSize;
private String sportsSupported;
private int capacity;
private boolean isIndoor;

public void setGroundId(int groundId){
	this.groundId = groundId;
}
public int getGroundId(){
	return this.groundId;
}

public void setName(String name){
	this.name = name;
}
public String getName(){
	return this.name;
}

public void setLocation(String location){
	this.location = location;
}
public String getLocation(){
	return this.location;
}

public void setAreaSize(double areaSize){
	this.areaSize = areaSize;
}
public double getAreaSize(){
	return this.areaSize;
}

public void setSportsSupported(String sportsSupported){
	this.sportsSupported = sportsSupported;
}
public String getSportsSupported(){
	return this.sportsSupported;
}

public void setCapacity(int capacity){
	this.capacity = capacity;
}
public int getCapacity(){
	return this.capacity;
}

public void setIsIndoor(boolean isIndoor){
	this.isIndoor = isIndoor;
}
public boolean getIsIndoor(){
	return this.isIndoor;
}
}