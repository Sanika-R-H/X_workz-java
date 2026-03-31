class Cloth {
private int clothId;
private String brand;
private String material;
private String size;
private String color;
private double price;
private boolean isWashable;

public void setClothId(int clothId){
	this.clothId = clothId;
}
public int getClothId(){
	return this.clothId;
}

public void setBrand(String brand){
	this.brand = brand;
}
public String getBrand(){
	return this.brand;
}

public void setMaterial(String material){
	this.material = material;
}
public String getMaterial(){
	return this.material;
}

public void setSize(String size){
	this.size = size;
}
public String getSize(){
	return this.size;
}

public void setColor(String color){
	this.color = color;
}
public String getColor(){
	return this.color;
}

public void setPrice(double price){
	this.price = price;
}
public double getPrice(){
	return this.price;
}

public void setIsWashable(boolean isWashable){
	this.isWashable = isWashable;
}
public boolean getIsWashable(){
	return this.isWashable;
}
}