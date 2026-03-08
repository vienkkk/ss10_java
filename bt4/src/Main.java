
void main() {
    RemoteControl smartLight = new RemoteControl() {
        @Override
        public void powerOn() {
            System.out.println("Đèn đã bật");
        }
    };

    smartLight.powerOn();
    smartLight.checkBattery();

}
