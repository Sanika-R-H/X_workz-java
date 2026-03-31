class Player {
private int playerId;
private String playerName;
private String teamName;
private String sport;
private int matchesPlayed;
private int score;
private boolean isActive;

public void setPlayerId(int playerId){
	this.playerId = playerId;
}
public int getPlayerId(){
	return this.playerId;
}

public void setPlayerName(String playerName){
	this.playerName = playerName;
}
public String getPlayerName(){
	return this.playerName;
}

public void setTeamName(String teamName){
	this.teamName = teamName;
}
public String getTeamName(){
	return this.teamName;
}

public void setSport(String sport){
	this.sport = sport;
}
public String getSport(){
	return this.sport;
}

public void setMatchesPlayed(int matchesPlayed){
	this.matchesPlayed = matchesPlayed;
}
public int getMatchesPlayed(){
	return this.matchesPlayed;
}

public void setScore(int score){
	this.score = score;
}
public int getScore(){
	return this.score;
}

public void setIsActive(boolean isActive){
	this.isActive = isActive;
}
public boolean getIsActive(){
	return this.isActive;
}
}