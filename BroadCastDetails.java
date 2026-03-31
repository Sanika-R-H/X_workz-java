class BroadCastDetails {
private int broadcastId;
private String channelName;
private String programName;
private String language;
private String broadcastTime;
private String date;
private boolean isLive;

public void setBroadcastId(int broadcastId){
	this.broadcastId = broadcastId;
}
public int getBroadcastId(){
	return this.broadcastId;
}

public void setChannelName(String channelName){
	this.channelName = channelName;
}
public String getChannelName(){
	return this.channelName;
}

public void setProgramName(String programName){
	this.programName = programName;
}
public String getProgramName(){
	return this.programName;
}

public void setLanguage(String language){
	this.language = language;
}
public String getLanguage(){
	return this.language;
}

public void setBroadcastTime(String broadcastTime){
	this.broadcastTime = broadcastTime;
}
public String getBroadcastTime(){
	return this.broadcastTime;
}

public void setDate(String date){
	this.date = date;
}
public String getDate(){
	return this.date;
}

public void setIsLive(boolean isLive){
	this.isLive = isLive;
}
public boolean getIsLive(){
	return this.isLive;
}
}