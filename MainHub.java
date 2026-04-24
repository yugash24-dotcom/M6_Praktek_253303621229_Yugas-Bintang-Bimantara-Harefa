public class MainHub {
    public static void main(String[] args) {

        SmartDevice device = new SmartLamp("192.168.1.10"); // Upcasting

        device.turnOn();

        // Downcasting: mengubah tipe SmartDevice kembali ke SmartLamp
        // agar bisa mengakses method connectWifi()
        SmartLamp lamp = (SmartLamp) device;
        lamp.connectWifi();
    }
}