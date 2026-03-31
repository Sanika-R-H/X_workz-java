class UserManual {
private int manualId;
private String title;
private String productName;
private String language;
private int pageCount;
private String version;
private boolean isAvailable;

public void setManualId(int manualId){
	this.manualId = manualId;
}
public int getManualId(){
	return this.manualId;
}

public void setTitle(String title){
	this.title = title;
}
public String getTitle(){
	return this.title;
}

public void setProductName(String productName){
	this.productName = productName;
}
public String getProductName(){
	return this.productName;
}

public void setLanguage(String language){
	this.language = language;
}
public String getLanguage(){
	return this.language;
}

public void setPageCount(int pageCount){
	this.pageCount = pageCount;
}
public int getPageCount(){
	return this.pageCount;
}

public void setVersion(String version){
	this.version = version;
}
public String getVersion(){
	return this.version;
}

public void setIsAvailable(boolean isAvailable){
	this.isAvailable = isAvailable;
}
public boolean getIsAvailable(){
	return this.isAvailable;
}
}