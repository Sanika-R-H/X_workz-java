class TraineeInfoRunner {
public static void main(String[] args){

TraineeInfo t1 = new TraineeInfo();
t1.setTraineeId(501);
t1.setName("Alice");
t1.setCourse("Java Fullstack");
t1.setJoinDate("01-01-2026");
t1.setScore(92.5f);
t1.setMentorName("John");
t1.setIsCertified(true);
System.out.println(t1.getTraineeId());
System.out.println(t1.getName());
System.out.println(t1.getCourse());
System.out.println(t1.getJoinDate());
System.out.println(t1.getScore());
System.out.println(t1.getMentorName());
System.out.println(t1.getIsCertified());
System.out.println();

TraineeInfo t2 = new TraineeInfo();
t2.setTraineeId(502);
t2.setName("Bob");
t2.setCourse("Python Data Science");
t2.setJoinDate("15-01-2026");
t2.setScore(88.0f);
t2.setMentorName("Sarah");
t2.setIsCertified(true);
System.out.println(t2.getTraineeId());
System.out.println(t2.getName());
System.out.println(t2.getCourse());
System.out.println(t2.getJoinDate());
System.out.println(t2.getScore());
System.out.println(t2.getMentorName());
System.out.println(t2.getIsCertified());
System.out.println();

TraineeInfo t3 = new TraineeInfo();
t3.setTraineeId(503);
t3.setName("Charlie");
t3.setCourse("AWS Cloud");
t3.setJoinDate("01-02-2026");
t3.setScore(75.5f);
t3.setMentorName("Mike");
t3.setIsCertified(false);
System.out.println(t3.getTraineeId());
System.out.println(t3.getName());
System.out.println(t3.getCourse());
System.out.println(t3.getJoinDate());
System.out.println(t3.getScore());
System.out.println(t3.getMentorName());
System.out.println(t3.getIsCertified());
System.out.println();

TraineeInfo t4 = new TraineeInfo();
t4.setTraineeId(504);
t4.setName("Diana");
t4.setCourse("DevOps");
t4.setJoinDate("10-02-2026");
t4.setScore(95.0f);
t4.setMentorName("John");
t4.setIsCertified(true);
System.out.println(t4.getTraineeId());
System.out.println(t4.getName());
System.out.println(t4.getCourse());
System.out.println(t4.getJoinDate());
System.out.println(t4.getScore());
System.out.println(t4.getMentorName());
System.out.println(t4.getIsCertified());
System.out.println();

TraineeInfo t5 = new TraineeInfo();
t5.setTraineeId(505);
t5.setName("Ethan");
t5.setCourse("React Frontend");
t5.setJoinDate("20-02-2026");
t5.setScore(82.5f);
t5.setMentorName("Emma");
t5.setIsCertified(true);
System.out.println(t5.getTraineeId());
System.out.println(t5.getName());
System.out.println(t5.getCourse());
System.out.println(t5.getJoinDate());
System.out.println(t5.getScore());
System.out.println(t5.getMentorName());
System.out.println(t5.getIsCertified());
System.out.println();

}
}