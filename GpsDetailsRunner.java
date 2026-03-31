class GpsDetailsRunner {
public static void main(String[] args){

GpsDetails g1 = new GpsDetails();
g1.setGpsId(9001);
g1.setLatitude(12.9716);
g1.setLongitude(77.5946);
g1.setAltitude(900.0);
g1.setSpeed(60.5f);
g1.setTimestamp("12:00:01");
g1.setHasSignal(true);
System.out.println(g1.getGpsId());
System.out.println(g1.getLatitude());
System.out.println(g1.getLongitude());
System.out.println(g1.getAltitude());
System.out.println(g1.getSpeed());
System.out.println(g1.getTimestamp());
System.out.println(g1.getHasSignal());
System.out.println();

GpsDetails g2 = new GpsDetails();
g2.setGpsId(9002);
g2.setLatitude(28.7041);
g2.setLongitude(77.1025);
g2.setAltitude(210.0);
g2.setSpeed(0.0f);
g2.setTimestamp("12:05:30");
g2.setHasSignal(true);
System.out.println(g2.getGpsId());
System.out.println(g2.getLatitude());
System.out.println(g2.getLongitude());
System.out.println(g2.getAltitude());
System.out.println(g2.getSpeed());
System.out.println(g2.getTimestamp());
System.out.println(g2.getHasSignal());
System.out.println();

GpsDetails g3 = new GpsDetails();
g3.setGpsId(9003);
g3.setLatitude(19.0760);
g3.setLongitude(72.8777);
g3.setAltitude(14.0);
g3.setSpeed(45.2f);
g3.setTimestamp("12:10:45");
g3.setHasSignal(false);
System.out.println(g3.getGpsId());
System.out.println(g3.getLatitude());
System.out.println(g3.getLongitude());
System.out.println(g3.getAltitude());
System.out.println(g3.getSpeed());
System.out.println(g3.getTimestamp());
System.out.println(g3.getHasSignal());
System.out.println();

GpsDetails g4 = new GpsDetails();
g4.setGpsId(9004);
g4.setLatitude(13.0827);
g4.setLongitude(80.2707);
g4.setAltitude(6.0);
g4.setSpeed(80.0f);
g4.setTimestamp("12:15:20");
g4.setHasSignal(true);
System.out.println(g4.getGpsId());
System.out.println(g4.getLatitude());
System.out.println(g4.getLongitude());
System.out.println(g4.getAltitude());
System.out.println(g4.getSpeed());
System.out.println(g4.getTimestamp());
System.out.println(g4.getHasSignal());
System.out.println();

GpsDetails g5 = new GpsDetails();
g5.setGpsId(9005);
g5.setLatitude(22.5726);
g5.setLongitude(88.3639);
g5.setAltitude(9.0);
g5.setSpeed(10.5f);
g5.setTimestamp("12:20:00");
g5.setHasSignal(true);
System.out.println(g5.getGpsId());
System.out.println(g5.getLatitude());
System.out.println(g5.getLongitude());
System.out.println(g5.getAltitude());
System.out.println(g5.getSpeed());
System.out.println(g5.getTimestamp());
System.out.println(g5.getHasSignal());
System.out.println();

}
}