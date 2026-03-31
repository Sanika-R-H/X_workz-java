class GameInfoRunner {
public static void main(String[] args){

GameInfo g1 = new GameInfo();
g1.setGameId(101);
g1.setGameName("Cyberpunk");
g1.setGenre("RPG");
g1.setVersion(2.1);
g1.setDeveloper("CD Projekt");
g1.setPlayerCount(500000);
g1.setIsMultiplayer(false);
System.out.println(g1.getGameId());
System.out.println(g1.getGameName());
System.out.println(g1.getGenre());
System.out.println(g1.getVersion());
System.out.println(g1.getDeveloper());
System.out.println(g1.getPlayerCount());
System.out.println(g1.getIsMultiplayer());
System.out.println();

GameInfo g2 = new GameInfo();
g2.setGameId(102);
g2.setGameName("Valorant");
g2.setGenre("FPS");
g2.setVersion(8.0);
g2.setDeveloper("Riot Games");
g2.setPlayerCount(1000000);
g2.setIsMultiplayer(true);
System.out.println(g2.getGameId());
System.out.println(g2.getGameName());
System.out.println(g2.getGenre());
System.out.println(g2.getVersion());
System.out.println(g2.getDeveloper());
System.out.println(g2.getPlayerCount());
System.out.println(g2.getIsMultiplayer());
System.out.println();

GameInfo g3 = new GameInfo();
g3.setGameId(103);
g3.setGameName("Minecraft");
g3.setGenre("Sandbox");
g3.setVersion(1.20);
g3.setDeveloper("Mojang");
g3.setPlayerCount(2000000);
g3.setIsMultiplayer(true);
System.out.println(g3.getGameId());
System.out.println(g3.getGameName());
System.out.println(g3.getGenre());
System.out.println(g3.getVersion());
System.out.println(g3.getDeveloper());
System.out.println(g3.getPlayerCount());
System.out.println(g3.getIsMultiplayer());
System.out.println();

GameInfo g4 = new GameInfo();
g4.setGameId(104);
g4.setGameName("Elden Ring");
g4.setGenre("Action RPG");
g4.setVersion(1.10);
g4.setDeveloper("FromSoftware");
g4.setPlayerCount(300000);
g4.setIsMultiplayer(true);
System.out.println(g4.getGameId());
System.out.println(g4.getGameName());
System.out.println(g4.getGenre());
System.out.println(g4.getVersion());
System.out.println(g4.getDeveloper());
System.out.println(g4.getPlayerCount());
System.out.println(g4.getIsMultiplayer());
System.out.println();

GameInfo g5 = new GameInfo();
g5.setGameId(105);
g5.setGameName("Chess.com");
g5.setGenre("Board");
g5.setVersion(5.0);
g5.setDeveloper("Chess");
g5.setPlayerCount(150000);
g5.setIsMultiplayer(true);
System.out.println(g5.getGameId());
System.out.println(g5.getGameName());
System.out.println(g5.getGenre());
System.out.println(g5.getVersion());
System.out.println(g5.getDeveloper());
System.out.println(g5.getPlayerCount());
System.out.println(g5.getIsMultiplayer());
System.out.println();

}
}