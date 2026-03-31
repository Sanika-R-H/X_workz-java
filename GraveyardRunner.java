class GraveyardRunner {
public static void main(String[] args){

Graveyard g1 = new Graveyard();
g1.setGraveyardId(601);
g1.setGraveyardName("Eternal Peace");
g1.setCity("Paris");
g1.setTotalPlots(1000);
g1.setOccupiedPlots(850);
g1.setOpeningHours("08:00 - 18:00");
g1.setHasSecurity(true);
System.out.println(g1.getGraveyardId());
System.out.println(g1.getGraveyardName());
System.out.println(g1.getCity());
System.out.println(g1.getTotalPlots());
System.out.println(g1.getOccupiedPlots());
System.out.println(g1.getOpeningHours());
System.out.println(g1.getHasSecurity());
System.out.println();

Graveyard g2 = new Graveyard();
g2.setGraveyardId(602);
g2.setGraveyardName("Green Meadows");
g2.setCity("Chicago");
g2.setTotalPlots(2000);
g2.setOccupiedPlots(1200);
g2.setOpeningHours("07:00 - 19:00");
g2.setHasSecurity(true);
System.out.println(g2.getGraveyardId());
System.out.println(g2.getGraveyardName());
System.out.println(g2.getCity());
System.out.println(g2.getTotalPlots());
System.out.println(g2.getOccupiedPlots());
System.out.println(g2.getOpeningHours());
System.out.println(g2.getHasSecurity());
System.out.println();

Graveyard g3 = new Graveyard();
g3.setGraveyardId(603);
g3.setGraveyardName("Old Hollow");
g3.setCity("London");
g3.setTotalPlots(500);
g3.setOccupiedPlots(495);
g3.setOpeningHours("09:00 - 17:00");
g3.setHasSecurity(false);
System.out.println(g3.getGraveyardId());
System.out.println(g3.getGraveyardName());
System.out.println(g3.getCity());
System.out.println(g3.getTotalPlots());
System.out.println(g3.getOccupiedPlots());
System.out.println(g3.getOpeningHours());
System.out.println(g3.getHasSecurity());
System.out.println();

Graveyard g4 = new Graveyard();
g4.setGraveyardId(604);
g4.setGraveyardName("Sunrise Gardens");
g4.setCity("Tokyo");
g4.setTotalPlots(1500);
g4.setOccupiedPlots(300);
g4.setOpeningHours("24 Hours");
g4.setHasSecurity(true);
System.out.println(g4.getGraveyardId());
System.out.println(g4.getGraveyardName());
System.out.println(g4.getCity());
System.out.println(g4.getTotalPlots());
System.out.println(g4.getOccupiedPlots());
System.out.println(g4.getOpeningHours());
System.out.println(g4.getHasSecurity());
System.out.println();

Graveyard g5 = new Graveyard();
g5.setGraveyardId(605);
g5.setGraveyardName("Mountain Rest");
g5.setCity("Denver");
g5.setTotalPlots(800);
g5.setOccupiedPlots(400);
g5.setOpeningHours("08:00 - 16:00");
g5.setHasSecurity(true);
System.out.println(g5.getGraveyardId());
System.out.println(g5.getGraveyardName());
System.out.println(g5.getCity());
System.out.println(g5.getTotalPlots());
System.out.println(g5.getOccupiedPlots());
System.out.println(g5.getOpeningHours());
System.out.println(g5.getHasSecurity());
System.out.println();

}
}