class PlayGroundRunner {
public static void main(String[] args){

PlayGround pg1 = new PlayGround();
pg1.setGroundId(401);
pg1.setName("Wembley Park");
pg1.setLocation("London");
pg1.setAreaSize(5000.5);
pg1.setSportsSupported("Football");
pg1.setCapacity(500);
pg1.setIsIndoor(false);
System.out.println(pg1.getGroundId());
System.out.println(pg1.getName());
System.out.println(pg1.getLocation());
System.out.println(pg1.getAreaSize());
System.out.println(pg1.getSportsSupported());
System.out.println(pg1.getCapacity());
System.out.println(pg1.getIsIndoor());
System.out.println();

PlayGround pg2 = new PlayGround();
pg2.setGroundId(402);
pg2.setName("Madison Square");
pg2.setLocation("New York");
pg2.setAreaSize(3500.0);
pg2.setSportsSupported("Basketball");
pg2.setCapacity(1000);
pg2.setIsIndoor(true);
System.out.println(pg2.getGroundId());
System.out.println(pg2.getName());
System.out.println(pg2.getLocation());
System.out.println(pg2.getAreaSize());
System.out.println(pg2.getSportsSupported());
System.out.println(pg2.getCapacity());
System.out.println(pg2.getIsIndoor());
System.out.println();

PlayGround pg3 = new PlayGround();
pg3.setGroundId(403);
pg3.setName("Eden Gardens");
pg3.setLocation("Kolkata");
pg3.setAreaSize(7000.2);
pg3.setSportsSupported("Cricket");
pg3.setCapacity(60000);
pg3.setIsIndoor(false);
System.out.println(pg3.getGroundId());
System.out.println(pg3.getName());
System.out.println(pg3.getLocation());
System.out.println(pg3.getAreaSize());
System.out.println(pg3.getSportsSupported());
System.out.println(pg3.getCapacity());
System.out.println(pg3.getIsIndoor());
System.out.println();

PlayGround pg4 = new PlayGround();
pg4.setGroundId(404);
pg4.setName("Olympic Arena");
pg4.setLocation("Tokyo");
pg4.setAreaSize(4200.8);
pg4.setSportsSupported("Gymnastics");
pg4.setCapacity(2000);
pg4.setIsIndoor(true);
System.out.println(pg4.getGroundId());
System.out.println(pg4.getName());
System.out.println(pg4.getLocation());
System.out.println(pg4.getAreaSize());
System.out.println(pg4.getSportsSupported());
System.out.println(pg4.getCapacity());
System.out.println(pg4.getIsIndoor());
System.out.println();

PlayGround pg5 = new PlayGround();
pg5.setGroundId(405);
pg5.setName("Central Turf");
pg5.setLocation("Sydney");
pg5.setAreaSize(4800.0);
pg5.setSportsSupported("Rugby");
pg5.setCapacity(15000);
pg5.setIsIndoor(false);
System.out.println(pg5.getGroundId());
System.out.println(pg5.getName());
System.out.println(pg5.getLocation());
System.out.println(pg5.getAreaSize());
System.out.println(pg5.getSportsSupported());
System.out.println(pg5.getCapacity());
System.out.println(pg5.getIsIndoor());
System.out.println();

}
}