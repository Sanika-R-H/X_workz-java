class BroadCastDetailsRunner {
public static void main(String[] args){

BroadCastDetails b1 = new BroadCastDetails();
b1.setBroadcastId(1);
b1.setChannelName("Star Sports");
b1.setProgramName("Cricket Match");
b1.setLanguage("English");
b1.setBroadcastTime("07:00 PM");
b1.setDate("10-03-2026");
b1.setIsLive(true);
System.out.println(b1.getBroadcastId());
System.out.println(b1.getChannelName());
System.out.println(b1.getProgramName());
System.out.println(b1.getLanguage());
System.out.println(b1.getBroadcastTime());
System.out.println(b1.getDate());
System.out.println(b1.getIsLive());
System.out.println();

BroadCastDetails b2 = new BroadCastDetails();
b2.setBroadcastId(2);
b2.setChannelName("Zee TV");
b2.setProgramName("Drama Show");
b2.setLanguage("Hindi");
b2.setBroadcastTime("08:30 PM");
b2.setDate("11-03-2026");
b2.setIsLive(false);
System.out.println(b2.getBroadcastId());
System.out.println(b2.getChannelName());
System.out.println(b2.getProgramName());
System.out.println(b2.getLanguage());
System.out.println(b2.getBroadcastTime());
System.out.println(b2.getDate());
System.out.println(b2.getIsLive());
System.out.println();

BroadCastDetails b3 = new BroadCastDetails();
b3.setBroadcastId(3);
b3.setChannelName("Discovery");
b3.setProgramName("Wildlife");
b3.setLanguage("English");
b3.setBroadcastTime("09:00 PM");
b3.setDate("12-03-2026");
b3.setIsLive(false);
System.out.println(b3.getBroadcastId());
System.out.println(b3.getChannelName());
System.out.println(b3.getProgramName());
System.out.println(b3.getLanguage());
System.out.println(b3.getBroadcastTime());
System.out.println(b3.getDate());
System.out.println(b3.getIsLive());
System.out.println();

BroadCastDetails b4 = new BroadCastDetails();
b4.setBroadcastId(4);
b4.setChannelName("Sony");
b4.setProgramName("Reality Show");
b4.setLanguage("Hindi");
b4.setBroadcastTime("10:00 PM");
b4.setDate("13-03-2026");
b4.setIsLive(true);
System.out.println(b4.getBroadcastId());
System.out.println(b4.getChannelName());
System.out.println(b4.getProgramName());
System.out.println(b4.getLanguage());
System.out.println(b4.getBroadcastTime());
System.out.println(b4.getDate());
System.out.println(b4.getIsLive());
System.out.println();

BroadCastDetails b5 = new BroadCastDetails();
b5.setBroadcastId(5);
b5.setChannelName("National Geographic");
b5.setProgramName("Science Documentary");
b5.setLanguage("English");
b5.setBroadcastTime("06:00 PM");
b5.setDate("14-03-2026");
b5.setIsLive(false);
System.out.println(b5.getBroadcastId());
System.out.println(b5.getChannelName());
System.out.println(b5.getProgramName());
System.out.println(b5.getLanguage());
System.out.println(b5.getBroadcastTime());
System.out.println(b5.getDate());
System.out.println(b5.getIsLive());
System.out.println();

}
}