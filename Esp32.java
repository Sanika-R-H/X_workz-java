class Esp32 {
private int boardId;
private String boardName;
private String processor;
private int flashSize;
private int ramSize;
private String connectivity;
private boolean isWifiEnabled;

public void setBoardId(int boardId){
	this.boardId = boardId;
}
public int getBoardId(){
	return this.boardId;
}

public void setBoardName(String boardName){
	this.boardName = boardName;
}
public String getBoardName(){
	return this.boardName;
}

public void setProcessor(String processor){
	this.processor = processor;
}
public String getProcessor(){
	return this.processor;
}

public void setFlashSize(int flashSize){
	this.flashSize = flashSize;
}
public int getFlashSize(){
	return this.flashSize;
}

public void setRamSize(int ramSize){
	this.ramSize = ramSize;
}
public int getRamSize(){
	return this.ramSize;
}

public void setConnectivity(String connectivity){
	this.connectivity = connectivity;
}
public String getConnectivity(){
	return this.connectivity;
}

public void setIsWifiEnabled(boolean isWifiEnabled){
	this.isWifiEnabled = isWifiEnabled;
}
public boolean getIsWifiEnabled(){
	return this.isWifiEnabled;
}
}