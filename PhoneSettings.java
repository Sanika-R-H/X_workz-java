class PhoneSettings {
private int settingId;
private String settingName;
private String category;
private String currentValue;
private String defaultValue;
private String lastUpdated;
private boolean isEnabled;

public void setSettingId(int settingId){
	this.settingId = settingId;
}
public int getSettingId(){
	return this.settingId;
}

public void setSettingName(String settingName){
	this.settingName = settingName;
}
public String getSettingName(){
	return this.settingName;
}

public void setCategory(String category){
	this.category = category;
}
public String getCategory(){
	return this.category;
}

public void setCurrentValue(String currentValue){
	this.currentValue = currentValue;
}
public String getCurrentValue(){
	return this.currentValue;
}

public void setDefaultValue(String defaultValue){
	this.defaultValue = defaultValue;
}
public String getDefaultValue(){
	return this.defaultValue;
}

public void setLastUpdated(String lastUpdated){
	this.lastUpdated = lastUpdated;
}
public String getLastUpdated(){
	return this.lastUpdated;
}

public void setIsEnabled(boolean isEnabled){
	this.isEnabled = isEnabled;
}
public boolean getIsEnabled(){
	return this.isEnabled;
}
}