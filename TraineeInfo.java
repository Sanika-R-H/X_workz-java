class TraineeInfo {
private int traineeId;
private String name;
private String course;
private String joinDate;
private float score;
private String mentorName;
private boolean isCertified;

public void setTraineeId(int traineeId){
	this.traineeId = traineeId;
}
public int getTraineeId(){
	return this.traineeId;
}

public void setName(String name){
	this.name = name;
}
public String getName(){
	return this.name;
}

public void setCourse(String course){
	this.course = course;
}
public String getCourse(){
	return this.course;
}

public void setJoinDate(String joinDate){
	this.joinDate = joinDate;
}
public String getJoinDate(){
	return this.joinDate;
}

public void setScore(float score){
	this.score = score;
}
public float getScore(){
	return this.score;
}

public void setMentorName(String mentorName){
	this.mentorName = mentorName;
}
public String getMentorName(){
	return this.mentorName;
}

public void setIsCertified(boolean isCertified){
	this.isCertified = isCertified;
}
public boolean getIsCertified(){
	return this.isCertified;
}
}