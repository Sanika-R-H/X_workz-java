class PlayerRunner {
public static void main(String[] args){

Player p1 = new Player();
p1.setPlayerId(1);
p1.setPlayerName("Virat");
p1.setTeamName("India");
p1.setSport("Cricket");
p1.setMatchesPlayed(500);
p1.setScore(25000);
p1.setIsActive(true);
System.out.println(p1.getPlayerId());
System.out.println(p1.getPlayerName());
System.out.println(p1.getTeamName());
System.out.println(p1.getSport());
System.out.println(p1.getMatchesPlayed());
System.out.println(p1.getScore());
System.out.println(p1.getIsActive());
System.out.println();

Player p2 = new Player();
p2.setPlayerId(2);
p2.setPlayerName("Messi");
p2.setTeamName("Argentina");
p2.setSport("Football");
p2.setMatchesPlayed(800);
p2.setScore(700);
p2.setIsActive(true);
System.out.println(p2.getPlayerId());
System.out.println(p2.getPlayerName());
System.out.println(p2.getTeamName());
System.out.println(p2.getSport());
System.out.println(p2.getMatchesPlayed());
System.out.println(p2.getScore());
System.out.println(p2.getIsActive());
System.out.println();

Player p3 = new Player();
p3.setPlayerId(3);
p3.setPlayerName("Rohit");
p3.setTeamName("India");
p3.setSport("Cricket");
p3.setMatchesPlayed(450);
p3.setScore(18000);
p3.setIsActive(true);
System.out.println(p3.getPlayerId());
System.out.println(p3.getPlayerName());
System.out.println(p3.getTeamName());
System.out.println(p3.getSport());
System.out.println(p3.getMatchesPlayed());
System.out.println(p3.getScore());
System.out.println(p3.getIsActive());
System.out.println();

Player p4 = new Player();
p4.setPlayerId(4);
p4.setPlayerName("Neymar");
p4.setTeamName("Brazil");
p4.setSport("Football");
p4.setMatchesPlayed(600);
p4.setScore(400);
p4.setIsActive(false);
System.out.println(p4.getPlayerId());
System.out.println(p4.getPlayerName());
System.out.println(p4.getTeamName());
System.out.println(p4.getSport());
System.out.println(p4.getMatchesPlayed());
System.out.println(p4.getScore());
System.out.println(p4.getIsActive());
System.out.println();

Player p5 = new Player();
p5.setPlayerId(5);
p5.setPlayerName("Dhoni");
p5.setTeamName("India");
p5.setSport("Cricket");
p5.setMatchesPlayed(538);
p5.setScore(17000);
p5.setIsActive(false);
System.out.println(p5.getPlayerId());
System.out.println(p5.getPlayerName());
System.out.println(p5.getTeamName());
System.out.println(p5.getSport());
System.out.println(p5.getMatchesPlayed());
System.out.println(p5.getScore());
System.out.println(p5.getIsActive());
System.out.println();

}
}