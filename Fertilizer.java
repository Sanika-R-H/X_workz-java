class Fertilizer {
private int fertilizerId;
private String fertilizerName;
private String type;
private double price;
private String manufacturer;
private String usage;
private boolean isOrganic;

public void setFertilizerId(int fertilizerId){
	this.fertilizerId = fertilizerId;
}
public int getFertilizerId(){
	return this.fertilizerId;
}

public void setFertilizerName(String fertilizerName){
	this.fertilizerName = fertilizerName;
}
public String getFertilizerName(){
	return this.fertilizerName;
}

public void setType(String type){
	this.type = type;
}
public String getType(){
	return this.type;
}

public void setPrice(double price){
	this.price = price;
}
public double getPrice(){
	return this.price;
}

public void setManufacturer(String manufacturer){
	this.manufacturer = manufacturer;
}
public String getManufacturer(){
	return this.manufacturer;
}

public void setUsage(String usage){
	this.usage = usage;
}
public String getUsage(){
	return this.usage;
}

public void setIsOrganic(boolean isOrganic){
	this.isOrganic = isOrganic;
}
public boolean getIsOrganic(){
	return this.isOrganic;
}
}