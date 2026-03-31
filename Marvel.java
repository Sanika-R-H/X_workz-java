class Marvel {
private int characterId;
private String characterName;
private String superPower;
private String movieName;
private int strengthLevel;
private String universe;
private boolean isAvenger;

public void setCharacterId(int characterId){
	this.characterId = characterId;
}
public int getCharacterId(){
	return this.characterId;
}

public void setCharacterName(String characterName){
	this.characterName = characterName;
}
public String getCharacterName(){
	return this.characterName;
}

public void setSuperPower(String superPower){
	this.superPower = superPower;
}
public String getSuperPower(){
	return this.superPower;
}

public void setMovieName(String movieName){
	this.movieName = movieName;
}
public String getMovieName(){
	return this.movieName;
}

public void setStrengthLevel(int strengthLevel){
	this.strengthLevel = strengthLevel;
}
public int getStrengthLevel(){
	return this.strengthLevel;
}

public void setUniverse(String universe){
	this.universe = universe;
}
public String getUniverse(){
	return this.universe;
}

public void setIsAvenger(boolean isAvenger){
	this.isAvenger = isAvenger;
}
public boolean getIsAvenger(){
	return this.isAvenger;
}
}