class PhoneSettingsRunner {
public static void main(String[] args){

PhoneSettings p1 = new PhoneSettings();
p1.setSettingId(1);
p1.setSettingName("WiFi");
p1.setCategory("Network");
p1.setCurrentValue("Connected");
p1.setDefaultValue("Off");
p1.setLastUpdated("01-03-2026");
p1.setIsEnabled(true);
System.out.println(p1.getSettingId());
System.out.println(p1.getSettingName());
System.out.println(p1.getCategory());
System.out.println(p1.getCurrentValue());
System.out.println(p1.getDefaultValue());
System.out.println(p1.getLastUpdated());
System.out.println(p1.getIsEnabled());
System.out.println();

PhoneSettings p2 = new PhoneSettings();
p2.setSettingId(2);
p2.setSettingName("Bluetooth");
p2.setCategory("Network");
p2.setCurrentValue("Off");
p2.setDefaultValue("Off");
p2.setLastUpdated("02-03-2026");
p2.setIsEnabled(false);
System.out.println(p2.getSettingId());
System.out.println(p2.getSettingName());
System.out.println(p2.getCategory());
System.out.println(p2.getCurrentValue());
System.out.println(p2.getDefaultValue());
System.out.println(p2.getLastUpdated());
System.out.println(p2.getIsEnabled());
System.out.println();

PhoneSettings p3 = new PhoneSettings();
p3.setSettingId(3);
p3.setSettingName("Dark Mode");
p3.setCategory("Display");
p3.setCurrentValue("On");
p3.setDefaultValue("Off");
p3.setLastUpdated("03-03-2026");
p3.setIsEnabled(true);
System.out.println(p3.getSettingId());
System.out.println(p3.getSettingName());
System.out.println(p3.getCategory());
System.out.println(p3.getCurrentValue());
System.out.println(p3.getDefaultValue());
System.out.println(p3.getLastUpdated());
System.out.println(p3.getIsEnabled());
System.out.println();

PhoneSettings p4 = new PhoneSettings();
p4.setSettingId(4);
p4.setSettingName("Location");
p4.setCategory("Privacy");
p4.setCurrentValue("On");
p4.setDefaultValue("Off");
p4.setLastUpdated("04-03-2026");
p4.setIsEnabled(true);
System.out.println(p4.getSettingId());
System.out.println(p4.getSettingName());
System.out.println(p4.getCategory());
System.out.println(p4.getCurrentValue());
System.out.println(p4.getDefaultValue());
System.out.println(p4.getLastUpdated());
System.out.println(p4.getIsEnabled());
System.out.println();

PhoneSettings p5 = new PhoneSettings();
p5.setSettingId(5);
p5.setSettingName("Notifications");
p5.setCategory("General");
p5.setCurrentValue("On");
p5.setDefaultValue("On");
p5.setLastUpdated("05-03-2026");
p5.setIsEnabled(true);
System.out.println(p5.getSettingId());
System.out.println(p5.getSettingName());
System.out.println(p5.getCategory());
System.out.println(p5.getCurrentValue());
System.out.println(p5.getDefaultValue());
System.out.println(p5.getLastUpdated());
System.out.println(p5.getIsEnabled());
System.out.println();

}
}