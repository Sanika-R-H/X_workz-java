class GameInfo {
private int gameId;
private String gameName;
private String genre;
private double version;
private String developer;
private int playerCount;
private boolean isMultiplayer;

public void setGameId(int gameId){
	this.gameId = gameId;
}
public int getGameId(){
	return this.gameId;
}

public void setGameName(String gameName){
	this.gameName = gameName;
}
public String getGameName(){
	return this.gameName;
}

public void setGenre(String genre){
	this.genre = genre;
}
public String getGenre(){
	return this.genre;
}

public void setVersion(double version){
	this.version = version;
}
public double getVersion(){
	return this.version;
}

public void setDeveloper(String developer){
	this.developer = developer;
}
public String getDeveloper(){
	return this.developer;
}

public void setPlayerCount(int playerCount){
	this.playerCount = playerCount;
}
public int getPlayerCount(){
	return this.playerCount;
}

public void setIsMultiplayer(boolean isMultiplayer){
	this.isMultiplayer = isMultiplayer;
}
public boolean getIsMultiplayer(){
	return this.isMultiplayer;
}
}