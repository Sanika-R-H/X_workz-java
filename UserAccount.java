class UserAccount{
private int accountId;
private String username;
private String email;
private String bio;
private int followersCount;
private int followingCount;
private boolean isPrivate;

public void setAccountId(int accountId){
	this.accountId = accountId;
}

public int getAccountId(){
	return this.accountId;
}

public void setUsername(String username){
	this.username = username;
}

public String getUsername(){
	return this.username;
}

public void setEmail(String email){
	this.email = email;
}

public String getEmail(){
	return this.email;
}

public void setBio(String bio){
	this.bio = bio;
}

public String getBio(){
	return this.bio;
}

public void setFollowersCount(int followersCount){
	this.followersCount = followersCount;
}

public int getFollowersCount(){
	return this.followersCount;
}

public void setFollowingCount(int followingCount){
	this.followingCount = followingCount;
}

public int getFollowingCount(){
	return this.followingCount;
}

public void setIsPrivate(boolean isPrivate){
	this.isPrivate = isPrivate;
}

public boolean getIsPrivate(){
	return this.isPrivate;
}
}