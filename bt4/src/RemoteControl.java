public interface RemoteControl {
    void powerOn();

    // Default method
    default void checkBattery() {
        System.out.println("Pin ổn định");
    }
}
