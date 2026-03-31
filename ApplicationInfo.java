class ApplicationInfo{

// Encapsulation - private (key word)

private int appId;
private String appName;
private String version;
private String downloads;
private String requiredOs;
private String offeredBy;
private String updateOn;
private String releasedOn;
private String appPurchase;


public void setAppId(int appId){
	this.appId = appId;
}

public int getAppId(){
	return this.appId;
}

public void setAppName(String appName){
	this.appName = appName;
}

public String getAppName(){
	return this.appName;
}

public void setVersion(String version){
	this.version = version;
}

public String getVersion(){
	return this.version;
}

public void setDownloads(String downloads){
	this.downloads = downloads;
}

public String getDownloads(){
	return this.downloads;
}

public void setRequiredOs(String requiredOs){
    this.requiredOs = requiredOs;
}

public String getRequiredOs(){
    return this.requiredOs;
}

public void setOfferedBy(String offeredBy){
    this.offeredBy = offeredBy;
}

public String getOfferedBy(){
    return this.offeredBy;
}

public void setUpdateOn(String updateOn){
    this.updateOn = updateOn;
}

public String getUpdateOn(){
    return this.updateOn;
}

public void setReleasedOn(String releasedOn){
    this.releasedOn = releasedOn;
}

public String getReleasedOn(){
    return this.releasedOn;
}

public void setAppPurchase(String appPurchase){
    this.appPurchase = appPurchase;
}

public String getAppPurchase(){
    return this.appPurchase;
}

}