class GpsDetails {
private int gpsId;
private double latitude;
private double longitude;
private double altitude;
private float speed;
private String timestamp;
private boolean hasSignal;

public void setGpsId(int gpsId){
	this.gpsId = gpsId;
}
public int getGpsId(){
	return this.gpsId;
}

public void setLatitude(double latitude){
	this.latitude = latitude;
}
public double getLatitude(){
	return this.latitude;
}

public void setLongitude(double longitude){
	this.longitude = longitude;
}
public double getLongitude(){
	return this.longitude;
}

public void setAltitude(double altitude){
	this.altitude = altitude;
}
public double getAltitude(){
	return this.altitude;
}

public void setSpeed(float speed){
	this.speed = speed;
}
public float getSpeed(){
	return this.speed;
}

public void setTimestamp(String timestamp){
	this.timestamp = timestamp;
}
public String getTimestamp(){
	return this.timestamp;
}

public void setHasSignal(boolean hasSignal){
	this.hasSignal = hasSignal;
}
public boolean getHasSignal(){
	return this.hasSignal;
}
}