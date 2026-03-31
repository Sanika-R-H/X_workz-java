class Esp32Runner {
public static void main(String[] args){

Esp32 e1 = new Esp32();
e1.setBoardId(1);
e1.setBoardName("ESP32 DevKit");
e1.setProcessor("Dual-core Xtensa");
e1.setFlashSize(4);
e1.setRamSize(520);
e1.setConnectivity("WiFi + Bluetooth");
e1.setIsWifiEnabled(true);
System.out.println(e1.getBoardId());
System.out.println(e1.getBoardName());
System.out.println(e1.getProcessor());
System.out.println(e1.getFlashSize());
System.out.println(e1.getRamSize());
System.out.println(e1.getConnectivity());
System.out.println(e1.getIsWifiEnabled());
System.out.println();

Esp32 e2 = new Esp32();
e2.setBoardId(2);
e2.setBoardName("ESP32 WROOM");
e2.setProcessor("Xtensa LX6");
e2.setFlashSize(8);
e2.setRamSize(520);
e2.setConnectivity("WiFi + Bluetooth");
e2.setIsWifiEnabled(true);
System.out.println(e2.getBoardId());
System.out.println(e2.getBoardName());
System.out.println(e2.getProcessor());
System.out.println(e2.getFlashSize());
System.out.println(e2.getRamSize());
System.out.println(e2.getConnectivity());
System.out.println(e2.getIsWifiEnabled());
System.out.println();

Esp32 e3 = new Esp32();
e3.setBoardId(3);
e3.setBoardName("ESP32 CAM");
e3.setProcessor("Xtensa LX6");
e3.setFlashSize(4);
e3.setRamSize(520);
e3.setConnectivity("WiFi");
e3.setIsWifiEnabled(true);
System.out.println(e3.getBoardId());
System.out.println(e3.getBoardName());
System.out.println(e3.getProcessor());
System.out.println(e3.getFlashSize());
System.out.println(e3.getRamSize());
System.out.println(e3.getConnectivity());
System.out.println(e3.getIsWifiEnabled());
System.out.println();

Esp32 e4 = new Esp32();
e4.setBoardId(4);
e4.setBoardName("ESP32 S2");
e4.setProcessor("Single-core Xtensa");
e4.setFlashSize(4);
e4.setRamSize(320);
e4.setConnectivity("WiFi");
e4.setIsWifiEnabled(true);
System.out.println(e4.getBoardId());
System.out.println(e4.getBoardName());
System.out.println(e4.getProcessor());
System.out.println(e4.getFlashSize());
System.out.println(e4.getRamSize());
System.out.println(e4.getConnectivity());
System.out.println(e4.getIsWifiEnabled());
System.out.println();

Esp32 e5 = new Esp32();
e5.setBoardId(5);
e5.setBoardName("ESP32 C3");
e5.setProcessor("RISC-V");
e5.setFlashSize(4);
e5.setRamSize(400);
e5.setConnectivity("WiFi + BLE");
e5.setIsWifiEnabled(true);
System.out.println(e5.getBoardId());
System.out.println(e5.getBoardName());
System.out.println(e5.getProcessor());
System.out.println(e5.getFlashSize());
System.out.println(e5.getRamSize());
System.out.println(e5.getConnectivity());
System.out.println(e5.getIsWifiEnabled());
System.out.println();

}
}