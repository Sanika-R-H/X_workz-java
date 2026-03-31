class NasaRunner {
public static void main(String[] args){

Nasa n1 = new Nasa();
n1.setMissionId(1);
n1.setMissionName("Apollo 11");
n1.setSpacecraft("Saturn V");
n1.setLaunchDate("16-07-1969");
n1.setDestination("Moon");
n1.setMissionCost(355000000);
n1.setIsSuccessful(true);
System.out.println(n1.getMissionId());
System.out.println(n1.getMissionName());
System.out.println(n1.getSpacecraft());
System.out.println(n1.getLaunchDate());
System.out.println(n1.getDestination());
System.out.println(n1.getMissionCost());
System.out.println(n1.getIsSuccessful());
System.out.println();

Nasa n2 = new Nasa();
n2.setMissionId(2);
n2.setMissionName("Mars Rover");
n2.setSpacecraft("Perseverance");
n2.setLaunchDate("30-07-2020");
n2.setDestination("Mars");
n2.setMissionCost(2700000000.0);
n2.setIsSuccessful(true);
System.out.println(n2.getMissionId());
System.out.println(n2.getMissionName());
System.out.println(n2.getSpacecraft());
System.out.println(n2.getLaunchDate());
System.out.println(n2.getDestination());
System.out.println(n2.getMissionCost());
System.out.println(n2.getIsSuccessful());
System.out.println();

Nasa n3 = new Nasa();
n3.setMissionId(3);
n3.setMissionName("Challenger");
n3.setSpacecraft("Space Shuttle");
n3.setLaunchDate("28-01-1986");
n3.setDestination("Orbit");
n3.setMissionCost(1200000000);
n3.setIsSuccessful(false);
System.out.println(n3.getMissionId());
System.out.println(n3.getMissionName());
System.out.println(n3.getSpacecraft());
System.out.println(n3.getLaunchDate());
System.out.println(n3.getDestination());
System.out.println(n3.getMissionCost());
System.out.println(n3.getIsSuccessful());
System.out.println();

Nasa n4 = new Nasa();
n4.setMissionId(4);
n4.setMissionName("Hubble Telescope");
n4.setSpacecraft("Discovery");
n4.setLaunchDate("24-04-1990");
n4.setDestination("Orbit");
n4.setMissionCost(2500000000.0);
n4.setIsSuccessful(true);
System.out.println(n4.getMissionId());
System.out.println(n4.getMissionName());
System.out.println(n4.getSpacecraft());
System.out.println(n4.getLaunchDate());
System.out.println(n4.getDestination());
System.out.println(n4.getMissionCost());
System.out.println(n4.getIsSuccessful());
System.out.println();

Nasa n5 = new Nasa();
n5.setMissionId(5);
n5.setMissionName("Artemis I");
n5.setSpacecraft("Orion");
n5.setLaunchDate("16-11-2022");
n5.setDestination("Moon");
n5.setMissionCost(4100000000.0);
n5.setIsSuccessful(true);
System.out.println(n5.getMissionId());
System.out.println(n5.getMissionName());
System.out.println(n5.getSpacecraft());
System.out.println(n5.getLaunchDate());
System.out.println(n5.getDestination());
System.out.println(n5.getMissionCost());
System.out.println(n5.getIsSuccessful());
System.out.println();

}
}